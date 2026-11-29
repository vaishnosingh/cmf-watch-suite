package io.github.omegadestroyer.pairfree.watch

import io.github.omegadestroyer.pairfree.eq.EqState
import io.github.omegadestroyer.pairfree.protocol.Command
import io.github.omegadestroyer.pairfree.protocol.EarbudState
import io.github.omegadestroyer.pairfree.protocol.Setting
import io.github.omegadestroyer.pairfree.protocol.SettingGroup

/**
 * Pure Kotlin codec for the `cmf-buds` watch app's 128-byte BLE protocol (`apps/cmf-buds/src/proto.rs`):
 *
 * Watch -> Phone:
 * - `CB1?` sync request
 * - `CB1A <seq> <mode:0..5>` ANC
 * - `CB1B <seq> <level:0..5>` Ultra Bass
 * - `CB1E <seq> <preset:1..6>` EQ
 * - `CB1L <seq> <0|1>` Low Latency
 * - `CB1S <seq> <0|1>` Spatial Audio
 * - `CB1I <seq> <0|1>` In-Ear Detection
 * - `CB1F <seq> <mask:0..3>` Find My Buds
 * - `CB1M <seq> <op:0..6>` Media key (0=Toggle,1=Play,2=Pause,3=Prev,4=Next,5=Vol-,6=Vol+)
 * - `CB1V <seq> <vol>` Set phone music stream volume
 * - `CB1K <seq> <pos_lo> <pos_hi>` Seek to `pos_sec` (u16 LE)
 * - `CB1R <seq> <art_gen_u32_le>` Request 48x48 RGB332 artwork chunks
 *
 * Phone -> Watch:
 * - `CB1=` (22 bytes) full buds + playback snapshot
 * - `CB1T` track title + artist (<= 128 bytes)
 * - `CB1P` artwork chunk (48x48 RGB332 in 20 chunks of up to 118 bytes)
 */
object BudsWatchProtocol {
    const val MAGIC_0 = 'C'.code.toByte()
    const val MAGIC_1 = 'B'.code.toByte()
    const val MAGIC_2 = '1'.code.toByte()
    const val CMD_SYNC = '?'.code.toByte()
    const val CMD_STATUS = '='.code.toByte()
    const val CMD_TRACK = 'T'.code.toByte()
    const val CMD_ART = 'P'.code.toByte()

    const val ANC_OFF = 0
    const val ANC_TRANSPARENCY = 1
    const val ANC_HIGH = 2
    const val ANC_MID = 3
    const val ANC_LOW = 4
    const val ANC_ADAPTIVE = 5

    const val EQ_ROCK = 1
    const val EQ_ELECTRONIC = 2
    const val EQ_POP = 3
    const val EQ_VOCALS = 4
    const val EQ_CLASSICAL = 5
    const val EQ_CUSTOM = 6

    const val MEDIA_TOGGLE = 0
    const val MEDIA_PLAY = 1
    const val MEDIA_PAUSE = 2
    const val MEDIA_PREV = 3
    const val MEDIA_NEXT = 4
    const val MEDIA_VOL_DOWN = 5
    const val MEDIA_VOL_UP = 6

    const val ART_CHUNK_DATA_MAX = 118

    sealed interface WatchCommand {
        data object Sync : WatchCommand
        data class SetAnc(val seq: Int, val mode: Int) : WatchCommand
        data class SetBass(val seq: Int, val level: Int) : WatchCommand
        data class SetEq(val seq: Int, val preset: Int) : WatchCommand
        data class SetLowLatency(val seq: Int, val on: Boolean) : WatchCommand
        data class SetSpatial(val seq: Int, val on: Boolean) : WatchCommand
        data class SetInEar(val seq: Int, val on: Boolean) : WatchCommand
        data class SetFindMask(val seq: Int, val mask: Int) : WatchCommand
        data class MediaKey(val seq: Int, val op: Int) : WatchCommand
        data class SetVolume(val seq: Int, val volume: Int) : WatchCommand
        data class Seek(val seq: Int, val posSec: Int) : WatchCommand
        data class RequestArt(val artGen: Long) : WatchCommand
    }

