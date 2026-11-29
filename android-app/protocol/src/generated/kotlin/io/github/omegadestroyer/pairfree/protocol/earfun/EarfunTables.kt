// Generated from data/earfun by the generateEarfunTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.earfun

/** The Qualcomm models' commands (data/earfun/commands.json, qualcomm): GAIA vendor 000A, command 03 and this number. */
public object EarfunQcc {
    public const val SERVICE_UUID: String = "00001101-0000-1000-8000-00805F9B34FB"
    public const val VENDOR: Int = 0x000A
    public const val COMMAND_PREFIX: Int = 0x03
    public val REPLY_PREFIXES: Set<Int> = setOf(0x83, 0x03)
    public const val EQ_VENDOR: Int = 0x001D
    public const val EQ_COMMAND: Int = 0x0E01
    public const val GET_API_LEVEL: Int = 4
    public const val GET_LEFT_BATTERY: Int = 6
    public const val GET_RIGHT_BATTERY: Int = 7
    public const val RESTART: Int = 8
    public const val GET_FW_VERSION: Int = 9
    public const val SET_KEY: Int = 10
    public const val GET_KEY: Int = 11
    public const val SET_GAME_MODE: Int = 18
    public const val GET_GAME_MODE: Int = 19
    public const val SET_NOISE_MODE: Int = 20
    public const val GET_NOISE_MODE: Int = 21
    public const val SET_NAME: Int = 22
    public const val GET_BOX_BATTERY: Int = 23
    public const val GET_COLOR: Int = 24
    public const val SET_VOICE_TIP: Int = 32
    public const val GET_VOICE_TIP: Int = 33
    public const val GET_MULTIPOINT: Int = 38
    public const val SET_MULTIPOINT: Int = 39
    public const val CONNECT_DEVICE: Int = 41
    public const val DISCONNECT_DEVICE: Int = 42
    public const val NEW_CONNECT: Int = 43
    public const val GET_DEVICE_LIST: Int = 44
    public const val SET_QUALITY: Int = 46
    public const val GET_QUALITY: Int = 47
    public const val SET_MIC: Int = 48
    public const val GET_MIC: Int = 49
    public const val SET_FIND: Int = 50
    public const val GET_FIND: Int = 51
    public const val SET_DISABLE_KEY: Int = 52
    public const val GET_DISABLE_KEY: Int = 53
    public const val RESET: Int = 54
    public const val SET_VOICE_VOLUME: Int = 56
    public const val GET_VOICE_VOLUME: Int = 57
    public const val SET_NOISE_CANCEL_MODE: Int = 58
    public const val GET_NOISE_CANCEL_MODE: Int = 59
    public const val SET_AMBIENT_MODE: Int = 60
    public const val GET_AMBIENT_MODE: Int = 61
    public const val SET_AUTO_OFF: Int = 71
    public const val GET_AUTO_OFF: Int = 72
    public const val SET_CHECK_EAR: Int = 73
    public const val GET_CHECK_EAR: Int = 74
    public const val SET_FAST_PAIR: Int = 75
    public const val GET_FAST_PAIR: Int = 76
    public const val GET_AUDIO_MODE: Int = 77
    public const val GET_PLAY_STATE: Int = 80
    public const val SET_CONTROL_PLAY: Int = 81
    public const val WAKE_UP_STATE: Int = 82
    public const val SET_VOICE_PROTECT: Int = 83
    public const val GET_VOICE_PROTECT: Int = 84
    public const val SET_BALANCE: Int = 85
    public const val GET_BALANCE: Int = 86
    public const val SET_PLAY_PHONE: Int = 87
    public const val GET_PLAY_PHONE_LIST: Int = 88
    public const val GET_SN: Int = 89
    public const val SET_KEY_EVENT: Int = 96
    public const val GET_EVENT: Int = 97
    public const val SET_USB_CHARGE: Int = 99
    public const val GET_USB_CHARGE: Int = 100
    public const val SET_VOICE_WIZARD: Int = 112
    public const val GET_VOICE_WIZARD: Int = 113
    public const val SET_AMBIENT_VOICE: Int = 114
    public const val GET_AMBIENT_VOICE: Int = 115
    public const val SET_MIC_MUTE: Int = 116
    public const val GET_MIC_MUTE: Int = 117
    public const val SET_CALL_ENV: Int = 118
    public const val GET_CALL_ENV: Int = 119
    public const val GET_MUSIC_INFO: Int = 120
    public const val SET_VOLUME: Int = 128
    public const val GET_VOLUME: Int = 129
    public const val SET_SPATIAL_AUDIO: Int = 132
    public const val GET_SPATIAL_AUDIO: Int = 133
    /** Factory reset, renaming, firmware update and device management: never sent. */
    public val NEVER_SEND: Set<Int> = setOf(22, 41, 42, 43, 54, 87)
    /** Restarting and powering off: sent only from an action the user confirms on screen. */
    public val CONFIRM: Set<Int> = setOf(8, 81)
    /** Reads that return phones' names and addresses or a serial number: never sent. */
    public val PRIVATE: Set<Int> = setOf(44, 88, 89)
    public val NAMES: Map<Int, String> = mapOf(4 to "GET_API_LEVEL", 6 to "GET_LEFT_BATTERY", 7 to "GET_RIGHT_BATTERY", 8 to "RESTART", 9 to "GET_FW_VERSION", 10 to "SET_KEY", 11 to "GET_KEY", 18 to "SET_GAME_MODE", 19 to "GET_GAME_MODE", 20 to "SET_NOISE_MODE", 21 to "GET_NOISE_MODE", 22 to "SET_NAME", 23 to "GET_BOX_BATTERY", 24 to "GET_COLOR", 32 to "SET_VOICE_TIP", 33 to "GET_VOICE_TIP", 38 to "GET_MULTIPOINT", 39 to "SET_MULTIPOINT", 41 to "CONNECT_DEVICE", 42 to "DISCONNECT_DEVICE", 43 to "NEW_CONNECT", 44 to "GET_DEVICE_LIST", 46 to "SET_QUALITY", 47 to "GET_QUALITY", 48 to "SET_MIC", 49 to "GET_MIC", 50 to "SET_FIND", 51 to "GET_FIND", 52 to "SET_DISABLE_KEY", 53 to "GET_DISABLE_KEY", 54 to "RESET", 56 to "SET_VOICE_VOLUME", 57 to "GET_VOICE_VOLUME", 58 to "SET_NOISE_CANCEL_MODE", 59 to "GET_NOISE_CANCEL_MODE", 60 to "SET_AMBIENT_MODE", 61 to "GET_AMBIENT_MODE", 71 to "SET_AUTO_OFF", 72 to "GET_AUTO_OFF", 73 to "SET_CHECK_EAR", 74 to "GET_CHECK_EAR", 75 to "SET_FAST_PAIR", 76 to "GET_FAST_PAIR", 77 to "GET_AUDIO_MODE", 80 to "GET_PLAY_STATE", 81 to "SET_CONTROL_PLAY", 82 to "WAKE_UP_STATE", 83 to "SET_VOICE_PROTECT", 84 to "GET_VOICE_PROTECT", 85 to "SET_BALANCE", 86 to "GET_BALANCE", 87 to "SET_PLAY_PHONE", 88 to "GET_PLAY_PHONE_LIST", 89 to "GET_SN", 96 to "SET_KEY_EVENT", 97 to "GET_EVENT", 99 to "SET_USB_CHARGE", 100 to "GET_USB_CHARGE", 112 to "SET_VOICE_WIZARD", 113 to "GET_VOICE_WIZARD", 114 to "SET_AMBIENT_VOICE", 115 to "GET_AMBIENT_VOICE", 116 to "SET_MIC_MUTE", 117 to "GET_MIC_MUTE", 118 to "SET_CALL_ENV", 119 to "GET_CALL_ENV", 120 to "GET_MUSIC_INFO", 128 to "SET_VOLUME", 129 to "GET_VOLUME", 132 to "SET_SPATIAL_AUDIO", 133 to "GET_SPATIAL_AUDIO")
}

