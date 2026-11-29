// Generated from data/nothing by the generateNothingTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.nothing

/** The frame's constants (data/nothing/commands.json, frame). */
public object NothingWire {
    /** The serial service Nothing's earbuds offer for control. */
    public const val SERVICE_UUID: String = "AEAC4A03-DFF5-498F-843A-34487CF133EB"
    public const val START: Int = 0x55
    /** The control field Nothing's app sends: a TWS headset, multi-frame bit, and a CRC. */
    public const val CONTROL_SENT: Int = 0x0160
    public const val DEVICE_TYPE_TWS: Int = 1
    /** A reply is the command it answers with this mask applied. */
    public const val REPLY_MASK: Int = 0x7FFF
    /** The frame sequence number counts up to this, then starts over at 0. */
    public const val FSN_WRAP: Int = 254
}

/** Nothing's commands (data/nothing/commands.json), by the names Nothing X gives them. */
public object NothingCommand {
    public const val HOST_SET_COMMANDS: Int = 0xF000
    public const val SET_PROTOCOL_ACTIVATED: Int = 0xF001
    public const val SET_WHERE_AM_I: Int = 0xF002
    public const val SET_KEY_CONFIGURATION: Int = 0xF003
    public const val SET_EXTRA_FEATURE_STATUS: Int = 0xF004
    public const val SET_EQ_STATUS: Int = 0xF007
    public const val SET_HIGH_VOLUME_GAIN_LEVEL: Int = 0xF008
    public const val SET_UTC_TIME: Int = 0xF00A
    public const val SET_AUTO_POWER_OFF_TIME: Int = 0xF00B
    public const val SET_BOX_LED_COLOR: Int = 0xF00D
    public const val SET_NOISE_REDUCTION_CONFIGURATION: Int = 0xF00E
    public const val SET_CURRENT_NOISE_REDUCTION: Int = 0xF00F
    public const val SET_EQ_MODE: Int = 0xF010
    public const val SET_PERSONALIZED: Int = 0xF011
    public const val SET_CALIBRATION: Int = 0xF012
    public const val SET_CALIBRATION_FORCE: Int = 0xF013
    public const val SET_LEAK_DETECT: Int = 0xF014
    public const val SET_MIMI_ENABLE: Int = 0xF015
    public const val SET_MIMI_INTENSITY: Int = 0xF016
    public const val SET_MIMI_PRESET_PAYLOAD: Int = 0xF017
    public const val SET_MIMI_PRESET_ID: Int = 0xF018
    public const val SET_3D_SOUND: Int = 0xF019
    public const val SET_DUAL_ENABLE: Int = 0xF01A
    public const val SET_CONNECT_DEVICE: Int = 0xF01B
    public const val SET_LHDC_COMMANDS: Int = 0xF01C
    public const val SET_DIRAC_OPTEO_EQ: Int = 0xF01D
    public const val RESTORE_FACTORY_SETTING: Int = 0xF03D
    public const val REGISTER_NOTIFICATION: Int = 0xF03E
    public const val UNREGISTER_NOTIFICATION: Int = 0xF03F
    public const val SET_LAG_MODE: Int = 0xF040
    public const val SET_CUSTOM_EQ: Int = 0xF041
    public const val SET_ADAPTIVE_EQ: Int = 0xF042
    public const val OTA_FIND_NEW_VERSION: Int = 0xF044
    public const val OTA_DOWNLOADED_NEW_VERSION: Int = 0xF045
    public const val OTA_STOP_ERROR: Int = 0xF046
    public const val SET_ADVANCE_CUSTOM_EQ_MODE: Int = 0xF04F
    public const val SET_ADVANCE_CUSTOM_EQ_VALUE: Int = 0xF050
    public const val SET_BASS_BOOST: Int = 0xF051
    public const val SET_SPATIAL_AUDIO: Int = 0xF052
    public const val SET_FIR_ANC_MODE: Int = 0xF053
    public const val SET_BASS_ENHANCER_MODE: Int = 0xF057
    public const val SET_SMART_FREE_MODE: Int = 0xF058
    public const val SET_SMART_ANC_MODE: Int = 0xF059
    public const val SET_LE_SWITCH_MODEL: Int = 0xF05A
    public const val SET_SYSTEM_AUDIO: Int = 0xF05B
    public const val SET_ESSENTIAL_SAPCE_STATUS: Int = 0xF062
    public const val EVENT_BATTERY_CHANGED: Int = 0xE001
    public const val EVENT_DEVICE_STATUS_CHANGED: Int = 0xE002
    public const val EVENT_NOISE_REDUCTION_LEVEL_CHANGED: Int = 0xE003
    public const val EVENT_GAME_MODE_CHANGED: Int = 0xE005
    public const val EVENT_DUAL_DEVICE_SWITCH_STATE: Int = 0xE006
    public const val EVENT_WORKING_STATUS_CHANGE: Int = 0xE009
    public const val EVENT_LED_COLOR_SYNC_NOTIFICATION: Int = 0xE00B
    public const val EVENT_PERSONALIZE_SYNC_NOTIFICATION: Int = 0xE00C
    public const val EVENT_TIP_FIT_RESULT: Int = 0xE00D
    public const val EVENT_DUAL_DEVICE_CONNECT_STATE: Int = 0xE00E
    public const val NOTIFY_DISCONNECT_PROFILE: Int = 0xE00F
    public const val NOTIFY_REQUEST_START_OTA: Int = 0xE010
    public const val NOTIFY_REQUEST_STOP_OTA: Int = 0xE011
    public const val EVENT_MAGIC_BUTTON: Int = 0xE014
    public const val EVENT_HEAD_TRACK: Int = 0xE015
    public const val EVENT_LE_AUDIO_CONNECT: Int = 0xE016
    public const val EVENT_RECORDING: Int = 0xE018
    public const val GET_PROTOCOL_VERSION: Int = 0xC001
    public const val GET_FIND_EAR_STATE: Int = 0xC002
    public const val GET_REMOTE_MTU: Int = 0xC003
    public const val GET_REMOTE_VID: Int = 0xC004
    public const val GET_REMOTE_DEVICE_IDENTIFICATION: Int = 0xC005
    public const val GET_REMOTE_CONFIGURATION: Int = 0xC006
    public const val GET_REMOTE_BATTERY_LEVEL: Int = 0xC007
    public const val GET_UPGRADE_CAPABILITY: Int = 0xC008
    public const val GET_SUPPORTED_GESTURE: Int = 0xC009
    public const val GET_EARPHONE_STATUS: Int = 0xC00A
    public const val GET_REMOTE_EXTRA_VERSION_CODE: Int = 0xC00B
    public const val GET_REMOTE_COLOR_ID: Int = 0xC00C
    public const val GET_SUPPORTED_FEATURE: Int = 0xC00D
    public const val GET_EXTRA_FEATURE_STATUS: Int = 0xC00E
    public const val GET_EQ_ID: Int = 0xC00F
    public const val GET_HIGH_VOLUME_GAIN_LEVEL: Int = 0xC010
    public const val GET_AUTO_POWER_OFF_TIME: Int = 0xC011
    public const val GET_EARPHONE_CONNECTED_STATUS: Int = 0xC013
    public const val GET_VOLUME: Int = 0xC014
    public const val GET_CODEC_CAPABILITY: Int = 0xC015
    public const val GET_MANUFACTURE: Int = 0xC016
    public const val GET_BOX_LED_COLOR: Int = 0xC017
    public const val GET_KEY_CONFIGURATION: Int = 0xC018
    public const val GET_DEVICE_WORKING_STATUS: Int = 0xC019
    public const val GET_DEVICE_MODEL: Int = 0xC01C
    public const val GET_NOISE_REDUCTION_CONFIGURATION: Int = 0xC01D
    public const val GET_CURRENT_NOISE_REDUCTION: Int = 0xC01E
    public const val GET_EQ_MODE: Int = 0xC01F
    public const val GET_PERSONALIZED_ANC: Int = 0xC020
    public const val GET_PERSONALIZED_NOISE_VALUE: Int = 0xC021
    public const val GET_MIMI_ENABLE: Int = 0xC022
    public const val GET_MIMI_INTENSITY: Int = 0xC023
    public const val GET_MIMI_PRESET_ID: Int = 0xC024
    public const val GET_MIMI_FITTING_TECH_LEVEL: Int = 0xC025
    public const val GET_3D_MODE: Int = 0xC026
    public const val GET_DUAL_ENABLE: Int = 0xC027
    public const val GET_DUAL_DEVICE_LIST: Int = 0xC028
    public const val GET_LHDC_COMMANDS: Int = 0xC029
    public const val GET_SUPPORTED_NOTIFICATION: Int = 0xC03D
    public const val GET_REGISTERED_NOTIFICATION: Int = 0xC03E
    public const val GET_HOST_UTC_TIME: Int = 0xC03F
    public const val GET_HOST_LAG_MODE: Int = 0xC041
    public const val GET_HOST_VERSION_DEVICE: Int = 0xC042
    public const val GET_ADAPTIVE_EQ_MODE: Int = 0xC043
    public const val GET_CUSTOM_EQ_VALUE: Int = 0xC044
    public const val GET_ADVANCE_CUSTOM_EQ_MODE: Int = 0xC04C
    public const val GET_ADVANCE_CUSTOM_EQ_VALUE: Int = 0xC04D
    public const val GET_BASS_BOOST: Int = 0xC04E
    public const val GET_SPATIAL_AUDIO: Int = 0xC04F
    public const val GET_DIRAC_OPTEO_EQ: Int = 0xC050
    public const val GET_ANC_FIR_MODE: Int = 0xC051
    public const val GET_BASS_ENHANCER_MODE: Int = 0xC053
    public const val GET_SMART_FREE_MODE: Int = 0xC054
    public const val GET_SMART_ANC_MODE: Int = 0xC055
    public const val GET_LE_SWITCH: Int = 0xC056
    public const val GET_SYSTEM_AUDIO: Int = 0xC057
    public const val GET_HEADTRACK_START: Int = 0xC058
    public const val GET_LE_AUDIO_CONNECT_MODE: Int = 0xC059
    public const val GET_BOX_VERSION: Int = 0xC05C
    public const val GET_MUTUALLY_EXCLUSIVE: Int = 0xC062
    public const val GET_SKY_WALK_SUPPORT: Int = 0xC063
    public const val ENTER_TEST_MODE: Int = 0xFC01
    public const val PARAMETER_NEGOTIATION: Int = 0xFC02
    public const val GET_FILE_LIST: Int = 0xFC03
    public const val QUERY_SINGLE_FILE_INFO: Int = 0xFC04
    public const val REQUEST_SINGLE_FILE_INFO: Int = 0xFC05
    public const val DEVICE_SEND_DATA: Int = 0xFC06
    public const val EXIT_TEST_MODE: Int = 0xFC07
    public const val CHANGE_LEVEL: Int = 0xFC08
    public const val GET_DEBUG_INFO: Int = 0xFC09
    public const val BURIED_DEVICE_SEND: Int = 0xFC20
    public const val BURIED_LOG_INFO: Int = 0xFC21
    public const val BURIED_LOG_REQUEST: Int = 0xFC22
    public const val DEBUG_CURVE_COMMAND: Int = 0xFC30
    public const val SET_CALL_TRANSPARENCY: Int = 0xF060
    public const val GET_CALL_TRANSPARENCY: Int = 0xC05F
    /** Firmware update, factory reset, calibration, test and debug traffic: never sent. */
    public val NEVER_SEND: Set<Int> = setOf(0xF000, 0xF012, 0xF013, 0xF017, 0xF01B, 0xF03D, 0xF044, 0xF045, 0xF046, 0xF05A, 0xE010, 0xE011, 0xFC01, 0xFC02, 0xFC03, 0xFC04, 0xFC05, 0xFC06, 0xFC07, 0xFC08, 0xFC09, 0xFC20, 0xFC21, 0xFC22, 0xFC30)
    /** Reads whose replies hold a serial number or other devices' addresses: never sent. */
    public val PRIVATE: Set<Int> = setOf(0xC005, 0xC006, 0xC016, 0xC028)
    public val NAMES: Map<Int, String> = mapOf(0xF000 to "HOST_SET_COMMANDS", 0xF001 to "SET_PROTOCOL_ACTIVATED", 0xF002 to "SET_WHERE_AM_I", 0xF003 to "SET_KEY_CONFIGURATION", 0xF004 to "SET_EXTRA_FEATURE_STATUS", 0xF007 to "SET_EQ_STATUS", 0xF008 to "SET_HIGH_VOLUME_GAIN_LEVEL", 0xF00A to "SET_UTC_TIME", 0xF00B to "SET_AUTO_POWER_OFF_TIME", 0xF00D to "SET_BOX_LED_COLOR", 0xF00E to "SET_NOISE_REDUCTION_CONFIGURATION", 0xF00F to "SET_CURRENT_NOISE_REDUCTION", 0xF010 to "SET_EQ_MODE", 0xF011 to "SET_PERSONALIZED", 0xF012 to "SET_CALIBRATION", 0xF013 to "SET_CALIBRATION_FORCE", 0xF014 to "SET_LEAK_DETECT", 0xF015 to "SET_MIMI_ENABLE", 0xF016 to "SET_MIMI_INTENSITY", 0xF017 to "SET_MIMI_PRESET_PAYLOAD", 0xF018 to "SET_MIMI_PRESET_ID", 0xF019 to "SET_3D_SOUND", 0xF01A to "SET_DUAL_ENABLE", 0xF01B to "SET_CONNECT_DEVICE", 0xF01C to "SET_LHDC_COMMANDS", 0xF01D to "SET_DIRAC_OPTEO_EQ", 0xF03D to "RESTORE_FACTORY_SETTING", 0xF03E to "REGISTER_NOTIFICATION", 0xF03F to "UNREGISTER_NOTIFICATION", 0xF040 to "SET_LAG_MODE", 0xF041 to "SET_CUSTOM_EQ", 0xF042 to "SET_ADAPTIVE_EQ", 0xF044 to "OTA_FIND_NEW_VERSION", 0xF045 to "OTA_DOWNLOADED_NEW_VERSION", 0xF046 to "OTA_STOP_ERROR", 0xF04F to "SET_ADVANCE_CUSTOM_EQ_MODE", 0xF050 to "SET_ADVANCE_CUSTOM_EQ_VALUE", 0xF051 to "SET_BASS_BOOST", 0xF052 to "SET_SPATIAL_AUDIO", 0xF053 to "SET_FIR_ANC_MODE", 0xF057 to "SET_BASS_ENHANCER_MODE", 0xF058 to "SET_SMART_FREE_MODE", 0xF059 to "SET_SMART_ANC_MODE", 0xF05A to "SET_LE_SWITCH_MODEL", 0xF05B to "SET_SYSTEM_AUDIO", 0xF062 to "SET_ESSENTIAL_SAPCE_STATUS", 0xE001 to "EVENT_BATTERY_CHANGED", 0xE002 to "EVENT_DEVICE_STATUS_CHANGED", 0xE003 to "EVENT_NOISE_REDUCTION_LEVEL_CHANGED", 0xE005 to "EVENT_GAME_MODE_CHANGED", 0xE006 to "EVENT_DUAL_DEVICE_SWITCH_STATE", 0xE009 to "EVENT_WORKING_STATUS_CHANGE", 0xE00B to "EVENT_LED_COLOR_SYNC_NOTIFICATION", 0xE00C to "EVENT_PERSONALIZE_SYNC_NOTIFICATION", 0xE00D to "EVENT_TIP_FIT_RESULT", 0xE00E to "EVENT_DUAL_DEVICE_CONNECT_STATE", 0xE00F to "NOTIFY_DISCONNECT_PROFILE", 0xE010 to "NOTIFY_REQUEST_START_OTA", 0xE011 to "NOTIFY_REQUEST_STOP_OTA", 0xE014 to "EVENT_MAGIC_BUTTON", 0xE015 to "EVENT_HEAD_TRACK", 0xE016 to "EVENT_LE_AUDIO_CONNECT", 0xE018 to "EVENT_RECORDING", 0xC001 to "GET_PROTOCOL_VERSION", 0xC002 to "GET_FIND_EAR_STATE", 0xC003 to "GET_REMOTE_MTU", 0xC004 to "GET_REMOTE_VID", 0xC005 to "GET_REMOTE_DEVICE_IDENTIFICATION", 0xC006 to "GET_REMOTE_CONFIGURATION", 0xC007 to "GET_REMOTE_BATTERY_LEVEL", 0xC008 to "GET_UPGRADE_CAPABILITY", 0xC009 to "GET_SUPPORTED_GESTURE", 0xC00A to "GET_EARPHONE_STATUS", 0xC00B to "GET_REMOTE_EXTRA_VERSION_CODE", 0xC00C to "GET_REMOTE_COLOR_ID", 0xC00D to "GET_SUPPORTED_FEATURE", 0xC00E to "GET_EXTRA_FEATURE_STATUS", 0xC00F to "GET_EQ_ID", 0xC010 to "GET_HIGH_VOLUME_GAIN_LEVEL", 0xC011 to "GET_AUTO_POWER_OFF_TIME", 0xC013 to "GET_EARPHONE_CONNECTED_STATUS", 0xC014 to "GET_VOLUME", 0xC015 to "GET_CODEC_CAPABILITY", 0xC016 to "GET_MANUFACTURE", 0xC017 to "GET_BOX_LED_COLOR", 0xC018 to "GET_KEY_CONFIGURATION", 0xC019 to "GET_DEVICE_WORKING_STATUS", 0xC01C to "GET_DEVICE_MODEL", 0xC01D to "GET_NOISE_REDUCTION_CONFIGURATION", 0xC01E to "GET_CURRENT_NOISE_REDUCTION", 0xC01F to "GET_EQ_MODE", 0xC020 to "GET_PERSONALIZED_ANC", 0xC021 to "GET_PERSONALIZED_NOISE_VALUE", 0xC022 to "GET_MIMI_ENABLE", 0xC023 to "GET_MIMI_INTENSITY", 0xC024 to "GET_MIMI_PRESET_ID", 0xC025 to "GET_MIMI_FITTING_TECH_LEVEL", 0xC026 to "GET_3D_MODE", 0xC027 to "GET_DUAL_ENABLE", 0xC028 to "GET_DUAL_DEVICE_LIST", 0xC029 to "GET_LHDC_COMMANDS", 0xC03D to "GET_SUPPORTED_NOTIFICATION", 0xC03E to "GET_REGISTERED_NOTIFICATION", 0xC03F to "GET_HOST_UTC_TIME", 0xC041 to "GET_HOST_LAG_MODE", 0xC042 to "GET_HOST_VERSION_DEVICE", 0xC043 to "GET_ADAPTIVE_EQ_MODE", 0xC044 to "GET_CUSTOM_EQ_VALUE", 0xC04C to "GET_ADVANCE_CUSTOM_EQ_MODE", 0xC04D to "GET_ADVANCE_CUSTOM_EQ_VALUE", 0xC04E to "GET_BASS_BOOST", 0xC04F to "GET_SPATIAL_AUDIO", 0xC050 to "GET_DIRAC_OPTEO_EQ", 0xC051 to "GET_ANC_FIR_MODE", 0xC053 to "GET_BASS_ENHANCER_MODE", 0xC054 to "GET_SMART_FREE_MODE", 0xC055 to "GET_SMART_ANC_MODE", 0xC056 to "GET_LE_SWITCH", 0xC057 to "GET_SYSTEM_AUDIO", 0xC058 to "GET_HEADTRACK_START", 0xC059 to "GET_LE_AUDIO_CONNECT_MODE", 0xC05C to "GET_BOX_VERSION", 0xC062 to "GET_MUTUALLY_EXCLUSIVE", 0xC063 to "GET_SKY_WALK_SUPPORT", 0xFC01 to "ENTER_TEST_MODE", 0xFC02 to "PARAMETER_NEGOTIATION", 0xFC03 to "GET_FILE_LIST", 0xFC04 to "QUERY_SINGLE_FILE_INFO", 0xFC05 to "REQUEST_SINGLE_FILE_INFO", 0xFC06 to "DEVICE_SEND_DATA", 0xFC07 to "EXIT_TEST_MODE", 0xFC08 to "CHANGE_LEVEL", 0xFC09 to "GET_DEBUG_INFO", 0xFC20 to "BURIED_DEVICE_SEND", 0xFC21 to "BURIED_LOG_INFO", 0xFC22 to "BURIED_LOG_REQUEST", 0xFC30 to "DEBUG_CURVE_COMMAND", 0xF060 to "SET_CALL_TRANSPARENCY", 0xC05F to "GET_CALL_TRANSPARENCY")
}