    fun parseWatchMessage(msg: ByteArray): WatchCommand? {
        if (msg.size < 4 || msg[0] != MAGIC_0 || msg[1] != MAGIC_1 || msg[2] != MAGIC_2) return null
        val kind = msg[3].toInt().toChar()
        if (kind == '?') return WatchCommand.Sync
        if (kind == 'R' && msg.size >= 9) {
            val gen = WatchBytes.le32(msg, 5)
            return WatchCommand.RequestArt(gen)
        }
        if (kind == 'K' && msg.size >= 7) {
            val seq = msg[4].toInt() and 0xFF
            val pos = WatchBytes.le16(msg, 5)
            return WatchCommand.Seek(seq, pos)
        }
        if (msg.size < 6) return null
        val seq = msg[4].toInt() and 0xFF
        val arg = msg[5].toInt() and 0xFF
        return when (kind) {
            'A' -> WatchCommand.SetAnc(seq, arg.coerceIn(ANC_OFF, ANC_ADAPTIVE))
            'B' -> WatchCommand.SetBass(seq, arg.coerceIn(0, 5))
            'E' -> WatchCommand.SetEq(seq, arg.coerceIn(EQ_ROCK, EQ_CUSTOM))
            'L' -> WatchCommand.SetLowLatency(seq, arg != 0)
            'S' -> WatchCommand.SetSpatial(seq, arg != 0)
            'I' -> WatchCommand.SetInEar(seq, arg != 0)
            'F' -> WatchCommand.SetFindMask(seq, arg and 0x03)
            'M' -> WatchCommand.MediaKey(seq, arg.coerceIn(MEDIA_TOGGLE, MEDIA_VOL_UP))
            'V' -> WatchCommand.SetVolume(seq, arg)
            else -> null
        }
    }

    /** Encodes the 22-byte `CB1=` status packet expected by `apps/cmf-buds/src/proto.rs`. */
    fun encodeStatus(
        seq: Int,
        budsConnected: Boolean,
        state: EarbudState,
        groups: List<SettingGroup>,
        eqState: EqState? = null,
        media: MediaSnapshot = MediaSnapshot(),
    ): ByteArray {
        val lowLatency = state.switch(Command.GAME_MODE) == true
        val spatial = findToggle(groups, "spatial_audio") == true
        val inEar = state.switch(Command.IN_EAR_DETECTION) ?: true
        val findLeft = state.switch(Command.FIND_LEFT) == true
        val findRight = state.switch(Command.FIND_RIGHT) == true
        val ringMask = (if (findLeft) 1 else 0) or (if (findRight) 2 else 0)

        var flags = 0
        if (budsConnected) flags = flags or 1
        if (lowLatency) flags = flags or 2
        if (spatial) flags = flags or 4
        if (inEar) flags = flags or 8
        flags = flags or ((ringMask and 0x03) shl 4)
        if (media.active) flags = flags or 0x40
        if (media.playing) flags = flags or 0x80

        val anc = encodeAnc(state, groups)
        val eq = encodeEq(groups, eqState)
        val bass = encodeBass(groups)
        val pos = media.posSec.coerceIn(0, 65_535)
        val dur = media.durSec.coerceIn(0, 65_535)
        val gen = media.artGen

        return byteArrayOf(
            MAGIC_0, MAGIC_1, MAGIC_2, CMD_STATUS,
            (seq and 0xFF).toByte(),
            (flags and 0xFF).toByte(),
            (anc and 0xFF).toByte(),
            (eq and 0xFF).toByte(),
            (bass and 0xFF).toByte(),
            batteryByte(state, Command.BATTERY_LEFT),
            batteryByte(state, Command.BATTERY_RIGHT),
            batteryByte(state, Command.BATTERY_CASE),
            media.volume.coerceIn(0, 255).toByte(),
            media.maxVolume.coerceIn(0, 255).toByte(),
            (pos and 0xFF).toByte(),
            ((pos shr 8) and 0xFF).toByte(),
            (dur and 0xFF).toByte(),
            ((dur shr 8) and 0xFF).toByte(),
            (gen and 0xFF).toByte(),
            ((gen shr 8) and 0xFF).toByte(),
            ((gen shr 16) and 0xFF).toByte(),
            ((gen shr 24) and 0xFF).toByte(),
        )
    }

