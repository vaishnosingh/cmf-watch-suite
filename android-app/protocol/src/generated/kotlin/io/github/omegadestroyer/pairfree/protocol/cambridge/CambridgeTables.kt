// Generated from data/cambridge; do not edit.
package io.github.omegadestroyer.pairfree.protocol.cambridge

public object CambridgeWire {
    public const val START: Int = 255
    public const val VERSION: Int = 1
    public const val VENDOR: Int = 10
    public const val ACK: Int = 32768
    public const val MAX_PAYLOAD: Int = 254
    public const val REPLY_MS: Int = 30000
    public const val SPP_UUID: String = "00001101-0000-1000-8000-00805F9B34FB"
    public const val GAIA_UUID: String = "00001107-D102-11E1-9B23-00025B00A5A5"
}
public object CambridgeCommand {
    public const val STATE: Int = 1920
    public const val PRESET: Int = 660
    public const val CONTROLS: Int = 1923
    public const val SET_PRESET: Int = 532
    public const val SET_BAND: Int = 538
    public const val SET_CONTROLS: Int = 1922
    public const val SET_AMBIENT: Int = 1944
    public const val SET_AMBIENT_LEVEL: Int = 1945
    public const val SET_CODEC: Int = 1976
    public const val SET_LANGUAGE: Int = 523
}
public object CambridgeValue {
    public const val AMBIENT_ON: Int = 1
    public const val AMBIENT_OFF: Int = 2
    public const val AMBIENT_MIN: Int = 0
    public const val AMBIENT_MAX: Int = 100
    public const val BAND_HEADER: Int = 6
    public const val BAND_PARAMETER: Int = 2
    public const val BAND_APPLY: Int = 1
    public const val GAIN_SCALE: Int = 60
    public const val GAIN_MIN: Int = -6
    public const val GAIN_MAX: Int = 6
    public const val FIRST_BAND: Int = 1
    public const val LAST_BAND: Int = 5
    public const val NEUTRAL_PRESET: Int = 0
    public const val CUSTOM_PRESET: Int = 6
    public const val CODEC_LOCKED: Int = 3
}
public object CambridgeOffset {
    public const val AMBIENT: Int = 2
    public const val LANGUAGE: Int = 3
    public const val LEFT: Int = 8
    public const val RIGHT: Int = 9
    public const val AMBIENT_LEVEL: Int = 10
    public const val LEFT_FIRMWARE: Int = 11
    public const val RIGHT_FIRMWARE: Int = 14
    public const val ADDRESS_START: Int = 17
    public const val ADDRESS_END: Int = 29
    public const val ACTIVE_CODEC: Int = 31
    public const val CODEC: Int = 32
}
public object CambridgeConnectWire {
    public const val VERSION: Int = 3
    public const val VENDOR: Int = 2974
    public const val FEATURE_MISC: Int = 0
    public const val FEATURE_MODES: Int = 1
    public const val FEATURE_CODEC: Int = 2
    public const val FEATURE_GESTURES: Int = 3
    public const val TYPE_COMMAND: Int = 0
    public const val TYPE_NOTIFICATION: Int = 1
    public const val TYPE_RESPONSE: Int = 2
    public const val TYPE_ERROR: Int = 3
    public const val TX_DELAY_MS: Int = 100
    public const val QTIL_VENDOR: Int = 29
    public const val FEATURE_MUSIC: Int = 5
    public const val FEATURE_GESTURE_CONFIG: Int = 11
}
public object CambridgeConnectMisc {
    public const val GET_MANUFACTURER: Int = 0
    public const val GET_MODEL: Int = 1
    public const val GET_API_LEVEL: Int = 2
    public const val GET_BATTERY_STATE: Int = 3
    public const val GET_FIRMWARE_VERSIONS: Int = 4
    public const val GET_BLUETOOTH_ADDRESSES: Int = 5
    public const val GET_LANGUAGE: Int = 6
    public const val SET_LANGUAGE: Int = 7
    public const val SET_AUTO_POWER_DOWN_TIMEOUT: Int = 8
    public const val GET_AUTO_POWER_DOWN_TIMEOUT: Int = 9
    public const val SET_LEFT_RIGHT_BALANCE: Int = 10
    public const val GET_LEFT_RIGHT_BALANCE: Int = 11
    public const val SET_FIND_HEADPHONES_ALERT: Int = 12
    public const val GET_FIND_HEADPHONES_ALERT: Int = 13
    public const val SWITCH_AMBIENT_NOISE_MODE: Int = 14
    public const val SET_AMBIENT_NOISE_MODE: Int = 15
    public const val GET_AMBIENT_NOISE_MODE: Int = 16
    public const val GET_VARIANT: Int = 17
    public const val SET_AMBIENT_NOISE_TOGGLE_OPTIONS: Int = 18
    public const val GET_AMBIENT_NOISE_TOGGLE_OPTIONS: Int = 19
    public const val SET_LOUDNESS: Int = 20
    public const val GET_LOUDNESS: Int = 21
    public const val GET_DEVICES: Int = 22
    public const val CONNECT_DEVICE: Int = 23
    public const val DISCONNECT_DEVICE: Int = 24
    public const val SET_SIDE_TONE: Int = 25
    public const val GET_SIDE_TONE: Int = 26
    public const val SET_SPATIAL_AUDIO: Int = 27
    public const val GET_SPATIAL_AUDIO: Int = 28
}
public object CambridgeConnectModes {
    public const val SET_GAMING_MODE: Int = 0
    public const val GET_GAMING_MODE: Int = 1
    public const val SET_FLIGHT_MODE: Int = 2
    public const val GET_FLIGHT_MODE: Int = 3
    public const val GET_AUDIO_MODE: Int = 5
    public const val SET_PROXIMITY_MODE: Int = 6
    public const val GET_PROXIMITY_MODE: Int = 7
    public const val SET_MONO_MODE: Int = 8
    public const val GET_MONO_MODE: Int = 9
    public const val SET_SLEEP_MODE: Int = 10
    public const val GET_SLEEP_MODE: Int = 11
}
public object CambridgeConnectCodecCmd {
    public const val SET_ENABLED_CODECS: Int = 0
    public const val GET_ENABLED_CODECS: Int = 1
    public const val GET_AVAILABLE_CODECS: Int = 2
    public const val GET_CURRENT_CODEC: Int = 3
}
public object CambridgeConnectGestureCmd {
    public const val GET_SUPPORTED_GESTURE_CONTROLS: Int = 0
    public const val GET_GESTURE_CONTROLS_ON_OFF: Int = 1
    public const val SET_GESTURE_CONTROLS_ON_OFF: Int = 2
    public const val SET_GESTURE_CONTROL_ON_OFF: Int = 3
}
public object CambridgeConnectAmbientAction {
    public const val OFF: Int = 0
    public const val NOISE_CANCELLING: Int = 1
    public const val TRANSPARENCY: Int = 2
    public const val TOGGLE: Int = 3
}
public object CambridgeConnectAmbientMode {
    public const val OFF: Int = 0
    public const val ANC_HIGH: Int = 1
    public const val TRANSPARENCY_LOW: Int = 2
    public const val ANC_MED: Int = 3
    public const val TRANSPARENCY_HIGH: Int = 4
    public const val ANC_LOW: Int = 5
    public const val TRANSPARENCY_VOICE_FOCUS: Int = 6
    public const val ANC_HIGH_OFF: Int = 7
    public const val ANC_MED_OFF: Int = 8
    public const val ANC_LOW_OFF: Int = 9
}
public object CambridgeConnectCodec {
    public const val SBC: Int = 0
    public const val AAC_LC: Int = 1
    public const val APTX: Int = 2
    public const val APTX_ADAPTIVE: Int = 3
    public const val APTX_ADAPTIVE_LOSSLESS: Int = 4
    public const val APTX_HD: Int = 5
    public const val APTX_LL: Int = 6
    public const val APTX_MONO: Int = 7
    public const val APTX_VOICE: Int = 8
    public const val LDAC: Int = 9
    public const val LHDC: Int = 10
    public const val LC3: Int = 11
}
public object CambridgeConnectGesture {
    public const val PLAY_PAUSE: Int = 0
    public const val NEXT_TRACK: Int = 1
    public const val PREVIOUS_TRACK: Int = 2
    public const val MIC_MUTE: Int = 3
    public const val VOLUME_UP: Int = 4
    public const val VOLUME_DOWN: Int = 5
    public const val ACCEPT_CALL: Int = 6
    public const val REJECT_CALL: Int = 7
    public const val END_CALL: Int = 8
    public const val VOICE_ASSISTANT: Int = 9
    public const val TRANSPARENCY: Int = 10
    public const val ANC: Int = 11
    public const val PAIRING_MODE: Int = 12
    public const val WEAR_DETECT: Int = 13
    public const val AMBIENT_NOISE_MODES: Int = 14
    public const val GAMING_MODE: Int = 15
    public const val POWER_ON_OFF: Int = 240
    public const val CASE_PAIRING: Int = 241
    public const val CASE_FACTORY_RESET: Int = 242
}
public object CambridgeConnectLanguage {
    public const val TONES: Int = 0
    public const val ENGLISH: Int = 1
    public const val GERMAN: Int = 2
    public const val SPANISH: Int = 3
    public const val ITALIAN: Int = 4
    public const val JAPANESE: Int = 5
    public const val KOREAN: Int = 6
    public const val CANTONESE: Int = 7
    public const val MANDARIN: Int = 8
    public const val FRENCH: Int = 9
    public const val CELEBRITY: Int = 10
    public const val OFF: Int = 255
}
public object CambridgeConnectAudioMode {
    public const val BATTERY_SAVER: Int = 0
    public const val HIGH_QUALITY: Int = 1
}
public object CambridgeConnectVirtualizer {
    public const val MODE_1: Int = 1
    public const val MODE_2: Int = 2
}
public object CambridgeConnectCharging {
    public const val NOT_CHARGING: Int = 0
    public const val CHARGING: Int = 1
    public const val MIS_CHARGING: Int = 2
}
public object CambridgeConnectApi {
    public const val TOGGLE_OPTIONS_MAJOR: Int = 1
    public const val TOGGLE_OPTIONS_MINOR: Int = 9
    public const val LOUDNESS_MINOR: Int = 14
    public const val DEVICES_MINOR: Int = 15
    public const val SIDE_TONE_MINOR: Int = 17
}
public object CambridgeConnectMusic {
    public const val GET_STATE: Int = 0
    public const val GET_PRESETS: Int = 1
    public const val GET_SET: Int = 2
    public const val SET_SET: Int = 3
    public const val GET_BAND_COUNT: Int = 4
    public const val GET_BAND_CONFIG: Int = 5
    public const val SET_GAINS: Int = 6
    public const val NOTIFY_SET_CHANGE: Int = 1
    public const val NOTIFY_BAND_CHANGE: Int = 2
    public const val USER_SET: Int = 63
    public const val GAIN_FACTOR: Int = 60
    public const val BAND_LENGTH: Int = 7
}
public object CambridgeConnectGestureConfig {
    public const val GET_TOUCHPADS: Int = 0
    public const val GET_GESTURES: Int = 1
    public const val GET_CONTEXTS: Int = 2
    public const val GET_ACTIONS: Int = 3
    public const val GET_CONFIG: Int = 4
    public const val SET_CONFIG: Int = 5
    public const val RESET: Int = 6
    public const val NOTIFY_CHANGED: Int = 0
    public const val NOTIFY_RESET: Int = 1
}
public object CambridgeConnectTouchGesture {
    public const val TAP: Int = 0
    public const val SWIPE_UP: Int = 1
    public const val SWIPE_DOWN: Int = 2
    public const val TAP_AND_SWIPE_UP: Int = 3
    public const val TAP_AND_SWIPE_DOWN: Int = 4
    public const val DOUBLE_TAP: Int = 5
    public const val LONG_PRESS: Int = 6
    public const val EXTENDED_LONG_PRESS: Int = 7
}
public object CambridgeConnectTouchContext {
    public const val PASSTHROUGH_GLOBAL: Int = 0
    public const val MEDIA_PLAYER_STREAMING: Int = 1
    public const val MEDIA_PLAYER_IDLE: Int = 2
    public const val VOICE_IN_CALL: Int = 3
    public const val VOICE_INCOMING: Int = 4
    public const val VOICE_OUTGOING: Int = 5
    public const val VOICE_IN_CALL_WITH_HELD: Int = 6
    public const val HANDSET_DISCONNECTED: Int = 7
    public const val HANDSET_CONNECTED: Int = 8
}
public object CambridgeConnectTouchAction {
    public const val MEDIA_PLAY_PAUSE_TOGGLE: Int = 0
    public const val MEDIA_STOP: Int = 1
    public const val MEDIA_NEXT_TRACK: Int = 2
    public const val MEDIA_PREVIOUS_TRACK: Int = 3
    public const val MEDIA_SEEK_FORWARD: Int = 4
    public const val MEDIA_SEEK_BACKWARD: Int = 5
    public const val VOICE_ACCEPT_CALL: Int = 6
    public const val VOICE_REJECT_CALL: Int = 7
    public const val VOICE_HANG_UP_CALL: Int = 8
    public const val VOICE_TRANSFER_CALL: Int = 9
    public const val VOICE_CALL_CYCLE: Int = 10
    public const val VOICE_JOIN_CALLS: Int = 11
    public const val VOICE_MIC_MUTE_TOGGLE: Int = 12
    public const val GAMING_MODE_TOGGLE: Int = 13
    public const val ANC_ENABLE_TOGGLE: Int = 14
    public const val ANC_NEXT_MODE: Int = 15
    public const val VOLUME_UP: Int = 16
    public const val VOLUME_DOWN: Int = 17
    public const val RECONNECT_MRU_HANDSET: Int = 18
    public const val VA_PRIVACY_TOGGLE: Int = 19
    public const val VA_FETCH_QUERY: Int = 20
    public const val VA_PTT: Int = 21
    public const val VA_CANCEL: Int = 22
    public const val VA_FETCH: Int = 23
    public const val VA_QUERY: Int = 24
    public const val DISCONNECT_LRU_HANDSET: Int = 25
    public const val VOICE_JOIN_CALLS_HANG_UP: Int = 26
}
public object CambridgeConnectTouchpad {
    public const val SINGLE: Int = 0
    public const val RIGHT: Int = 1
    public const val LEFT: Int = 2
    public const val BOTH: Int = 3
}
public object CambridgeConnectPeer {
    public const val PAIRED: Int = 0
    public const val CONNECTED: Int = 1
    public const val CONNECTED_PRIMARY: Int = 2
}
public val CAMBRIDGE_CONNECT_AUTO_OFF: List<Int> = listOf(1800, 3600, 0)
public object CambridgeValues {
    public val LANGUAGES: List<String> = listOf("yue", "zh", "en", "fr", "de", "it", "ja", "es")
    public val CODECS: List<String> = listOf("sbc", "aac", "aptx", "aac_aptx")
    public val CONTROLS: List<String> = listOf("play_pause", "next", "previous", "volume_up", "volume_down", "accept_call", "reject_call", "end_call", "assistant", "ambient")
    public val PRESETS: List<Pair<String, List<Int>>> = listOf(
        "neutral" to listOf(0, 0, 0, 0, 0),
        "immersive" to listOf(0, -2, 0, 1, 0),
        "rnb" to listOf(3, 3, 0, 3, 0),
        "electronic" to listOf(0, 4, 0, 1, 5),
        "rock" to listOf(0, 3, 0, 1, 0),
        "voice" to listOf(-6, -2, 0, 6, 0),
    )
}
internal val CAMBRIDGE_MODELS: List<CambridgeModel> = listOf(
    CambridgeModel("Melomania 1+", listOf(), false, 9, false, null),
    CambridgeModel("Melomania Touch", listOf(), true, 10, false, null),
    CambridgeModel("Melomania A100", listOf(), true, 0, true, ConnectConfig(headphones = false, touch = true, mono = true, sleep = true, loudness = true, sideTone = false, connected = true, codec = true, spatial = false, adaptive = true, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = true, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0), "Blues" to listOf(-4.2, -1.7, -1.0, -1.4, 1.2, 2.4, 2.8), "Electronic" to listOf(0.9, 1.7, 0.9, -0.7, 0.2, 0.9, -1.2), "Natural" to listOf(-0.3, -0.2, -0.1, 0.0, 0.0, -0.1, -3.6), "Rock" to listOf(1.4, 4.8, 1.1, 0.4, 1.4, 0.8, -1.7), "Voice" to listOf(-6.0, -4.6, -1.0, 0.4, 3.0, 3.8, -4.7)))),
    CambridgeModel("Melomania A100 SE", listOf(), true, 0, true, ConnectConfig(headphones = false, touch = true, mono = true, sleep = true, loudness = true, sideTone = false, connected = true, codec = true, spatial = true, adaptive = true, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = true, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0), "Blues" to listOf(-4.2, -1.7, -1.0, -1.4, 1.2, 2.4, 2.8), "Electronic" to listOf(0.9, 1.7, 0.9, -0.7, 0.2, 0.9, -1.2), "Natural" to listOf(-0.3, -0.2, -0.1, 0.0, 0.0, -0.1, -3.6), "Rock" to listOf(1.4, 4.8, 1.1, 0.4, 1.4, 0.8, -1.7), "Voice" to listOf(-6.0, -4.6, -1.0, 0.4, 3.0, 3.8, -4.7)))),
    CambridgeModel("Melomania M100", listOf("Melomania T100"), true, 0, true, ConnectConfig(headphones = false, touch = true, mono = true, sleep = true, loudness = false, sideTone = false, connected = false, codec = false, spatial = false, adaptive = false, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = true, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0), "Blues" to listOf(-4.2, -1.7, -1.0, -1.4, 1.2, 2.4, 2.8), "Electronic" to listOf(0.9, 1.7, 0.9, -0.7, 0.2, 0.9, -1.2), "Natural" to listOf(-0.3, -0.2, -0.1, 0.0, 0.0, -0.1, -3.6), "Rock" to listOf(1.4, 4.8, 1.1, 0.4, 1.4, 0.8, -1.7), "Voice" to listOf(-6.0, -4.6, -1.0, 0.4, 3.0, 3.8, -4.7)))),
    CambridgeModel("Melomania P100", listOf(), true, 0, true, ConnectConfig(headphones = true, touch = false, mono = false, sleep = false, loudness = false, sideTone = true, connected = true, codec = false, spatial = false, adaptive = false, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = true, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0), "Blues" to listOf(0.0, -4.5, 0.0, 0.0, 1.4, 0.5, 1.7), "Electronic" to listOf(0.0, 2.5, 0.4, 0.0, 2.2, 0.0, 0.7), "Natural" to listOf(0.0, 0.0, 0.0, 0.0, -2.1, -4.2, 0.2), "Rock" to listOf(-0.9, 3.0, 0.6, -0.3, 2.5, 0.0, -0.6), "Voice" to listOf(-5.4, 2.5, 1.5, 2.0, 1.5, 0.2, -0.9)))),
    CambridgeModel("Melomania P100 SE", listOf(), true, 0, true, ConnectConfig(headphones = true, touch = false, mono = false, sleep = false, loudness = true, sideTone = true, connected = true, codec = false, spatial = false, adaptive = false, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = true, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0), "Blues" to listOf(0.0, -4.5, 0.0, 0.0, 1.4, 0.5, 1.7), "Electronic" to listOf(0.0, 2.5, 0.4, 0.0, 2.2, 0.0, 0.7), "Natural" to listOf(0.0, 0.0, 0.0, 0.0, -2.1, -4.2, 0.2), "Rock" to listOf(-0.9, 3.0, 0.6, -0.3, 2.5, 0.0, -0.6), "Voice" to listOf(-5.4, 2.5, 1.5, 2.0, 1.5, 0.2, -0.9)))),
    CambridgeModel("Melomania X100", listOf(), true, 0, true, ConnectConfig(headphones = false, touch = false, mono = false, sleep = false, loudness = false, sideTone = false, connected = false, codec = false, spatial = false, adaptive = false, eqMinDb = -9.0, eqMaxDb = 3.0, eqCustom = false, eqPresets = listOf("Flat" to listOf(0.0, 0.0, 0.0, 0.0, 0.0), "Rock" to listOf(0.0, 2.0, 0.0, 1.0, 0.0), "Jazz" to listOf(0.0, 3.0, 0.0, 1.0, 4.0), "R&B" to listOf(2.0, 2.0, 0.0, 2.0, 0.0), "Voice" to listOf(-6.0, -2.0, 0.0, 6.0, 0.0)))),
)
