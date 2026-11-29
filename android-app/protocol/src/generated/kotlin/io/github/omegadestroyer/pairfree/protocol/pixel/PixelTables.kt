// Generated from data/pixel by the generatePixelTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.pixel

/** The Pixel Buds' two transports (data/pixel/commands.json, maestro and tlv). */
public object PixelWire {
    /** Maestro's serial service, on the Pixel Buds Pro, Pro 2 and 2a, and as some phones list it, byte-reversed. */
    public const val MAESTRO_UUID: String = "25e97ff7-24ce-4c4c-8951-f764a708f7b5"
    public const val MAESTRO_UUID_REVERSED: String = "b5f708a7-64f7-5189-4c4c-ce24f77fe925"
    /** The plain frames' serial service, on the Pixel Buds (2020) and A-Series. */
    public const val TLV_UUID: String = "3a046f6d-24d2-7655-6534-0d7ecb759709"
    public const val TLV_UUID_REVERSED: String = "099775cb-7e0d-3465-5576-d2246d6f043a"
    public const val HDLC_CONTROL: Int = 3
    /** The RPC channels to try, each as its HDLC address: source << 6 | target << 10. */
    public val CHANNELS: Map<Int, Int> = linkedMapOf(18 to 2688, 19 to 3712, 21 to 4736, 23 to 2880, 24 to 3904, 26 to 4928)
    public const val PROBE_CALL_ID: Int = -1
    public const val CALL_ID: Int = 0
    public const val PACKET_REQUEST: Int = 0
    public const val PACKET_RESPONSE: Int = 1
    public const val PACKET_SERVER_ERROR: Int = 5
    public const val PACKET_SERVER_STREAM: Int = 7
    public const val SERVICE: String = "maestro_pw.Maestro"
    /** The ear tip seal test's service, its methods and the thresholds of its verdict (data/pixel/commands.json, maestro.fit_test). */
    public const val FIT_SERVICE: String = "maestro_pw.EartipFitTest"
    public const val FIT_METHOD_START: String = "StartTest"
    public const val FIT_METHOD_RESULTS: String = "SubscribeToResults"
    public const val FIT_METHOD_END: String = "EndTest"
    public const val FIT_GOOD_MIN: Int = 80
    public const val FIT_MAX: Int = 200
    public const val FIT_INVALID: Int = 255
    public const val FIT_NOISE_LIMIT: Int = 20
    public const val FIT_NOISE_LIMIT_HIGH: Int = 40
    public const val FIT_LEFT_PEER: Int = 3
    public const val FIT_RIGHT_PEER: Int = 4
    public val FIT_NOISE_LIMIT_HIGH_TYPES: Set<Int> = setOf(6, 9, 12)
    public const val METHOD_SOFTWARE_INFO: String = "GetSoftwareInfo"
    public const val METHOD_HARDWARE_INFO: String = "GetHardwareInfo"
    public const val METHOD_RUNTIME_INFO: String = "SubscribeRuntimeInfo"
    public const val METHOD_READ_SETTING: String = "ReadSetting"
    public const val METHOD_WRITE_SETTING: String = "WriteSetting"
    public const val METHOD_SETTINGS_CHANGES: String = "SubscribeToSettingsChanges"
    public const val TLV_GROUP: Int = 135
    public const val TLV_MAX_LENGTH: Int = 1024
    /** Firmware update, crash reports, firmware-update debug and usage statistics: never sent. */
    public val NEVER_SEND_GROUPS: Set<Int> = setOf(2, 5, 130, 136)
    public const val CODE_START: Int = 4
    public const val CODE_READ_SETTING: Int = 8
    public const val CODE_WRITE_SETTING: Int = 9
    public const val CODE_SOFTWARE_INFO: Int = 2
    public const val CODE_HARDWARE_INFO: Int = 5
    public const val CODE_RUNTIME_INFO: Int = 6
    public const val CODE_SETTING_VALUE: Int = 10
    public const val CODE_SETUP_ACTION: Int = 11
    public const val SLOT_COMMON: Int = 1
    public const val SLOT_PRESTO: Int = 2
    public const val SLOT_STRETTO: Int = 3
    public const val SLOT_ALLEGRO: Int = 4
}