    fun encodeTrack(title: String, artist: String): ByteArray {
        val tBytes = WatchMediaBridge.sanitizeAscii(title, 56).toByteArray(Charsets.US_ASCII)
        val aBytes = WatchMediaBridge.sanitizeAscii(artist, 56).toByteArray(Charsets.US_ASCII)
        val out = ByteArray(6 + tBytes.size + aBytes.size)
        out[0] = MAGIC_0
        out[1] = MAGIC_1
        out[2] = MAGIC_2
        out[3] = CMD_TRACK
        out[4] = tBytes.size.toByte()
        out[5] = aBytes.size.toByte()
        tBytes.copyInto(out, 6)
        aBytes.copyInto(out, 6 + tBytes.size)
        return out
    }

    fun encodeArtworkChunks(artGen: Long, pixels: ByteArray): List<ByteArray> {
        val total = (pixels.size + ART_CHUNK_DATA_MAX - 1) / ART_CHUNK_DATA_MAX
        return (0 until total).map { idx ->
            val start = idx * ART_CHUNK_DATA_MAX
            val end = minOf(start + ART_CHUNK_DATA_MAX, pixels.size)
            val len = end - start
            val frame = ByteArray(10 + len)
            frame[0] = MAGIC_0
            frame[1] = MAGIC_1
            frame[2] = MAGIC_2
            frame[3] = CMD_ART
            frame[4] = (artGen and 0xFF).toByte()
            frame[5] = ((artGen shr 8) and 0xFF).toByte()
            frame[6] = ((artGen shr 16) and 0xFF).toByte()
            frame[7] = ((artGen shr 24) and 0xFF).toByte()
            frame[8] = idx.toByte()
            frame[9] = total.toByte()
            pixels.copyInto(frame, 10, start, end)
            frame
        }
    }

    fun ancStrengthName(mode: Int): String? = when (mode) {
        ANC_HIGH -> "high"
        ANC_MID -> "mid"
        ANC_LOW -> "low"
        ANC_ADAPTIVE -> "adaptive"
        else -> null
    }

    fun ancCommandValue(mode: Int): Int {
        val label = when (mode) {
            ANC_OFF -> "off"
            ANC_TRANSPARENCY -> "transparency"
            else -> "anc"
        }
        return Command.ANC_MODE.labels.entries.first { it.value == label }.key
    }

    fun diracOptionForWatchEq(preset: Int): String = when (preset) {
        EQ_ROCK -> "dirac_rock"
        EQ_ELECTRONIC -> "dirac_electronic"
        EQ_POP -> "dirac_pop"
        EQ_VOCALS -> "dirac_vocals"
        EQ_CLASSICAL -> "dirac_classical"
        else -> "dirac_opteo"
    }

    fun eqPresetOptionForWatchEq(preset: Int): String = when (preset) {
        EQ_ROCK -> "bass"
        EQ_ELECTRONIC -> "treble"
        EQ_VOCALS -> "voice"
        else -> "balanced"
    }

    private fun encodeAnc(state: EarbudState, groups: List<SettingGroup>): Int {
        val mode = state.number(Command.ANC_MODE)
        return when (mode?.let { Command.ANC_MODE.labels[it] }) {
            "off" -> ANC_OFF
            "transparency" -> ANC_TRANSPARENCY
            "anc" -> when (findChoice(groups, "noise_strength")) {
                "high" -> ANC_HIGH
                "mid" -> ANC_MID
                "low" -> ANC_LOW
                else -> ANC_ADAPTIVE
            }
            else -> ANC_ADAPTIVE
        }
    }

    private fun encodeBass(groups: List<SettingGroup>): Int {
        val on = findToggle(groups, "bass_boost") ?: return 0
        if (!on) return 0
        return (findLevel(groups, "bass_level") ?: 2).coerceIn(1, 5)
    }

