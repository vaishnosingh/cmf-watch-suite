package io.github.omegadestroyer.pairfree.watch

import java.io.ByteArrayOutputStream
import java.security.GeneralSecurityException
import java.util.concurrent.atomic.AtomicReference
import java.util.zip.CRC32
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Watch Pro 2 encrypted BLE data channel transport (channel key K, ABI 1.4).
 *
 * Adapted from the MIT-licensed WireKit / fmc-companion transport
 * (`wire/Frame.kt`, `wire/Session.kt`, `wire/Bytes.kt`): runs as a second GATT client next to Nothing X
 * without triggering a pairing popup or disturbing the stock session.
 */
object WatchUuid {
    const val SHELL_WRITE = "77D4FF01-2FE2-2334-0D35-9CCD078F529C"
    const val SHELL_NOTIFY = "77D4FF02-2FE2-2334-0D35-9CCD078F529C"
    const val CMD_WRITE = "0000FFF2-0000-1000-8000-00805F9B34FB"
    const val CMD_NOTIFY = "0000FFF1-0000-1000-8000-00805F9B34FB"
    const val DATA_NOTIFY = "02F00000-0000-0000-0000-00000000FFE2"
}

object WatchCmd {
    const val SYSTEM = 0xFFFF
    const val INFO = 0x90A0
    const val MSG = 0x90A5
    const val PING = 0x90A7
    const val CALLER_NAME = 0x90A9
    const val EVENT = 0xB0A6
}

enum class WatchStatus {
    OK, BAD_REQUEST, IO, SEQUENCE, CRC, BUSY, INVALID, NO_APP, FULL, PAUSED;

    val code: Int get() = ordinal
}

sealed class WatchWireError(message: String) : Exception(message) {
    data class Timeout(val what: String) : WatchWireError(what)
    data object NoApp : WatchWireError("cmf-buds app is not open on the watch")
    data class Refused(val status: Int) : WatchWireError("watch refused (%02X)".format(status))
}

interface WatchGattLink {
    suspend fun write(uuid: String, data: ByteArray)
    fun onNotify(handler: (String, ByteArray) -> Unit)
}

internal object WatchBytes {
    fun u8(b: ByteArray, i: Int): Int = b[i].toInt() and 0xFF
    fun le16(b: ByteArray, i: Int): Int = u8(b, i) or (u8(b, i + 1) shl 8)
    fun le32(b: ByteArray, i: Int): Long = le16(b, i).toLong() or (le16(b, i + 2).toLong() shl 16)
    fun be16(b: ByteArray, i: Int): Int = (u8(b, i) shl 8) or u8(b, i + 1)
    fun hex(b: ByteArray): String = b.joinToString("") { "%02x".format(it) }

    fun hexOrNull(s: String): ByteArray? {
        if (s.length % 2 != 0) return null
        return ByteArray(s.length / 2) { i ->
            val hi = Character.digit(s[2 * i], 16)
            val lo = Character.digit(s[2 * i + 1], 16)
            if (hi < 0 || lo < 0) return null
            ((hi shl 4) or lo).toByte()
        }
    }

    fun sha256Hex(s: String): String =
        hex(java.security.MessageDigest.getInstance("SHA-256").digest(s.toByteArray()))
}

/** `F5 || be16(len) || FFFF || 0001 || 0001 || be16(c2) || AES-CBC-PKCS5(K, IV, plain || crc32le)`. */
object WatchFrameCodec {
    private val IV = byteArrayOf(
        0x50, 0x51, 0x52, 0x53, 0x54, 0x55, 0x56, 0x57,
        0x60, 0x61, 0x62, 0x63, 0x64, 0x65, 0x66, 0x5A,
    )
    private val plainReplies = setOf(0x0048)

    fun crc32(data: ByteArray): Long = CRC32().apply { update(data) }.value

    private fun le32Bytes(v: Long): ByteArray = byteArrayOf(
        (v and 0xFF).toByte(),
        ((v shr 8) and 0xFF).toByte(),
        ((v shr 16) and 0xFF).toByte(),
        ((v shr 24) and 0xFF).toByte(),
    )

    private fun aes(mode: Int, key: ByteArray, input: ByteArray): ByteArray? {
        if (key.size != 16) return null
        return try {
            Cipher.getInstance("AES/CBC/PKCS5Padding").run {
                init(mode, SecretKeySpec(key, "AES"), IvParameterSpec(IV))
                doFinal(input)
            }
        } catch (_: GeneralSecurityException) {
            null
        }
    }

    fun seal(key: ByteArray, plain: ByteArray): ByteArray =
        requireNotNull(aes(Cipher.ENCRYPT_MODE, key, plain + le32Bytes(crc32(plain))))