/** What the settings take (data/pixel/commands.json). */
public object PixelValues {
    public val ANC_STATES: Map<String, Int> = mapOf("off" to 1, "anc" to 2, "transparency" to 3, "adaptive" to 4)
    public val NOISE_CYCLE: Map<String, Int> = mapOf("anc" to 1, "off" to 2, "transparency" to 3, "adaptive" to 4)
    public val HEAD_GESTURES: Map<String, Int> = mapOf("off" to 1, "on" to 2)
    public val EQ_MODE: Map<String, Int> = mapOf("default" to 0, "bass_boost" to 1)
    public const val BASS_MIN: Int = -1
    public const val BASS_MAX: Int = 4
    public const val BASS_OFFSET: Int = 1
    public const val BALANCE_MIN: Int = -100
    public const val BALANCE_MAX: Int = 100
    public val HOLD_SIDES: Map<String, Int> = mapOf("left" to 1, "right" to 2)
    public val TOUCH_ACTIONS: Map<String, Int> = mapOf("check_notifications" to 1, "previous" to 2, "next" to 3, "play_pause" to 4, "noise_control" to 5, "digital_assistant" to 6, "live_translate" to 7)
    public val HOLD_OPTIONS: List<String> = listOf("noise_control", "digital_assistant", "live_translate")
    public val ATTENTION_ALERTS: Map<String, Int> = mapOf("on" to 1, "baby_cry" to 2, "dog_bark" to 3, "siren" to 4)
    public val EQ_BANDS: List<String> = listOf("low_bass", "bass", "mid", "treble", "upper_treble")
    public const val EQ_RANGE_DB: Int = 6
    public const val EQ_STEP_DB: Float = 0.5f
    public val EQ_PRESETS: List<PixelEqPreset> = listOf(PixelEqPreset("Default", listOf(0.0f, 0.0f, 0.0f, 0.0f, 0.0f)), PixelEqPreset("Heavy bass", listOf(5.0f, 3.0f, 0.0f, 0.0f, 0.0f)), PixelEqPreset("Light bass", listOf(-5.0f, -1.5f, 0.0f, 0.0f, 0.0f)), PixelEqPreset("Balanced", listOf(-3.5f, 0.5f, 1.0f, -1.0f, 2.5f)), PixelEqPreset("Vocal boost", listOf(-1.0f, 0.0f, 4.0f, 2.0f, 0.0f)), PixelEqPreset("Clarity", listOf(-2.0f, 0.0f, 2.0f, 3.0f, 5.0f)))
}

/** Each family's settings fields (data/pixel/commands.json, settings). */
internal val PIXEL_SETTINGS: Map<PixelFamily, List<PixelField>> = mapOf(
    PixelFamily.COMMON to listOf(
        PixelField(1, PixelFieldType.BOOL, "setup_mode", read = false, neverSend = true, key = null, shared = null),
    ),
    PixelFamily.ALLEGRO to listOf(
        PixelField(1, PixelFieldType.BOOL, "auto_update", read = false, neverSend = true, key = null, shared = null),
        PixelField(2, PixelFieldType.BOOL, "in_ear_detection", read = true, neverSend = false, key = null, shared = "IN_EAR_DETECTION"),
        PixelField(3, PixelFieldType.BOOL, "setup_finished", read = false, neverSend = true, key = null, shared = null),
        PixelField(4, PixelFieldType.BOOL, "gestures", read = true, neverSend = false, key = "touch_controls", shared = null),
        PixelField(5, PixelFieldType.BOOL, "diagnostics", read = false, neverSend = true, key = null, shared = null),
        PixelField(6, PixelFieldType.BOOL, "setup_mode", read = false, neverSend = true, key = null, shared = null),
        PixelField(7, PixelFieldType.MESSAGE, "hold_actions", read = true, neverSend = false, key = null, shared = null),
        PixelField(11, PixelFieldType.BOOL, "multipoint", read = true, neverSend = false, key = null, shared = "MULTIPOINT"),
        PixelField(12, PixelFieldType.MESSAGE, "noise_cycle", read = true, neverSend = false, key = null, shared = null),
        PixelField(13, PixelFieldType.ENUM, "anc_state", read = true, neverSend = false, key = null, shared = "ANC_MODE"),
        PixelField(14, PixelFieldType.BOOL, "seal_test", read = false, neverSend = true, key = null, shared = null),
        PixelField(15, PixelFieldType.BOOL, "volume_eq", read = true, neverSend = false, key = "volume_eq", shared = null),
        PixelField(16, PixelFieldType.MESSAGE, "user_eq", read = true, neverSend = false, key = null, shared = null),
        PixelField(17, PixelFieldType.SINT32, "balance", read = true, neverSend = false, key = "balance", shared = null),
        PixelField(18, PixelFieldType.MESSAGE, "saved_eq", read = true, neverSend = false, key = null, shared = null),
        PixelField(19, PixelFieldType.BOOL, "mono", read = true, neverSend = false, key = "mono", shared = null),
        PixelField(21, PixelFieldType.BOOL, "volume_notifications", read = true, neverSend = false, key = "volume_notifications", shared = null),
        PixelField(22, PixelFieldType.BOOL, "conversation_detection", read = true, neverSend = false, key = "conversation_detection", shared = null),
        PixelField(27, PixelFieldType.BOOL, "case_sounds", read = true, neverSend = false, key = "case_sounds", shared = null),
        PixelField(28, PixelFieldType.BOOL, "bud_return_sound", read = true, neverSend = false, key = "bud_return_sound", shared = null),
        PixelField(29, PixelFieldType.ENUM, "head_gestures", read = true, neverSend = false, key = "head_gestures", shared = null),
        PixelField(32, PixelFieldType.BOOL, "auto_test", read = false, neverSend = true, key = null, shared = null),
        PixelField(37, PixelFieldType.MESSAGE, "live_translate_anc", read = true, neverSend = false, key = "translate_anc", shared = null),
        PixelField(38, PixelFieldType.BOOL, "call_mute", read = true, neverSend = false, key = "call_mute", shared = null),
    ),
    PixelFamily.PRESTO to listOf(
        PixelField(1, PixelFieldType.BOOL, "in_ear_detection", read = true, neverSend = false, key = null, shared = "IN_EAR_DETECTION"),
        PixelField(5, PixelFieldType.BOOL, "adaptive_sound", read = true, neverSend = false, key = "adaptive_sound", shared = null),
        PixelField(6, PixelFieldType.BOOL, "shared_mode", read = true, neverSend = false, key = "shared_mode", shared = null),
        PixelField(8, PixelFieldType.BOOL, "setup_finished", read = false, neverSend = true, key = null, shared = null),
        PixelField(9, PixelFieldType.MESSAGE, "attention_alerts", read = true, neverSend = false, key = null, shared = null),
        PixelField(10, PixelFieldType.BOOL, "diagnostics", read = false, neverSend = true, key = null, shared = null),
        PixelField(11, PixelFieldType.BOOL, "gestures", read = true, neverSend = false, key = "touch_controls", shared = null),
        PixelField(12, PixelFieldType.ENUM, "eq", read = true, neverSend = false, key = "bass_boost", shared = null),
    ),
    PixelFamily.STRETTO to listOf(
        PixelField(1, PixelFieldType.BOOL, "in_ear_detection", read = true, neverSend = false, key = null, shared = "IN_EAR_DETECTION"),
        PixelField(5, PixelFieldType.BOOL, "adaptive_sound", read = true, neverSend = false, key = "adaptive_sound", shared = null),
        PixelField(8, PixelFieldType.BOOL, "setup_finished", read = false, neverSend = true, key = null, shared = null),
        PixelField(10, PixelFieldType.BOOL, "diagnostics", read = false, neverSend = true, key = null, shared = null),
        PixelField(11, PixelFieldType.BOOL, "gestures", read = true, neverSend = false, key = "touch_controls", shared = null),
        PixelField(12, PixelFieldType.ENUM, "eq", read = true, neverSend = false, key = "bass_boost", shared = null),
        PixelField(13, PixelFieldType.BOOL, "loudness_compensation", read = true, neverSend = false, key = "loudness_compensation", shared = null),
        PixelField(14, PixelFieldType.INT, "bass_level", read = true, neverSend = false, key = "bass_level", shared = null),
    ),
)