    private fun encodeEq(groups: List<SettingGroup>, eqState: EqState?): Int {
        findChoice(groups, "dirac_eq")?.let { dirac ->
            return when (dirac) {
                "dirac_rock" -> EQ_ROCK
                "dirac_electronic" -> EQ_ELECTRONIC
                "dirac_pop" -> EQ_POP
                "dirac_vocals" -> EQ_VOCALS
                "dirac_classical" -> EQ_CLASSICAL
                else -> EQ_CUSTOM
            }
        }
        findChoice(groups, "eq_preset")?.let { p ->
            return when (p) {
                "bass" -> EQ_ROCK
                "treble" -> EQ_ELECTRONIC
                "voice" -> EQ_VOCALS
                else -> EQ_POP
            }
        }
        (eqState?.selected?.name ?: eqState?.setting?.profileId)?.let { active ->
            return when {
                active.contains("rock", ignoreCase = true) -> EQ_ROCK
                active.contains("bass", ignoreCase = true) -> EQ_ROCK
                active.contains("elec", ignoreCase = true) -> EQ_ELECTRONIC
                active.contains("treble", ignoreCase = true) -> EQ_ELECTRONIC
                active.contains("vocal", ignoreCase = true) || active.contains("voice", ignoreCase = true) -> EQ_VOCALS
                active.contains("classic", ignoreCase = true) -> EQ_CLASSICAL
                active.contains("custom", ignoreCase = true) || active.contains("opteo", ignoreCase = true) -> EQ_CUSTOM
                else -> EQ_POP
            }
        }
        return EQ_POP
    }

    private fun batteryByte(state: EarbudState, cmd: Command): Byte {
        val pct = state.battery(cmd)?.percent ?: return 0xFF.toByte()
        return pct.coerceIn(0, 100).toByte()
    }

    fun findToggle(groups: List<SettingGroup>, key: String): Boolean? =
        groups.asSequence().flatMap { it.settings }.firstOrNull { it.key == key }?.let { (it as? Setting.Toggle)?.on }

    fun findChoice(groups: List<SettingGroup>, key: String): String? =
        groups.asSequence().flatMap { it.settings }.firstOrNull { it.key == key }?.let { (it as? Setting.Choice)?.value }

    fun findLevel(groups: List<SettingGroup>, key: String): Int? =
        groups.asSequence().flatMap { it.settings }.firstOrNull { it.key == key }?.let { (it as? Setting.Level)?.value }

    fun hasSetting(groups: List<SettingGroup>, key: String): Boolean =
        groups.any { g -> g.settings.any { it.key == key } }

    fun describeCommand(cmd: WatchCommand): String = when (cmd) {
        WatchCommand.Sync -> "Sync (CB1?)"
        is WatchCommand.SetAnc -> "ANC -> ${ancStrengthName(cmd.mode) ?: if (cmd.mode == ANC_OFF) "off" else "transparency"}"
        is WatchCommand.SetBass -> if (cmd.level == 0) "Ultra Bass Off" else "Ultra Bass ${cmd.level}"
        is WatchCommand.SetEq -> "EQ -> ${diracOptionForWatchEq(cmd.preset).removePrefix("dirac_")}"
        is WatchCommand.SetLowLatency -> "Low Latency -> ${if (cmd.on) "ON" else "OFF"}"
        is WatchCommand.SetSpatial -> "Spatial Audio -> ${if (cmd.on) "ON" else "OFF"}"
        is WatchCommand.SetInEar -> "In-Ear Detection -> ${if (cmd.on) "ON" else "OFF"}"
        is WatchCommand.SetFindMask -> "Find Buds mask=${cmd.mask}"
        is WatchCommand.MediaKey -> "Media op=${cmd.op}"
        is WatchCommand.SetVolume -> "Volume -> ${cmd.volume}"
        is WatchCommand.Seek -> "Seek -> ${cmd.posSec}s"
        is WatchCommand.RequestArt -> "Cover art request"
    }
}