/** EarFun's own commands (data/earfun/commands.json, earfun), two bytes each. */
public object EarfunCommand {
    public const val SERVICE_UUID: String = "00001101-0000-1000-8000-00805F9B34FB"
    public const val START: Int = 0xEF
    public const val END: Int = 0xFE
    public const val RESET: Int = 0x1000
    public const val GET_VERSION: Int = 0x1010
    public const val GET_COLOR: Int = 0x1012
    public const val GET_BATTERY: Int = 0x1014
    public const val GET_CHARGE: Int = 0x1016
    public const val GET_BOX_BATTERY: Int = 0x1018
    public const val GET_BOX_CHARGE: Int = 0x1020
    public const val GET_PLAY_STATE: Int = 0x1022
    public const val GET_AUDIO_MODE: Int = 0x1024
    public const val SET_NAME: Int = 0x2015
    public const val SET_CONTROL_PLAY: Int = 0x2025
    public const val GET_GAME_MODE: Int = 0x2030
    public const val SET_GAME_MODE: Int = 0x2035
    public const val GET_FIND: Int = 0x2050
    public const val SET_FIND: Int = 0x2055
    public const val GET_DISABLE_KEY: Int = 0x2060
    public const val SET_DISABLE_KEY: Int = 0x2065
    public const val GET_KEY: Int = 0x2070
    public const val SET_KEY: Int = 0x2075
    public const val GET_KEY_CUSTOM_NOISE: Int = 0x2071
    public const val SET_KEY_CUSTOM_NOISE: Int = 0x2076
    public const val GET_NOISE: Int = 0x2080
    public const val SET_NOISE: Int = 0x2085
    public const val SET_EQ: Int = 0x2095
    public const val GET_QUALITY: Int = 0x2100
    public const val SET_QUALITY: Int = 0x2105
    public const val GET_VOICE_WIZARD: Int = 0x2110
    public const val SET_VOICE_WIZARD: Int = 0x2115
    public const val GET_VOICE_VOLUME: Int = 0x2120
    public const val SET_VOICE_VOLUME: Int = 0x2125
    public const val GET_AUTO_OFF: Int = 0x2130
    public const val SET_AUTO_OFF: Int = 0x2135
    public const val GET_MULTIPOINT: Int = 0x2140
    public const val SET_MULTIPOINT: Int = 0x2145
    public const val GET_DEVICE_LIST: Int = 0x2150
    public const val CONNECT_DEVICE: Int = 0x2165
    public const val DISCONNECT_DEVICE: Int = 0x2175
    public const val NEW_CONNECT: Int = 0x2185
    public const val GET_SPATIAL_AUDIO: Int = 0x2190
    public const val SET_SPATIAL_AUDIO: Int = 0x2195
    public const val GET_MIC: Int = 0x2200
    public const val SET_MIC: Int = 0x2205
    public const val GET_ALL_INFO: Int = 0x2210
    public const val GET_AMBIENT_MODE: Int = 0x2300
    public const val SET_AMBIENT_MODE: Int = 0x2305
    public const val GET_NOISE_CANCEL_MODE: Int = 0x2310
    public const val SET_NOISE_CANCEL_MODE: Int = 0x2315
    public const val GET_VOICE_PROTECT: Int = 0x2320
    public const val SET_VOICE_PROTECT: Int = 0x2325
    public const val GET_BALANCE: Int = 0x2330
    public const val SET_BALANCE: Int = 0x2335
    public const val GET_BASS: Int = 0x2340
    public const val SET_BASS: Int = 0x2345
    public const val GET_MANNER_MODE: Int = 0x2350
    public const val SET_MANNER_MODE: Int = 0x2355
    public const val SET_KEY_EVENT: Int = 0x2360
    public const val GET_EVENT: Int = 0x2365
    public const val GET_GAME_EQ: Int = 0x2375
    public const val SET_GAME_EQ: Int = 0x2380
    public const val GET_DAC: Int = 0x2390
    public const val SET_DAC: Int = 0x2395
    public const val GET_MUSIC_INFO: Int = 0x2405
    public const val SET_VOLUME: Int = 0x2410
    public const val GET_VOLUME: Int = 0x2415
    /** Factory reset, renaming and device management: never sent. */
    public val NEVER_SEND: Set<Int> = setOf(0x1000, 0x2015, 0x2165, 0x2175, 0x2185)
    /** Powering off: sent only from an action the user confirms on screen. */
    public val CONFIRM: Set<Int> = setOf(0x2025)
    /** Reads that return phones' names and addresses: never sent. */
    public val PRIVATE: Set<Int> = setOf(0x2150)
    public val NAMES: Map<Int, String> = mapOf(0x1000 to "RESET", 0x1010 to "GET_VERSION", 0x1012 to "GET_COLOR", 0x1014 to "GET_BATTERY", 0x1016 to "GET_CHARGE", 0x1018 to "GET_BOX_BATTERY", 0x1020 to "GET_BOX_CHARGE", 0x1022 to "GET_PLAY_STATE", 0x1024 to "GET_AUDIO_MODE", 0x2015 to "SET_NAME", 0x2025 to "SET_CONTROL_PLAY", 0x2030 to "GET_GAME_MODE", 0x2035 to "SET_GAME_MODE", 0x2050 to "GET_FIND", 0x2055 to "SET_FIND", 0x2060 to "GET_DISABLE_KEY", 0x2065 to "SET_DISABLE_KEY", 0x2070 to "GET_KEY", 0x2075 to "SET_KEY", 0x2071 to "GET_KEY_CUSTOM_NOISE", 0x2076 to "SET_KEY_CUSTOM_NOISE", 0x2080 to "GET_NOISE", 0x2085 to "SET_NOISE", 0x2095 to "SET_EQ", 0x2100 to "GET_QUALITY", 0x2105 to "SET_QUALITY", 0x2110 to "GET_VOICE_WIZARD", 0x2115 to "SET_VOICE_WIZARD", 0x2120 to "GET_VOICE_VOLUME", 0x2125 to "SET_VOICE_VOLUME", 0x2130 to "GET_AUTO_OFF", 0x2135 to "SET_AUTO_OFF", 0x2140 to "GET_MULTIPOINT", 0x2145 to "SET_MULTIPOINT", 0x2150 to "GET_DEVICE_LIST", 0x2165 to "CONNECT_DEVICE", 0x2175 to "DISCONNECT_DEVICE", 0x2185 to "NEW_CONNECT", 0x2190 to "GET_SPATIAL_AUDIO", 0x2195 to "SET_SPATIAL_AUDIO", 0x2200 to "GET_MIC", 0x2205 to "SET_MIC", 0x2210 to "GET_ALL_INFO", 0x2300 to "GET_AMBIENT_MODE", 0x2305 to "SET_AMBIENT_MODE", 0x2310 to "GET_NOISE_CANCEL_MODE", 0x2315 to "SET_NOISE_CANCEL_MODE", 0x2320 to "GET_VOICE_PROTECT", 0x2325 to "SET_VOICE_PROTECT", 0x2330 to "GET_BALANCE", 0x2335 to "SET_BALANCE", 0x2340 to "GET_BASS", 0x2345 to "SET_BASS", 0x2350 to "GET_MANNER_MODE", 0x2355 to "SET_MANNER_MODE", 0x2360 to "SET_KEY_EVENT", 0x2365 to "GET_EVENT", 0x2375 to "GET_GAME_EQ", 0x2380 to "SET_GAME_EQ", 0x2390 to "GET_DAC", 0x2395 to "SET_DAC", 0x2405 to "GET_MUSIC_INFO", 0x2410 to "SET_VOLUME", 0x2415 to "GET_VOLUME")
}

