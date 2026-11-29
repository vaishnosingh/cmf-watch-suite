package io.github.omegadestroyer.pairfree.watch

import io.github.omegadestroyer.pairfree.protocol.Command
import io.github.omegadestroyer.pairfree.protocol.EarbudState
import io.github.omegadestroyer.pairfree.protocol.Setting
import io.github.omegadestroyer.pairfree.protocol.SettingGroup
import io.github.omegadestroyer.pairfree.protocol.SettingTab
import io.github.omegadestroyer.pairfree.protocol.Value
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class WatchBridgeTest {

    @Test
    fun frameCodecSealOpenAndChunkedReassembly() {
        val key = WatchFrameCodec.channelKey("00112233445566778899aabbccddeeff")!!
        val payload = byteArrayOf(0x01, 0x02, 0x43, 0x42, 0x31, 0x3D)
        val wire = WatchFrameCodec.frame(WatchCmd.EVENT, payload, key)

        val parser = WatchFrameCodec.FrameParser()
        val parsed = mutableListOf<WatchFrameCodec.RawFrame>()
        // Feed byte-by-byte preceded by garbage bytes (e.g. Nothing X frame fragment)
        parsed += parser.feed(byteArrayOf(0x00, 0x11))
        for (b in wire) {
            parsed += parser.feed(byteArrayOf(b))
        }
        assertEquals(1, parsed.size)
        assertEquals(WatchCmd.SYSTEM, parsed[0].c1)
        assertEquals(WatchCmd.EVENT, parsed[0].c2)
        assertArrayEquals(payload, WatchFrameCodec.open(key, parsed[0].body))

        val wrongKey = WatchFrameCodec.channelKey("ffeeddccbbaa99887766554433221100")!!
        assertNull(WatchFrameCodec.open(wrongKey, parsed[0].body))
    }

    @Test
    fun kSessionOpensReadsSecretAndExchangesMessages() = runTest {
        val secret = "00112233445566778899aabbccddeeff"
        val key = WatchFrameCodec.channelKey(secret)!!
        lateinit var notify: (String, ByteArray) -> Unit

        val fakeLink = object : WatchGattLink {
            val sentToWatch = mutableListOf<ByteArray>()
            override fun onNotify(handler: (String, ByteArray) -> Unit) {
                notify = handler
            }

            override suspend fun write(uuid: String, data: ByteArray) {
                if (uuid == WatchUuid.SHELL_WRITE) {
                    notify(WatchUuid.SHELL_NOTIFY, "GETSECRET:$secret,OK\r\n".toByteArray())
                } else if (uuid == WatchUuid.CMD_WRITE) {
                    val frames = WatchFrameCodec.FrameParser().feed(data)
                    for (f in frames) {
                        val plain = WatchFrameCodec.open(key, f.body)!!
                        when (f.c2) {
                            WatchCmd.PING -> {
                                val reply = WatchFrameCodec.frame(
                                    WatchCmd.PING or 0xA000,
                                    byteArrayOf(0, 1, 1),
                                    key,
                                )
                                notify(WatchUuid.CMD_NOTIFY, reply)
                            }
                            WatchCmd.MSG -> {
                                sentToWatch += plain.copyOfRange(1, plain.size)
                                val reply = WatchFrameCodec.frame(
                                    WatchCmd.MSG or 0xA000,
                                    byteArrayOf(0),
                                    key,
                                )
                                notify(WatchUuid.CMD_NOTIFY, reply)
                            }
                        }
                    }
                }
            }
        }

        val (session, gotSecret) = WatchKSession.open(fakeLink, secretHex = null, pollMs = null)
        assertEquals(secret, gotSecret)

        // Watch sends CB1? event to phone
        val ev = WatchFrameCodec.frame(
            WatchCmd.EVENT,
            byteArrayOf(1, 0) + "CB1?".toByteArray(),
            key,
        )
        notify(WatchUuid.CMD_NOTIFY, ev)
        val (slot, msg) = session.recvFrom(1000)
        assertEquals(0, slot)
        assertArrayEquals("CB1?".toByteArray(), msg)

        // Phone pushes 12-byte status back
        val status = byteArrayOf('C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), '='.code.toByte(), 7, 1, 5, 3, 2, 90, 85, 100)
        session.send(status)
        assertEquals(1, fakeLink.sentToWatch.size)
        assertArrayEquals(status, fakeLink.sentToWatch[0])
    }

    @Test
    fun parseAndEncodeBudsWatchProtocolMatchesRustApp() {
        assertEquals(BudsWatchProtocol.WatchCommand.Sync, BudsWatchProtocol.parseWatchMessage("CB1?".toByteArray()))
        assertEquals(
            BudsWatchProtocol.WatchCommand.SetAnc(9, BudsWatchProtocol.ANC_HIGH),
            BudsWatchProtocol.parseWatchMessage(byteArrayOf('C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), 'A'.code.toByte(), 9, 2)),
        )
        assertEquals(
            BudsWatchProtocol.WatchCommand.SetBass(4, 5),
            BudsWatchProtocol.parseWatchMessage(byteArrayOf('C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), 'B'.code.toByte(), 4, 5)),
        )
        assertEquals(
            BudsWatchProtocol.WatchCommand.SetEq(3, BudsWatchProtocol.EQ_VOCALS),
            BudsWatchProtocol.parseWatchMessage(byteArrayOf('C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), 'E'.code.toByte(), 3, 4)),
        )
        assertEquals(
            BudsWatchProtocol.WatchCommand.SetFindMask(2, 3),
            BudsWatchProtocol.parseWatchMessage(byteArrayOf('C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), 'F'.code.toByte(), 2, 3)),
        )

        val ancVal = Command.ANC_MODE.labels.entries.first { it.value == "anc" }.key
        val state = EarbudState(
            values = mapOf(
                Command.ANC_MODE to Value.Number(ancVal),
                Command.BATTERY_LEFT to Value.Number(88),
                Command.BATTERY_RIGHT to Value.Number(92),
                Command.BATTERY_CASE to Value.Number(100),
                Command.GAME_MODE to Value.Switch(true),
                Command.IN_EAR_DETECTION to Value.Switch(false),
                Command.FIND_LEFT to Value.Switch(true),
                Command.FIND_RIGHT to Value.Switch(false),
            ),
        )
        val groups = listOf(
            SettingGroup(
                "noise",
                SettingTab.HOME,
                listOf(Setting.Choice("noise_strength", "high", listOf("adaptive", "high", "mid", "low"))),
            ),
            SettingGroup(
                "sound",
                SettingTab.SOUND,
                listOf(
                    Setting.Toggle("bass_boost", true),
                    Setting.Level("bass_level", 4, 1, 5),
                    Setting.Toggle("spatial_audio", true),
                    Setting.Choice("dirac_eq", "dirac_rock", listOf("dirac_opteo", "dirac_rock", "dirac_pop")),
                ),
            ),
        )

        val encoded = BudsWatchProtocol.encodeStatus(seq = 17, budsConnected = true, state = state, groups = groups)
        // encodeStatus now emits a 22-byte extended frame (12 legacy + 10 media fields)
        assertEquals(22, encoded.size)
        assertEquals('C'.code.toByte(), encoded[0])
        assertEquals('B'.code.toByte(), encoded[1])
        assertEquals('1'.code.toByte(), encoded[2])
        assertEquals('='.code.toByte(), encoded[3])
        assertEquals(17, encoded[4].toInt() and 0xFF)
        // flags: connected(1) | low_lag(2) | spatial(4) | findL(16) = 23 (in_ear is false, no media)
        assertEquals(23, encoded[5].toInt() and 0xFF)
        assertEquals(BudsWatchProtocol.ANC_HIGH, encoded[6].toInt() and 0xFF)
        assertEquals(BudsWatchProtocol.EQ_ROCK, encoded[7].toInt() and 0xFF)
        assertEquals(4, encoded[8].toInt() and 0xFF)
        assertEquals(88, encoded[9].toInt() and 0xFF)
        assertEquals(92, encoded[10].toInt() and 0xFF)
        assertEquals(100, encoded[11].toInt() and 0xFF)
        // bytes 12-21: media fields (defaults: volume=0, maxVolume=0, pos=0, dur=0, artGen=0)
        for (i in 12..21) assertEquals(0, encoded[i].toInt() and 0xFF)

        assertNotNull(BudsWatchProtocol.describeCommand(BudsWatchProtocol.WatchCommand.Sync))
        assertTrue(BudsWatchProtocol.describeCommand(BudsWatchProtocol.WatchCommand.SetBass(0, 0)).contains("Off"))
    }

    @Test
    fun artworkRequestAndChunksMatchWatchWireLayout() {
        // Watch proto::cmd_art_request(seq=0x5A, art_gen=0xDEADBEEF):
        //   "CB1R" || seq:u8 || art_gen:u32le (bytes 5..8)
        val gen = 0xDEAD_BEEFL
        val req = byteArrayOf(
            'C'.code.toByte(), 'B'.code.toByte(), '1'.code.toByte(), 'R'.code.toByte(),
            0x5A.toByte(),
            (gen and 0xFF).toByte(),
            ((gen shr 8) and 0xFF).toByte(),
            ((gen shr 16) and 0xFF).toByte(),
            ((gen shr 24) and 0xFF).toByte(),
        )
        assertEquals(BudsWatchProtocol.WatchCommand.RequestArt(gen), BudsWatchProtocol.parseWatchMessage(req))
        // 8-byte malformed CB1R (missing 4th gen byte) must be rejected instead of misreading seq
        assertNull(BudsWatchProtocol.parseWatchMessage(req.copyOf(8)))

        // 48x48 RGB332 image = 2304 bytes -> 20 chunks (19 x 118 B + 1 x 62 B)
        val pixels = ByteArray(48 * 48) { i -> ((i * 37) and 0xFF).toByte() }
        val chunks = BudsWatchProtocol.encodeArtworkChunks(gen, pixels)
        assertEquals(20, chunks.size)

        val reassembled = ByteArray(pixels.size)
        for ((idx, frame) in chunks.withIndex()) {
            assertTrue(frame.size <= 128, "chunk $idx exceeds 128-byte MSG limit: ${frame.size}")
            assertEquals('C'.code.toByte(), frame[0])
            assertEquals('B'.code.toByte(), frame[1])
            assertEquals('1'.code.toByte(), frame[2])
            assertEquals('P'.code.toByte(), frame[3])
            assertEquals(gen, WatchBytes.le32(frame, 4))
            assertEquals(idx, frame[8].toInt() and 0xFF)
            assertEquals(20, frame[9].toInt() and 0xFF)
            val dataLen = frame.size - 10
            val offset = if (idx + 1 == 20) reassembled.size - dataLen else idx * dataLen
            frame.copyInto(reassembled, destinationOffset = offset, startIndex = 10, endIndex = frame.size)
        }
        assertArrayEquals(pixels, reassembled)
    }

    @Test
    fun callerNamePushAndClearUseCmd0x90A9() = runTest {
        val secret = "00112233445566778899aabbccddeeff"
        val key = WatchFrameCodec.channelKey(secret)!!
        lateinit var notify: (String, ByteArray) -> Unit
        val callerFrames = mutableListOf<ByteArray>()

        val fakeLink = object : WatchGattLink {
            override fun onNotify(handler: (String, ByteArray) -> Unit) {
                notify = handler
            }

            override suspend fun write(uuid: String, data: ByteArray) {
                if (uuid == WatchUuid.SHELL_WRITE) {
                    notify(WatchUuid.SHELL_NOTIFY, "GETSECRET:$secret,OK\r\n".toByteArray())
                } else if (uuid == WatchUuid.CMD_WRITE) {
                    for (f in WatchFrameCodec.FrameParser().feed(data)) {
                        val plain = WatchFrameCodec.open(key, f.body)!!
                        when (f.c2) {
                            WatchCmd.PING -> notify(
                                WatchUuid.CMD_NOTIFY,
                                WatchFrameCodec.frame(WatchCmd.PING or 0xA000, byteArrayOf(0, 0xFF.toByte(), 0), key),
                            )
                            WatchCmd.CALLER_NAME -> {
                                callerFrames += plain
                                notify(
                                    WatchUuid.CMD_NOTIFY,
                                    WatchFrameCodec.frame(WatchCmd.CALLER_NAME or 0xA000, byteArrayOf(0), key),
                                )
                            }
                        }
                    }
                }
            }
        }

        val (session, _) = WatchKSession.open(fakeLink, secretHex = null, pollMs = null)
        session.pushCallerName("+919876543210", "Papa Saved")
        session.clearCallerName()

        assertEquals(2, callerFrames.size)
        val pushed = callerFrames[0]
        val nlen = pushed[0].toInt() and 0xFF
        assertEquals("+919876543210", String(pushed, 1, nlen, Charsets.UTF_8))
        assertEquals("Papa Saved", String(pushed, 1 + nlen, pushed.size - 1 - nlen, Charsets.UTF_8))
        assertArrayEquals(byteArrayOf(0), callerFrames[1])

        // Phone-like strings must never override caller name.
        assertNull(WatchCallerBridge.encodeCallerPayload("+919876543210", "+91 98765 43210"))
    }

    @Test
    fun whatsappCallDetectionActionClassificationAndPayload() = runTest {
        assertTrue(WatchCallerBridge.isWhatsAppPackage("com.whatsapp"))
        assertTrue(WatchCallerBridge.isWhatsAppPackage("com.whatsapp.w4b"))

        // Incoming WhatsApp call has Answer + Decline actions -> accepted
        val (ans1, dec1) = WatchCallerBridge.classifyCallActions(listOf("Decline", "Answer"))
        assertEquals(1, ans1)
        assertEquals(0, dec1)
        assertTrue(
            WatchCallerBridge.shouldTreatAsIncomingWhatsAppCall(
                category = "call",
                callType = 1,
                ongoing = true,
                hasFullScreenIntent = true,
                ringtoneActive = false,
                answerIdx = ans1,
                declineIdx = dec1,
            ),
        )

        // Active ongoing or outgoing call only has Hang up -> rejected cleanly
        val (ans2, dec2) = WatchCallerBridge.classifyCallActions(listOf("Hang up"))
        assertNull(ans2)
        assertNull(dec2)
        assertTrue(
            !WatchCallerBridge.shouldTreatAsIncomingWhatsAppCall(
                category = "call",
                callType = 2,
                ongoing = true,
                hasFullScreenIntent = false,
                ringtoneActive = false,
                answerIdx = ans2,
                declineIdx = dec2,
            ),
        )

        // Payload encoding & session dispatch
        val secret = "00112233445566778899aabbccddeeff"
        val key = WatchFrameCodec.channelKey(secret)!!
        lateinit var notify: (String, ByteArray) -> Unit
        val framesSeen = mutableListOf<ByteArray>()
        val fakeLink = object : WatchGattLink {
            override fun onNotify(handler: (String, ByteArray) -> Unit) { notify = handler }
            override suspend fun write(uuid: String, data: ByteArray) {
                if (uuid == WatchUuid.SHELL_WRITE) {
                    notify(WatchUuid.SHELL_NOTIFY, "GETSECRET:$secret,OK\r\n".toByteArray())
                } else if (uuid == WatchUuid.CMD_WRITE) {
                    for (f in WatchFrameCodec.FrameParser().feed(data)) {
                        val plain = WatchFrameCodec.open(key, f.body)!!
                        if (f.c2 == WatchCmd.PING) {
                            notify(WatchUuid.CMD_NOTIFY, WatchFrameCodec.frame(WatchCmd.PING or 0xA000, byteArrayOf(0, 0xFF.toByte(), 0), key))
                        } else if (f.c2 == WatchCmd.CALLER_NAME) {
                            framesSeen += plain
                            notify(WatchUuid.CMD_NOTIFY, WatchFrameCodec.frame(WatchCmd.CALLER_NAME or 0xA000, byteArrayOf(0), key))
                        }
                    }
                }
            }
        }
        val (session, _) = WatchKSession.open(fakeLink, secretHex = null, pollMs = null)
        session.pushWhatsAppCall("Shagun")
        session.clearWhatsAppCall()
        assertEquals(2, framesSeen.size)
        assertArrayEquals(byteArrayOf(0xFE.toByte(), 0x01) + "Shagun".toByteArray(), framesSeen[0])
        assertArrayEquals(byteArrayOf(0xFE.toByte(), 0x00), framesSeen[1])
    }
}