/** Every device type in data/pixel/devices.json. */
internal val PIXEL_MODELS: List<PixelModel> = listOf(
    PixelModel(1, "Pixel Buds", "presto", PixelFamily.PRESTO, PixelTransport.TLV, adaptive = false, names = listOf("Pixel Buds", "Google Pixel Buds"), features = listOf(1 to null, 2 to 487L, 3 to 487L, 4 to 472L, 7 to 472L, 6 to 487L, 8 to null)),
    PixelModel(2, "Pixel Buds A-Series", "stretto", PixelFamily.STRETTO, PixelTransport.TLV, adaptive = false, names = listOf("Pixel Buds A-Series", "Google Pixel Buds A-Series"), features = listOf(3 to null, 5 to null, 2 to null, 1 to null, 9 to 300257L, 10 to 300257L)),
    PixelModel(4, "Pixel Buds Pro", "allegro", PixelFamily.ALLEGRO, PixelTransport.MAESTRO, adaptive = false, names = listOf("Pixel Buds Pro"), features = listOf(5 to null, 11 to null, 2 to null, 8 to null, 12 to null, 13 to 120L, 14 to 208L, 15 to 208L, 16 to 300L, 17 to 300L, 18 to 300L, 19 to 539L, 21 to 536L, 20 to 536L, 24 to null)),
    PixelModel(5, "Pixel Buds Pro", "allegro", PixelFamily.ALLEGRO, PixelTransport.MAESTRO, adaptive = false, names = listOf(), features = listOf()),
    PixelModel(6, "Pixel Buds Pro 2", "largo", PixelFamily.ALLEGRO, PixelTransport.MAESTRO, adaptive = true, names = listOf("Pixel Buds Pro 2"), features = listOf(5 to null, 11 to null, 2 to null, 8 to null, 12 to null, 13 to null, 14 to null, 15 to null, 16 to null, 17 to null, 18 to null, 22 to null, 19 to null, 20 to null, 25 to null, 24 to null, 28 to null, 21 to 1723068496L, 29 to 1728515707L, 30 to 1728514599L, 31 to 1754510785L, 32 to 1754510785L, 40 to 1773940180L, 41 to 1782902755L, 42 to 1782386300L, 43 to 1782386300L, 47 to 1786583974L, 48 to 1782386300L)),
    PixelModel(9, "Pixel Buds 2a", "ag12ag22", PixelFamily.ALLEGRO, PixelTransport.MAESTRO, adaptive = false, names = listOf("Pixel Buds 2a"), features = listOf(5 to null, 11 to null, 2 to null, 12 to null, 13 to null, 14 to null, 15 to null, 17 to null, 22 to null, 19 to null, 20 to null, 25 to null, 24 to null, 18 to null, 41 to 1782902755L, 42 to 1782386300L, 43 to 1782386300L, 48 to 1782386300L)),
)