/** What EarFun's app writes and reads for each setting (data/earfun/commands.json, values), by table name. */
public object EarfunValues {
    public val AUTO_OFF: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("5" to 1, "10" to 2, "30" to 3, "60" to 4, "120" to 5, "never" to 255), "earfun" to mapOf("5" to 1, "10" to 2, "30" to 3, "60" to 4, "90" to 5, "120" to 6, "never" to 255), "wave_pro_x" to mapOf("90" to 2, "30" to 3, "60" to 4, "120" to 5, "never" to 255))
    public val VOICE_VOLUME: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("100" to 0, "75" to 1, "50" to 2, "25" to 3, "0" to 4), "earfun" to mapOf("0" to 1, "25" to 2, "50" to 3, "75" to 4, "100" to 5))
    public val VOICE_PROTECT: Map<String, Int> = mapOf("off" to 0, "90" to 1, "80" to 2, "70" to 3, "60" to 4, "50" to 5)
    public val NOISE_CANCEL_MODE: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("default" to 0, "wind" to 1, "mode1" to 2, "mode2" to 3, "mode3" to 4, "adaptive" to 5, "balance" to 6, "ear_adaptive" to 7), "air_pro_4" to mapOf("ear_adaptive" to 0, "wind" to 1, "default" to 2, "balance" to 3, "adaptive" to 4), "air_pro_4_plus" to mapOf("ear_adaptive" to 0, "wind" to 1, "level4" to 2, "level3" to 3, "adaptive" to 4, "level2" to 5, "level1" to 6), "wave_pro_x" to mapOf("adaptive" to 0, "wind" to 1, "level4" to 2, "level3" to 3, "level2" to 4, "level1" to 5, "ear_adaptive" to 6), "air_pro_4i" to mapOf("default" to 1, "balance" to 2, "wind" to 3, "adaptive" to 4))
    public val AMBIENT_MODE: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("default" to 0, "total" to 1), "earfun" to mapOf("default" to 1, "natural" to 2))
    public val KEY_ACTIONS: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("none" to 16, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "call_repeat" to 13), "earfun" to mapOf("none" to 0, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "power_off" to 10, "call_repeat" to 11, "multipoint" to 12), "clip" to mapOf("none" to 0, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "power_off" to 10, "call_repeat" to 11, "bass" to 12, "privacy_mode" to 13), "air_pro_4i" to mapOf("none" to 0, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "power_off" to 10, "call_repeat" to 11, "spatial_audio" to 12, "ambient_off" to 14, "anc_ambient" to 15), "clip_2" to mapOf("none" to 0, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "power_off" to 10, "call_repeat" to 11, "bass" to 12, "privacy_mode" to 13, "switch_calls" to 17, "mic_mute" to 18, "answer_hang_up" to 19, "decline_call" to 20), "qualcomm_call" to mapOf("none" to 16, "answer_hang_up" to 1, "decline_call" to 4, "mic_mute" to 5, "switch_calls" to 6, "anc_off" to 8), "wave_pro_x" to mapOf("none" to 0, "play_pause" to 1, "volume_up" to 2, "volume_down" to 3, "previous" to 4, "next" to 5, "voice_assistant" to 6, "game_mode" to 7, "noise_control" to 8, "anc_off" to 9, "call_repeat" to 12, "multipoint" to 13, "mic_mute" to 80))
    public val KEY_GESTURES: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("single" to 1, "double" to 2, "triple" to 3, "hold" to 17, "triple_call" to 6, "hold_call" to 19), "wave_pro_x" to mapOf("single" to 1, "double" to 2, "hold" to 3, "single_call" to 80, "hold_call" to 82))
    public val KEY_BUTTONS: Map<String, Map<String, Int>> = mapOf("wave_pro_x" to mapOf("plus" to 1, "minus" to 2, "nc" to 3, "nc_call" to 81))
    public val QUALITY_BITS: Map<String, Map<String, Int>> = mapOf("qualcomm" to mapOf("aptx" to 1, "aptx_adaptive" to 2, "ldac" to 8, "aptx_lossless" to 16), "earfun" to mapOf("aptx" to 1, "aptx_adaptive" to 2, "ldac" to 4))
    public val VOICE_LANGUAGE: Map<String, Map<String, Int>> = mapOf("earfun" to mapOf("english" to 1, "japanese" to 2, "chinese" to 3, "german" to 4))
    /** A slider position (-10 to 10) as a gain on the 10-band models (data/earfun/eq_presets.json, gain_db). */
    public val GAIN_DB: List<Double> = listOf(-6.0, -5.0, -4.0, -3.5, -3.0, -2.5, -2.0, -1.5, -1.0, -0.5, 0.0, 0.5, 1.0, 1.5, 2.0, 2.5, 3.0, 3.5, 4.0, 5.0, 6.0)
    /** EarFun's preset curves as slider positions, by list (10 or 6 bands). */
    public val PRESETS: Map<String, List<Pair<String, List<Int>>>> = mapOf(
        "10" to listOf(
            "Rock" to listOf(4, 5, 2, 0, 0, 1, 2, 3, 3, 2),
            "Pop" to listOf(3, 4, 0, 0, 0, 0, 2, 3, 3, 3),
            "Country" to listOf(0, 1, 0, 0, 1, 0, 0, 2, 1, 2),
            "R&B" to listOf(2, 3, 1, 0, 0, 0, 1, 2, 0, 1),
            "Classical" to listOf(-3, -2, -1, 1, 1, 0, 1, 1, 2, 3),
            "Jazz" to listOf(0, 0, 0, 1, 1, 0, 1, 2, 1, 2),
            "Electronic" to listOf(1, 2, 0, 0, 2, 0, 2, 4, 6, 4),
            "Dance" to listOf(0, 4, 0, 0, 2, 0, 2, 4, 1, 0),
            "Hip-Hop" to listOf(2, 4, 0, 0, 3, 2, 1, 7, 0, 0),
            "Metal" to listOf(0, 2, 0, 2, 3, 0, 2, 4, 6, 7),
            "Blues" to listOf(0, 0, 0, 1, 2, 0, 1, 3, 1, 2),
            "Soul" to listOf(3, 3, 1, 0, 0, 0, 1, 2, 2, 2),
            "Hits" to listOf(2, 4, 1, -1, 0, 3, 1, 3, 0, 0),
            "Latin" to listOf(3, 3, 0, 0, 0, 3, 0, 2, 0, 2),
            "Natural" to listOf(-5, -4, -2, 0, -1, -1, 0, -1, 0, 0),
            "Vocal Enhancement" to listOf(0, 0, 0, 1, 4, 5, 4, 2, 0, 0),
            "Vocal Attenuation" to listOf(0, 0, 0, -1, -4, -5, -4, -2, 0, 0),
            "Bass Boost 1" to listOf(2, 3, 0, 0, 0, 0, 0, 0, 0, 0),
            "Bass Boost 2" to listOf(3, 6, 0, 0, 0, 0, 0, 0, 0, 0),
            "Bass Boost 3" to listOf(4, 9, 0, 0, 0, 0, 0, 0, 0, 0),
            "Bass Reducer 1" to listOf(-4, -3, -2, 0, 0, 0, 0, 0, 0, 0),
            "Bass Reducer 2" to listOf(-8, -6, -3, 0, 0, 0, 0, 0, 0, 0),
            "Bass Reducer 3" to listOf(-10, -10, -6, 0, 0, 0, 0, 0, 0, 0),
            "Treble Boost 1" to listOf(0, 0, 0, 0, 0, 0, 0, 2, 3, 3),
            "Treble Boost 2" to listOf(0, 0, 0, 0, 0, 0, 0, 3, 6, 6),
            "Treble Boost 3" to listOf(0, 0, 0, 0, 0, 0, 0, 6, 10, 10),
            "Treble Reducer 1" to listOf(0, 0, 0, 0, 0, 0, 0, -2, -3, -3),
            "Treble Reducer 2" to listOf(0, 0, 0, 0, 0, 0, 0, -3, -6, -6),
            "Treble Reducer 3" to listOf(0, 0, 0, 0, 0, 0, 0, -6, -10, -10),
        ),
        "6" to listOf(
            "Bass Boost 1" to listOf(8, 0, 0, 0, 0, 0),
            "Treble Boost 1" to listOf(0, 0, 0, 0, 0, 6),
            "Bass Reducer 1" to listOf(-6, -3, 2, 0, 0, 0),
            "Treble Reducer 1" to listOf(0, 0, 0, -2, -6, -6),
        ),
    )
}