    fun open(key: ByteArray, cipher: ByteArray): ByteArray? {
        if (cipher.isEmpty() || cipher.size % 16 != 0) return null
        val body = aes(Cipher.DECRYPT_MODE, key, cipher) ?: return null
        if (body.size < 4) return null
        val plain = body.copyOf(body.size - 4)
        return if (crc32(plain) == WatchBytes.le32(body, body.size - 4)) plain else null
    }

    fun channelKey(secretHex: String): ByteArray? =
        if (secretHex.length == 32) WatchBytes.hexOrNull(secretHex) else null

    fun frame(c2: Int, payload: ByteArray, key: ByteArray?): ByteArray {
        val body = if (key != null) seal(key, payload) else payload + le32Bytes(crc32(payload))
        val out = ByteArrayOutputStream(11 + body.size)
        out.write(0xF5)
        out.write(body.size shr 8)
        out.write(body.size and 0xFF)
        out.write(WatchCmd.SYSTEM shr 8)
        out.write(WatchCmd.SYSTEM and 0xFF)
        out.write(0)
        out.write(1)
        out.write(0)
        out.write(1)
        out.write(c2 shr 8)
        out.write(c2 and 0xFF)
        out.write(body)
        return out.toByteArray()
    }

    data class RawFrame(val c1: Int, val c2: Int, val body: ByteArray)

    class FrameParser {
        private var buf = ByteArray(0)

        fun feed(data: ByteArray): List<RawFrame> {
            buf += data
            val out = mutableListOf<RawFrame>()
            while (true) {
                val start = buf.indexOf(0xF5.toByte())
                if (start < 0) {
                    buf = ByteArray(0)
                    break
                }
                if (start > 0) buf = buf.copyOfRange(start, buf.size)
                if (buf.size < 11) break
                val length = WatchBytes.be16(buf, 1)
                val c1 = WatchBytes.be16(buf, 3)
                val c2 = WatchBytes.be16(buf, 9)
                val size = if (c1 == WatchCmd.SYSTEM && c2 in plainReplies) length - 4 else length
                if (size < 0 || buf.size < 11 + size) break
                out += RawFrame(c1, c2, buf.copyOfRange(11, 11 + size))
                buf = buf.copyOfRange(11 + size, buf.size)
            }
            return out
        }
    }
}