/** Every model in data/nothing/devices.json. */
internal val NOTHING_MODELS: List<NothingModel> = listOf(
    NothingModel(
        "B181", "Nothing Ear (1)", "earone", listOf("ear (1)", "Nothing ear (1)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = false, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = "*.*.1.74",
                anc = listOf("high", "low", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = false, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 1), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 1), listOf(29)), NothingGesture(2, 1, 2, false, listOf(), listOf(-1, 29)), NothingGesture(2, 5, 5, false, listOf(), listOf(-1))),
            ),
            NothingConfig(
                minFirmware = "*.*.1.75", maxFirmware = "*.*.1.85",
                anc = listOf("high", "low", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 1), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 1), listOf(29)), NothingGesture(2, 1, 2, false, listOf(), listOf(-1, 29)), NothingGesture(2, 5, 5, false, listOf(), listOf(-1))),
            ),
            NothingConfig(
                minFirmware = "*.*.1.86", maxFirmware = null,
                anc = listOf("high", "low", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 1), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 1), listOf(29)), NothingGesture(2, 1, 2, false, listOf(), listOf(-1, 29)), NothingGesture(2, 5, 5, false, listOf(), listOf(-1))),
            ),
        ),
    ),
    NothingModel(
        "B155", "Nothing Ear (2)", "eartwo", listOf("Ear (2)", "Nothing Ear (2)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = false, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = "*.*.1.94",
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf("lhdc"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = true, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 0.7),
            ),
            NothingConfig(
                minFirmware = "*.*.1.95", maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf("lhdc"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = true, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 0.7),
            ),
        ),
    ),
    NothingModel(
        "B157", "Nothing Ear (stick)", "earstick", listOf("Ear (stick)", "Nothing Ear (stick)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = "*.*.2.0", maxFirmware = null,
                anc = listOf("high", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11), listOf(4)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.66, 3500.0, 1.0),
            ),
            NothingConfig(
                minFirmware = null, maxFirmware = "*.*.1.79",
                anc = listOf(), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11), listOf(4)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(2, 1, 7, true, listOf(18, 19, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.66, 3500.0, 1.0),
            ),
            NothingConfig(
                minFirmware = "*.*.1.80", maxFirmware = "*.*.1.999",
                anc = listOf(), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11), listOf(4)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(2, 1, 7, true, listOf(18, 19, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.66, 3500.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B162", "Nothing Ear (a)", "earcolor", listOf("Nothing Ear (a)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = false, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = false,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11, 31), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11, 31), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 31, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B171", "Nothing Ear", "eartwos", listOf("Nothing Ear"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = false,
                codecs = listOf("lhdc", "ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11, 31), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11, 31), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 31, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B173", "Nothing Ear (3)", "earthree", listOf("Nothing Ear (3)", "Ear (3)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = true, advancedEq = true,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(9, 8, 11, 31), listOf(29)), NothingGesture(2, 1, 3, true, listOf(9, 8, 11, 31, 1), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 18, 19, 29, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 11, 31, 18, 19, 1), listOf()), NothingGesture(4, 1, 7, true, listOf(33, 11, 1), listOf(29)), NothingGesture(4, 1, 2, true, listOf(), listOf(29)), NothingGesture(2, 1, 3, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B174", "Nothing Ear (open)", "flaffy", listOf("Nothing ear (open)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf(), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = false, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11, 31), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31), listOf()), NothingGesture(2, 1, 7, true, listOf(18, 19, 11, 31), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B183", "Nothing (project 24272)", "hitmontop", listOf(), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = false, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = false,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(8, 9, 11, 31), listOf(29)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31), listOf()), NothingGesture(2, 1, 7, true, listOf(10, 18, 19, 11, 31), listOf()), NothingGesture(2, 1, 9, true, listOf(10, 18, 19, 11, 31, 1), listOf()), NothingGesture(2, 8, 1, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B190", "Nothing Ear (3a)", "", listOf("Nothing Ear (3a)"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(),
            ),
        ),
    ),
    NothingModel(
        "B163", "CMF Buds Pro", "corsola", listOf("CMF Buds Pro", "Buds Pro"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = false, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 1), listOf())),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3400.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B164", "CMF Neckband Pro", "crobat", listOf("CMF Neckband Pro"), io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf(), earDetection = false, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(6, 1, 2, true, listOf(8, 9, 11), listOf(29)), NothingGesture(6, 1, 3, true, listOf(8, 9, 11), listOf()), NothingGesture(6, 1, 7, true, listOf(10), listOf()), NothingGesture(6, 8, 1, false, listOf(), listOf(-1)), NothingGesture(6, 8, 10, false, listOf(), listOf(23)), NothingGesture(6, 8, 1, false, listOf(), listOf(-1)), NothingGesture(6, 1, 7, false, listOf(), listOf(1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B168", "CMF Buds", "donphan", listOf("CMF Buds"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "transparency", "off"), eqPresets = false, bassBoost = true, spatialAudio = false,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 1), listOf())),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B172", "CMF Buds Pro 2", "espeon", listOf("CMF Buds Pro 2"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = false, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 31, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf()), NothingGesture(4, 1, 1, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 1, 2, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 9, 2, true, listOf(3, 25, 1), listOf()), NothingGesture(4, 1, 3, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 9, 3, true, listOf(26, 1), listOf()), NothingGesture(4, 1, 7, true, listOf(10, 11, 17, 31, 1), listOf()), NothingGesture(4, 1, 10, true, listOf(23, 1), listOf()), NothingGesture(4, 1, 2, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B179", "CMF Buds 2", "girafarig", listOf("CMF Buds 2"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf(), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 31, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf())),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B184", "CMF Buds 2 Plus", "gligar", listOf("CMF Buds 2 Plus"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 31, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf())),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B185", "CMF Buds 2a", "hoothoot", listOf("CMF Buds 2a"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "transparency", "off"), eqPresets = false, bassBoost = true, spatialAudio = false,
                codecs = listOf(), earDetection = false, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 31, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf())),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B187", "CMF Buds Pro 2", "heracross", listOf("CMF Buds Pro 2"), io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS,
        crc = true, activate = true, headTracking = false,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = false, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = true, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(2, 1, 2, true, listOf(2, 8, 9, 11, 31, 1), listOf(3)), NothingGesture(2, 1, 3, true, listOf(8, 9, 11, 31, 1), listOf(4)), NothingGesture(2, 1, 7, true, listOf(10, 11, 31, 1), listOf()), NothingGesture(2, 1, 9, true, listOf(18, 19, 11, 31, 1), listOf()), NothingGesture(4, 1, 1, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 1, 2, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 9, 2, true, listOf(3, 25, 1), listOf()), NothingGesture(4, 1, 3, true, listOf(2, 9, 8, 11, 17, 31, 1), listOf()), NothingGesture(4, 9, 3, true, listOf(26, 1), listOf()), NothingGesture(4, 1, 7, true, listOf(10, 11, 17, 31, 1), listOf()), NothingGesture(4, 1, 10, true, listOf(23, 1), listOf()), NothingGesture(4, 1, 2, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 6900.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B170", "Nothing Headphone (1)", "elekid", listOf("Nothing Headphone (1)"), io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES,
        crc = true, activate = true, headTracking = true,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = "*.*.1.74",
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(6, 10, 1, true, listOf(32, 11, 31, 10, 27, 29, 34, 1), listOf(-3)), NothingGesture(6, 10, 7, true, listOf(32, 11, 31, 10, 27, 33, 29, 34, 1), listOf(-3)), NothingGesture(6, 1, 1, false, listOf(), listOf(2)), NothingGesture(6, 1, 7, true, listOf(10, 1), listOf()), NothingGesture(6, 1, -4, false, listOf(), listOf(-4)), NothingGesture(6, 1, -5, false, listOf(), listOf(-1)), NothingGesture(6, 1, -6, false, listOf(), listOf(-2))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3500.0, 1.0),
            ),
            NothingConfig(
                minFirmware = "*.*.1.75", maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = true, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = true, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = false, personalizedAnc = false, powerOffTime = false, callTransparency = false, advancedEq = true,
                gestures = listOf(NothingGesture(6, 10, 1, true, listOf(32, 11, 31, 10, 27, 29, 34, 1), listOf(-3)), NothingGesture(6, 10, 7, true, listOf(32, 11, 31, 10, 27, 33, 29, 34, 1), listOf(-3)), NothingGesture(6, 1, 1, false, listOf(), listOf(2)), NothingGesture(6, 1, 7, true, listOf(10, 1), listOf()), NothingGesture(6, 1, -4, false, listOf(), listOf(-4)), NothingGesture(6, 1, -5, false, listOf(), listOf(-1)), NothingGesture(6, 1, -6, false, listOf(), listOf(-2))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3500.0, 1.0),
            ),
        ),
    ),
    NothingModel(
        "B175", "CMF Headphone Pro", "forretress", listOf("CMF Headphone Pro"), io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES,
        crc = true, activate = true, headTracking = true,
        configs = listOf(
            NothingConfig(
                minFirmware = null, maxFirmware = null,
                anc = listOf("high", "mid", "low", "adaptive", "transparency", "off"), eqPresets = true, bassBoost = false, spatialAudio = true,
                codecs = listOf("ldac"), earDetection = false, lowLatency = true, fitTest = false, dualConnection = true, diracOpteo = true, personalizedAnc = false, powerOffTime = true, callTransparency = false, advancedEq = false,
                gestures = listOf(NothingGesture(6, 10, 1, true, listOf(31, 11, 10, 27, 29, 1), listOf()), NothingGesture(6, 10, 7, true, listOf(31, 11, 10, 27, 33, 29, 1), listOf()), NothingGesture(6, 5, 1, true, listOf(35, 36), listOf()), NothingGesture(6, 1, 7, true, listOf(10), listOf()), NothingGesture(6, 8, 1, false, listOf(), listOf(-1)), NothingGesture(6, 8, 2, false, listOf(), listOf(-1)), NothingGesture(6, 8, 3, false, listOf(), listOf(-1)), NothingGesture(6, 8, -4, false, listOf(), listOf(-1))),
                simpleEq = NothingSimpleEq(140.0, 0.8, 980.0, 0.7, 3500.0, 1.0),
            ),
        ),
    ),
)