/** Every model in data/earfun/devices.json. */
internal val EARFUN_MODELS: List<EarfunModel> = listOf(
    EarfunModel(
        listOf("TW400"), "EarFun Free Pro 3", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("qualcomm", listOf("default", "wind")), EarfunSubMode("qualcomm", listOf("default", "total"))),
        game = true, multipoint = true, mic = true, promptVolume = true, find = true,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none")), "both", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = true,
        quality = listOf("aptx", "aptx_adaptive"), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("voice_tip"),
    ),
    EarfunModel(
        listOf("TW500", "TW500_3072"), "EarFun Air Pro 3", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("qualcomm", listOf("default", "wind")), null),
        game = true, multipoint = true, mic = true, promptVolume = true, find = true,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none")), "both", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = true,
        quality = listOf("aptx", "aptx_adaptive"), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("voice_tip"),
    ),
    EarfunModel(
        listOf("TW600"), "EarFun Air Pro 4", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("air_pro_4", listOf("default", "balance", "adaptive", "ear_adaptive", "wind")), EarfunSubMode("qualcomm", listOf("default", "total"))),
        game = true, multipoint = true, mic = true, promptVolume = true, find = true,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "qualcomm",
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "none")), "each", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf("ldac", "aptx", "aptx_adaptive", "aptx_lossless"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = true, multipointRestart = true, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("voice_tip", "codec"),
    ),
    EarfunModel(
        listOf("TW700", "TW700AI"), "EarFun Air Pro 4+", listOf("EarFun Air Pro 4+AI"), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("air_pro_4_plus", listOf("ear_adaptive", "adaptive", "level4", "level3", "level2", "level1", "wind")), EarfunSubMode("qualcomm", listOf("default", "total"))),
        game = true, multipoint = true, mic = true, promptVolume = true, find = true,
        hearingProtection = true, spatial = false, inEar = true, caseChargeBit = true,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "qualcomm",
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "none"), "triple_call" to listOf("switch_calls", "mic_mute", "anc_off", "none"), "hold_call" to listOf("answer_hang_up", "decline_call", "mic_mute", "anc_off", "none")), "each", callMap = "qualcomm_call"),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index_cr", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = true,
        quality = listOf("ldac", "aptx", "aptx_adaptive", "aptx_lossless"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = true, restart = true, powerOff = true,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("balance", "voice_tip", "codec"),
    ),
    EarfunModel(
        listOf("TW800"), "EarFun Air Pro 5", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("air_pro_4_plus", listOf("ear_adaptive", "adaptive", "level4", "level3", "level2", "level1", "wind")), EarfunSubMode("qualcomm", listOf("default", "total"))),
        game = true, multipoint = true, mic = true, promptVolume = true, find = true,
        hearingProtection = true, spatial = false, inEar = true, caseChargeBit = true,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "qualcomm",
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "none"), "triple_call" to listOf("switch_calls", "mic_mute", "anc_off", "none"), "hold_call" to listOf("answer_hang_up", "decline_call", "mic_mute", "anc_off", "none")), "each", callMap = "qualcomm_call"),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index_cr", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = true,
        quality = listOf("ldac", "aptx", "aptx_adaptive", "aptx_lossless"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = true, restart = true, powerOff = true,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("balance", "voice_tip", "codec"),
    ),
    EarfunModel(
        listOf("TWA01", "TW201"), "EarFun Air S", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), null, null),
        game = true, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none")), null, callMap = null),
        eq = EarfunEqSpec(listOf(63.0, 180.0, 500.0, 1000.0, 8000.0, 15000.0), listOf(0.7, 0.6, 0.6, 0.6, 0.6, 0.6), "index", positionGain = true, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "6", fixedAfter = listOf(EarfunFixedBand(33.0, 0.5, 4.5), EarfunFixedBand(200.0, 0.6, -4.5), EarfunFixedBand(2000.0, 0.9, 1.5), EarfunFixedBand(15000.0, 0.6, 3.5))),
        versionText = false, gaiaInit = true,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("ATVEL_TW201"), "ATVEL Tune S5 ProX", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), null, null),
        game = true, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "noise_control", "none")), null, callMap = null),
        eq = EarfunEqSpec(listOf(63.0, 180.0, 500.0, 1000.0, 8000.0, 15000.0), listOf(0.7, 0.6, 0.6, 0.6, 0.6, 0.6), "index", positionGain = true, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "6", fixedAfter = listOf(EarfunFixedBand(33.0, 0.5, 4.5), EarfunFixedBand(200.0, 0.6, -4.5), EarfunFixedBand(2000.0, 0.9, 1.5), EarfunFixedBand(15000.0, 0.6, 3.5))),
        versionText = false, gaiaInit = true,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("TW101S"), "EarFun Free 2S", listOf(), "qualcomm", "Qualcomm (some are ZhongKe: TW101C)",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = true,
        noise = null,
        game = true, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = EarfunTouch("qualcomm", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "double" to listOf("previous", "next", "play_pause", "voice_assistant"), "triple" to listOf("previous", "next", "play_pause", "voice_assistant", "game_mode", "none"), "hold" to listOf("previous", "next", "play_pause", "voice_assistant", "game_mode", "none")), null, callMap = null),
        eq = EarfunEqSpec(listOf(63.0, 180.0, 500.0, 1000.0, 8000.0, 15000.0), listOf(0.7, 0.6, 0.6, 0.6, 0.6, 0.6), "index", positionGain = true, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "6", fixedAfter = listOf(EarfunFixedBand(33.0, 0.5, 4.5), EarfunFixedBand(200.0, 0.6, -4.5), EarfunFixedBand(2000.0, 0.9, 1.5), EarfunFixedBand(15000.0, 0.6, 3.5))),
        versionText = false, gaiaInit = true,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = true, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("HP1000"), "EarFun Wave Pro X", listOf(), "qualcomm", "Qualcomm",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 0, "anc" to 1, "ambient" to 2), EarfunSubMode("wave_pro_x", listOf("ear_adaptive", "adaptive", "level4", "level3", "level2", "level1", "wind")), EarfunSubMode("qualcomm", listOf("default", "total"))),
        game = true, multipoint = true, mic = false, promptVolume = true, find = false,
        hearingProtection = true, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("30", "60", "90", "120", "never"), autoOffTable = "wave_pro_x",
        touch = null,
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "index_cr", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = true,
        quality = listOf("ldac", "aptx", "aptx_adaptive", "aptx_lossless"), ldacAptxConflict = false, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = true, restart = true, powerOff = true,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = EarfunButtons("wave_pro_x", "wave_pro_x", mapOf("plus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "plus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "nc_single" to listOf("play_pause", "voice_assistant", "anc_off", "game_mode", "none"), "nc_double" to listOf("play_pause", "voice_assistant", "anc_off", "game_mode", "call_repeat", "multipoint", "none"), "nc_hold" to listOf("play_pause", "voice_assistant", "anc_off", "game_mode", "call_repeat", "multipoint", "none"), "nc_single_call" to listOf("anc_off", "mic_mute", "none"), "nc_hold_call" to listOf("anc_off", "mic_mute", "none"))), extras = listOf("balance", "usb_charge", "ambient_voice", "call_env", "voice_tip", "codec"),
    ),
    EarfunModel(
        listOf("TW220", "TW220_VDL"), "EarFun Air 2 NC", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 1, "ambient" to 2, "anc" to 4, "adaptive" to 5, "wind" to 3), null, null),
        game = true, multipoint = true, mic = false, promptVolume = true, find = true,
        hearingProtection = false, spatial = true, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "90", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("earfun", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "power_off", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "call_repeat", "power_off", "none")), "each", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf("ldac"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf("english", "japanese", "chinese"), promptVolumes = listOf("50", "75", "100"), buttons = null, extras = listOf("codec"),
    ),
    EarfunModel(
        listOf("TW205"), "EarFun Air Life", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = true,
        noise = null,
        game = true, multipoint = false, mic = false, promptVolume = false, find = true,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "90", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("earfun", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "power_off", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "power_off", "none")), null, callMap = null),
        eq = EarfunEqSpec(listOf(32.0, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = -6.0, base = null, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("OW100", "OW100_NEW"), "EarFun OpenJump", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = null,
        game = true, multipoint = true, mic = false, promptVolume = true, find = true,
        hearingProtection = true, spatial = true, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "90", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("earfun", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "none")), "each", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = null, whole = false, byPeak = listOf(-0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -0.5, -1.0, -1.5, -2.0, -2.5, -3.0, -3.5, -4.0, -4.5, -5.5, -6.5)), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf("ldac"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = true,
        voiceLanguages = listOf("english", "japanese", "chinese"), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("codec"),
    ),
    EarfunModel(
        listOf("CW100"), "EarFun Clip", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = null,
        game = true, multipoint = true, mic = false, promptVolume = true, find = true,
        hearingProtection = true, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("clip", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "none")), "each", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = -5.0, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf("ldac"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = true,
        voiceLanguages = listOf("english", "japanese", "chinese", "german"), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("bass", "manner", "balance", "codec"),
    ),
    EarfunModel(
        listOf("CW200"), "EarFun Clip 2", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = null,
        game = true, multipoint = true, mic = false, promptVolume = true, find = true,
        hearingProtection = true, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("clip_2", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "privacy_mode", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "call_repeat", "privacy_mode", "none"), "triple_call" to listOf("switch_calls", "mic_mute", "none"), "hold_call" to listOf("answer_hang_up", "decline_call", "mic_mute", "none")), "each", callMap = "clip_2"),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = 0.0, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = false, gaiaInit = false,
        quality = listOf("ldac"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = true, multipointRestart = false, restart = false, powerOff = true,
        voiceLanguages = listOf("english", "japanese", "german", "chinese"), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("bass", "manner", "game_eq", "dac", "balance", "codec"),
    ),
    EarfunModel(
        listOf("TW230"), "EarFun Air Pro 4i", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = true,
        noise = EarfunNoise(mapOf("off" to 1, "ambient" to 2, "anc" to 3), EarfunSubMode("air_pro_4i", listOf("default", "balance", "adaptive", "wind")), EarfunSubMode("earfun", listOf("default", "natural"))),
        game = true, multipoint = true, mic = false, promptVolume = true, find = true,
        hearingProtection = true, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = EarfunTouch("air_pro_4i", mapOf("single" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "double" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "none"), "triple" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "spatial_audio", "call_repeat", "none"), "hold" to listOf("volume_up", "volume_down", "previous", "next", "play_pause", "voice_assistant", "game_mode", "anc_off", "spatial_audio", "call_repeat", "none")), "each", callMap = null),
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = null, whole = false, byPeak = listOf(-11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.0, -11.5, -12.0, -13.0, -14.0)), presets = "10", fixedAfter = listOf()),
        versionText = true, gaiaInit = false,
        quality = listOf("ldac"), ldacAptxConflict = true, ldacMultipointConflict = true,
        ldacGameConflict = true, multipointRestart = false, restart = false, powerOff = true,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = null, extras = listOf("balance", "codec"),
    ),
    EarfunModel(
        listOf("HP201"), "EarFun Wave Life", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 1, "ambient" to 2, "anc2" to 4, "wind" to 3), null, null),
        game = true, multipoint = true, mic = false, promptVolume = true, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = null,
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = -2.0, whole = false, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = true, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = EarfunButtons("head", "earfun", mapOf("plus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "plus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "nc_single" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"), "nc_hold" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"))), extras = listOf(),
    ),
    EarfunModel(
        listOf("HP220"), "EarFun Tune Pro", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 1, "ambient" to 2, "anc1" to 5, "anc2" to 4, "wind" to 3), null, null),
        game = true, multipoint = true, mic = false, promptVolume = true, find = false,
        hearingProtection = false, spatial = true, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = null,
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = -8.0, whole = true, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = true, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf("english", "japanese", "chinese", "german"), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = EarfunButtons("head", "earfun", mapOf("plus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "plus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "nc_single" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"), "nc_hold" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"))), extras = listOf(),
    ),
    EarfunModel(
        listOf("HP300"), "EarFun Wave Pro 2", listOf(), "earfun", "EarFun's own",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = true,
        noise = EarfunNoise(mapOf("off" to 1, "ambient" to 2, "anc1" to 5, "anc2" to 4, "wind" to 3), null, null),
        game = true, multipoint = true, mic = false, promptVolume = true, find = false,
        hearingProtection = false, spatial = true, inEar = false, caseChargeBit = false,
        autoOff = listOf("5", "10", "30", "60", "120", "never"), autoOffTable = "earfun",
        touch = null,
        eq = EarfunEqSpec(listOf(31.5, 63.0, 125.0, 250.0, 500.0, 1000.0, 2000.0, 4000.0, 8000.0, 16000.0), listOf(0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7, 0.7), "count", positionGain = false, master = EarfunMaster(db = null, base = -8.0, whole = true, byPeak = null), presets = "10", fixedAfter = listOf()),
        versionText = true, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf("english", "japanese", "chinese", "german"), promptVolumes = listOf("0", "25", "50", "75", "100"), buttons = EarfunButtons("head", "earfun", mapOf("plus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "plus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_single" to listOf("volume_up", "volume_down", "previous", "next", "none"), "minus_hold" to listOf("volume_up", "volume_down", "previous", "next", "none"), "nc_single" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"), "nc_hold" to listOf("play_pause", "voice_assistant", "noise_control", "game_mode", "none"))), extras = listOf(),
    ),
    EarfunModel(
        listOf("TW200S"), "EarFun Air", listOf(), "airoha", "Airoha",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("TW210"), "EarFun Air 2", listOf(), "wuqi", "WUQI",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("TW300"), "EarFun Air Pro 2", listOf(), "wuqi", "WUQI",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("ATVEL_TW300"), "ATVEL Tune S5 Pro", listOf(), "wuqi", "WUQI",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("TW306"), "EarFun Air Pro SV", listOf(), "tw306", "Airoha (its own commands)",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("TW100"), "EarFun Free 1S", listOf(), "zhongke", "ZhongKe",
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("HP200", "HP200_BT8931H"), "EarFun Wave Pro", listOf(), "bes", "BES (or BT8931H)",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
    EarfunModel(
        listOf("ATVEL_HP200"), "ATVEL Tune Pro Q7", listOf(), "bes", "BES",
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, covered = false,
        noise = null,
        game = false, multipoint = false, mic = false, promptVolume = false, find = false,
        hearingProtection = false, spatial = false, inEar = false, caseChargeBit = false,
        autoOff = listOf(), autoOffTable = null,
        touch = null,
        eq = null,
        versionText = false, gaiaInit = false,
        quality = listOf(), ldacAptxConflict = true, ldacMultipointConflict = false,
        ldacGameConflict = false, multipointRestart = false, restart = false, powerOff = false,
        voiceLanguages = listOf(), promptVolumes = listOf(), buttons = null, extras = listOf(),
    ),
)