class WatchKSession private constructor(
    private val link: WatchGattLink,
    val key: ByteArray,
    private val pollMs: Long? = 1500L,
) {
    private val frames = Channel<Pair<Int, ByteArray>>(Channel.UNLIMITED)
    private val events = Channel<ByteArray>(Channel.UNLIMITED)
    private val parser = FrameParserAlias()
    private val reqMutex = Mutex()
    private var lastEventSeq = -1

    private fun drainFrames() {
        while (frames.tryReceive().isSuccess) {}
    }

    private suspend fun <T> Channel<T>.next(timeoutMs: Long): T? =
        if (timeoutMs <= 0) tryReceive().getOrNull() else withTimeoutOrNull(timeoutMs) { receive() }

    @Synchronized
    internal fun feed(value: ByteArray) {
        for (f in parser.feed(value)) {
            if (f.c1 != WatchCmd.SYSTEM) continue
            if (f.c2 == WatchCmd.EVENT) events.trySend(f.body) else frames.trySend(f.c2 to f.body)
        }
    }

    /** Serialized so concurrent send() and ping() calls never steal each other's replies. */
    private suspend fun request(c2: Int, payload: ByteArray, timeoutMs: Long = 6000): ByteArray = reqMutex.withLock {
        drainFrames()
        link.write(WatchUuid.CMD_WRITE, WatchFrameCodec.frame(c2, payload, key))
        val deadline = System.currentTimeMillis() + timeoutMs
        while (true) {
            val left = deadline - System.currentTimeMillis()
            val (got, body) = (if (left > 0) frames.next(left) else null)
                ?: throw WatchWireError.Timeout("no reply to %04X".format(c2))
            if (got == (c2 or 0xA000)) {
                WatchFrameCodec.open(key, body)?.let { return@withLock it }
            }
        }
        error("unreachable")
    }

    suspend fun ping(): Pair<Int, Int> {
        val r = request(WatchCmd.PING, byteArrayOf(0))
        if (r.size != 3 || WatchBytes.u8(r, 0) != WatchStatus.OK.code) {
            throw WatchWireError.Refused(r.firstOrNull()?.toInt()?.and(0xFF) ?: 0xFF)
        }
        return WatchBytes.u8(r, 1) to WatchBytes.u8(r, 2)
    }

    suspend fun pushCallerName(number: String, name: String) {
        val payload = WatchCallerBridge.encodeCallerPayload(number, name) ?: return
        val r = request(WatchCmd.CALLER_NAME, payload)
        val s = r.firstOrNull()?.toInt()?.and(0xFF) ?: 0xFF
        if (s != WatchStatus.OK.code) throw WatchWireError.Refused(s)
    }

    suspend fun clearCallerName() {
        val r = request(WatchCmd.CALLER_NAME, byteArrayOf(0))
        val s = r.firstOrNull()?.toInt()?.and(0xFF) ?: 0xFF
        if (s != WatchStatus.OK.code) throw WatchWireError.Refused(s)
    }

    suspend fun pushWhatsAppCall(name: String) {
        val r = request(WatchCmd.CALLER_NAME, WatchCallerBridge.encodeWhatsAppCallPayload(name))
        val s = r.firstOrNull()?.toInt()?.and(0xFF) ?: 0xFF
        if (s != WatchStatus.OK.code) throw WatchWireError.Refused(s)
    }

    suspend fun clearWhatsAppCall() {
        val r = request(WatchCmd.CALLER_NAME, WatchCallerBridge.encodeWhatsAppClearPayload())
        val s = r.firstOrNull()?.toInt()?.and(0xFF) ?: 0xFF
        if (s != WatchStatus.OK.code) throw WatchWireError.Refused(s)
    }

    suspend fun send(data: ByteArray) {
        require(data.size in 1..128) { "payload must be 1..128 bytes" }
        val deadline = System.currentTimeMillis() + 10_000
        var delayMs = 25L
        while (true) {
            val r = request(WatchCmd.MSG, byteArrayOf(0xFF.toByte()) + data)
            val s = if (r.isEmpty()) 0xFF else WatchBytes.u8(r, 0)
            when (s) {
                WatchStatus.OK.code -> return
                WatchStatus.NO_APP.code -> throw WatchWireError.NoApp
                WatchStatus.FULL.code, WatchStatus.PAUSED.code -> {
                    if (System.currentTimeMillis() + delayMs >= deadline) throw WatchWireError.Refused(s)
                    delay(delayMs)
                    delayMs = minOf(delayMs * 2, 500)
                }
                else -> throw WatchWireError.Refused(s)
            }
        }
    }

    suspend fun recvFrom(timeoutMs: Long): Pair<Int, ByteArray> {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (true) {
            val left = deadline - System.currentTimeMillis()
            if (left <= 0) throw WatchWireError.Timeout("no watch event")
            val wait = pollMs?.let { minOf(it, left) } ?: left
            val body = events.next(wait)
            if (body != null) {
                val plain = WatchFrameCodec.open(key, body)
                if (plain != null && plain.size >= 3) {
                    val seq = WatchBytes.u8(plain, 0)
                    if (seq != lastEventSeq) {
                        lastEventSeq = seq
                        return WatchBytes.u8(plain, 1) to plain.copyOfRange(2, plain.size)
                    }
                }
                continue
            }
            if (pollMs != null) {
                ping()
            }
        }
    }

    companion object {
        suspend fun open(link: WatchGattLink, secretHex: String? = null, pollMs: Long? = 1500L): Pair<WatchKSession, String> {
            val shell = Channel<ByteArray>(Channel.UNLIMITED)
            val sessionRef = AtomicReference<WatchKSession?>()
            link.onNotify { uuid, value ->
                when (uuid.uppercase()) {
                    WatchUuid.SHELL_NOTIFY -> shell.trySend(value)
                    WatchUuid.CMD_NOTIFY -> sessionRef.get()?.feed(value)
                }
            }
            var secret = secretHex
            var tries = 0
            while (secret == null) {
                tries++
                link.write(WatchUuid.SHELL_WRITE, "AT GETSECRET\r\n".toByteArray())
                val sb = StringBuilder()
                val deadline = System.currentTimeMillis() + 6000
                while (!sb.contains("OK") && !sb.contains("ERROR") && !sb.contains("FAIL")) {
                    val left = deadline - System.currentTimeMillis()
                    if (left <= 0) break
                    val d = withTimeoutOrNull(left) { shell.receive() } ?: break
                    sb.append(String(d))
                }
                val t = sb.toString().trim()
                val extracted = t.lineSequence()
                    .map { it.trim() }
                    .firstOrNull { it.startsWith("GETSECRET:") && it.endsWith(",OK") }
                    ?.removePrefix("GETSECRET:")
                    ?.removeSuffix(",OK")
                if (extracted != null && extracted.length == 32) {
                    secret = extracted
                } else if (tries >= 3) {
                    throw WatchWireError.Timeout("no pairing secret from watch shell")
                } else {
                    delay(400)
                }
            }
            val key = WatchFrameCodec.channelKey(secret) ?: throw WatchWireError.Refused(0xFF)
            val s = WatchKSession(link, key, pollMs)
            sessionRef.set(s)
            s.ping()
            return s to secret
        }
    }
}

private typealias FrameParserAlias = WatchFrameCodec.FrameParser
