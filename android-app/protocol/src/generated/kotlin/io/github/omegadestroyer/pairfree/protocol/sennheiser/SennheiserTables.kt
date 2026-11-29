// Generated from data/sennheiser by the generateSennheiserTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.sennheiser

/** The transport and the notification registration (data/sennheiser/commands.json). */
public object SennheiserWire {
    /** The RFCOMM service of Sennheiser's GAIA 3 products. */
    public const val CLASSIC_UUID: String = "a2129ff3-081b-4c45-8afe-469d9c4842ec"
    /** Sennheiser's own vendor id, and Qualcomm's. */
    public const val VENDOR: Int = 0x0495
    public const val QUALCOMM_VENDOR: Int = 0x001D
    public const val REGISTER_VENDOR: Int = 0x0495
    public const val REGISTER_COMMAND: Int = 0x0007
    /** The Sennheiser feature ids a registration names. */
    public val FEATURES: Map<String, Int> = mapOf("core" to 0, "device" to 2, "battery" to 3, "generic_audio" to 4, "user_eq" to 8, "versions" to 9, "device_management" to 10, "mmi" to 11, "transparent_hearing" to 12, "anc" to 13, "fit_test" to 15, "personalized_sound" to 16, "auracast" to 21, "find_device" to 22)
}

/** One property: its read and its write, as command words (data/sennheiser/commands.json). */
public class SennheiserCommand(
    public val id: String,
    public val vendor: Int,
    public val get: Int?,
    public val replyParams: List<String>,
    public val notification: Int?,
    public val set: Int?,
    public val setParams: List<String>,
    public val values: Map<String, Int>,
    /** True when the channel's opening reads it (a read with no payload); the others are read by the feature that needs them. */
    public val open: Boolean,
)

public object SennheiserCommands {
    public val ALL: List<SennheiserCommand> = listOf(
        SennheiserCommand(
            "battery_percent", 0x0495, 0x0603, listOf("UINT8", "UINT8"), 0x0683,
            null, listOf(), mapOf(), true,
        ),
        SennheiserCommand(
            "battery_charging", 0x0495, 0x0602, listOf("UINT8", "UINT8"), 0x0682,
            null, listOf(), mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2), true,
        ),
        SennheiserCommand(
            "codec", 0x0495, 0x0800, listOf("UINT8"), 0x0880,
            null, listOf(), mapOf("SBC" to 0, "AAC" to 1, "aptX" to 2, "aptX-LL" to 3, "MP3" to 4, "aptX-HD" to 5, "Faststream" to 6, "LHDC" to 7, "aptX adaptive" to 8, "aptX Lossless" to 9, "LC3" to 10, "" to 255), true,
        ),
        SennheiserCommand(
            "firmware_version", 0x0495, 0x1201, listOf("UINT16", "UINT16", "UINT16"), null,
            null, listOf(), mapOf(), true,
        ),
        SennheiserCommand(
            "model_id", 0x0495, 0x1206, listOf("STRING"), null,
            null, listOf(), mapOf(), true,
        ),
        SennheiserCommand(
            "anc_status", 0x0495, 0x1A05, listOf("UINT8"), 0x1A85,
            0x1A04, listOf("UINT8"), mapOf("OFF" to 0, "ON" to 1), true,
        ),
        SennheiserCommand(
            "anc_mode", 0x0495, 0x1A01, listOf("UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8"), 0x1A81,
            0x1A00, listOf("UINT8", "UINT8"), mapOf("OFF" to 0, "ANTI_WIND" to 1, "COMFORT" to 2, "HYBRID" to 3), true,
        ),
        SennheiserCommand(
            "transparency_status", 0x0495, 0x1805, listOf("UINT8"), 0x1885,
            0x1804, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "transparency_pause", 0x0495, 0x1801, listOf("UINT8"), null,
            0x1800, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "on_head", 0x0495, 0x0401, listOf("UINT8"), null,
            0x0400, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "smart_pause", 0x0495, 0x080D, listOf("UINT8"), null,
            0x080C, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "auto_call", 0x0495, 0x080B, listOf("UINT8"), null,
            0x080A, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "comfort_call", 0x0495, 0x0815, listOf("UINT8"), null,
            0x0814, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "low_latency", 0x0495, 0x0818, listOf("UINT8"), 0x0898,
            0x0817, listOf("UINT8"), mapOf("OFF" to 0, "ON" to 1), true,
        ),
        SennheiserCommand(
            "touch_lock", 0x0495, 0x1607, listOf("UINT8"), null,
            0x1606, listOf("UINT8"), mapOf("OFF" to 0, "ON" to 1), true,
        ),
        SennheiserCommand(
            "eco_mode", 0x0495, 0x0609, listOf("UINT8"), null,
            0x0608, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "battery_protection", 0x0495, 0x060B, listOf("UINT8"), null,
            0x060A, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "prompt_mode", 0x0495, 0x0802, listOf("UINT8"), null,
            0x0801, listOf("UINT8"), mapOf("toneVoiceOff" to 0, "toneOn" to 1, "toneVoiceOn" to 2), true,
        ),
        SennheiserCommand(
            "sidetone", 0x0495, 0x0806, listOf("UINT8"), null,
            0x0805, listOf("UINT8"), mapOf("OFF" to 0, "MIN" to 1, "MAX" to 2), true,
        ),
        SennheiserCommand(
            "bt_compat", 0x0495, 0x0406, listOf("UINT8"), null,
            0x0405, listOf("UINT8"), mapOf("betterCompatibility" to 1, "betterAudio" to 0), true,
        ),
        SennheiserCommand(
            "anc_level", 0x0495, 0x1A03, listOf("UINT8"), 0x1A83,
            0x1A02, listOf("UINT8"), mapOf(), true,
        ),
        SennheiserCommand(
            "transparency_level", 0x0495, 0x1803, listOf("UINT8"), 0x1883,
            0x1802, listOf("UINT8"), mapOf(), true,
        ),
        SennheiserCommand(
            "prompt_language", 0x0495, 0x0807, listOf("UINT8"), null,
            null, listOf(), mapOf("ENGLISH" to 0, "GERMAN" to 1, "FRENCH" to 2, "SPANISH" to 3, "CHINESE" to 4, "JAPANESE" to 5, "RUSSIAN" to 6, "KOREAN" to 7), true,
        ),
        SennheiserCommand(
            "tap_sensitivity", 0x0495, 0x2601, listOf("UINT8"), null,
            0x2600, listOf("UINT8"), mapOf("LOW" to 2, "MID" to 1, "HIGH" to 0), true,
        ),
        SennheiserCommand(
            "open_eartip", 0x0495, 0x0811, listOf("UINT8"), 0x0891,
            0x0810, listOf("UINT8"), mapOf("OFF" to 0, "ON" to 1), true,
        ),
        SennheiserCommand(
            "lossless", 0x0495, 0x0408, listOf("UINT8"), null,
            0x0407, listOf("UINT8"), mapOf("LOSSLESS_OFF" to 0, "LOSSLESS_ON" to 1), true,
        ),
        SennheiserCommand(
            "physical_state", 0x0495, 0x0402, listOf("UINT8", "UINT8"), 0x0482,
            null, listOf(), mapOf("UNKNOWN" to 0, "IN_CASE" to 1, "NOT_ON_HEAD" to 2, "ON_HEAD" to 3), true,
        ),
        SennheiserCommand(
            "sample_rate", 0x0495, 0x081A, listOf("UINT32"), 0x089A,
            null, listOf(), mapOf(), true,
        ),
        SennheiserCommand(
            "touch_area", 0x0495, 0x1609, listOf("UINT8"), null,
            0x1608, listOf("UINT8"), mapOf("on" to 1, "off" to 0), true,
        ),
        SennheiserCommand(
            "auto_off", 0x0495, 0x0601, listOf("UINT8", "UINT16"), null,
            0x0600, listOf("UINT8", "UINT16"), mapOf(), false,
        ),
        SennheiserCommand(
            "mmi_is_default", 0x0495, 0x1605, listOf("BOOL"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "mmi_default", 0x0495, null, listOf(), null,
            0x1604, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "mmi", 0x0495, 0x1601, listOf("UINT8", "UINT8", "UINT8"), null,
            0x1600, listOf("UINT8", "UINT8", "UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "audio_mode", 0x0495, 0x0804, listOf("UINT16"), 0x0884,
            0x0803, listOf("UINT16"), mapOf("OFF" to 0, "USEREQ" to 1, "SPEECHMODE" to 2, "PERSONALIZED_SOUND" to 3), true,
        ),
        SennheiserCommand(
            "eq2_config", 0x0495, 0x1000, listOf("UINT8", "INT8", "INT8", "UINT8", "UINT8"), null,
            null, listOf(), mapOf(), true,
        ),
        SennheiserCommand(
            "eq2_slider", 0x0495, 0x1002, listOf("INT8"), null,
            0x1001, listOf("UINT8", "INT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "eq_submode", 0x0495, 0x1009, listOf("UINT8"), 0x1089,
            0x1008, listOf("UINT8"), mapOf(), true,
        ),
        SennheiserCommand(
            "eq1_knob", 0x0495, 0x1005, listOf("UINT16"), null,
            0x1004, listOf("UINT16", "UINT16"), mapOf(), false,
        ),
        SennheiserCommand(
            "eq1_params", 0x0495, 0x1003, listOf("INT16"), null,
            0x1002, listOf("INT16"), mapOf(), false,
        ),
        SennheiserCommand(
            "eq1_level_shift", 0x0495, 0x1007, listOf("INT8"), null,
            0x1006, listOf("INT8"), mapOf(), true,
        ),
        SennheiserCommand(
            "find_ring", 0x0495, null, listOf(), null,
            0x2C02, listOf("UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "find_stop", 0x0495, null, listOf(), null,
            0x2C01, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "find_query", 0x0495, 0x2C03, listOf(), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "personalized_mode", 0x0495, 0x2001, listOf("UINT8"), 0x2081,
            0x2000, listOf("UINT8"), mapOf("not_parameterized" to 0, "disabled" to 1, "standby" to 2, "enabled" to 3, "calibrating" to 4), false,
        ),
        SennheiserCommand(
            "personalized_reset", 0x0495, null, listOf(), null,
            0x2009, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "fit_precondition", 0x0495, 0x1E01, listOf(), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "fit_check", 0x0495, 0x1E00, listOf(), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_count", 0x0495, 0x1400, listOf("UINT16"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_info", 0x0495, 0x1401, listOf("UINT8", "UINT8", "UINT8", "STRING"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_own", 0x0495, 0x1407, listOf("UINT8"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_connect", 0x0495, null, listOf(), null,
            0x1402, listOf("UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_disconnect", 0x0495, null, listOf(), null,
            0x1403, listOf("UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_delete", 0x0495, null, listOf(), null,
            0x1405, listOf("UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "peer_status", 0x0495, 0x1404, listOf("UINT8", "UINT8"), 0x1484,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "sensor_data", 0x0495, 0x2200, listOf("UINT8", "UINT8"), 0x2280,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "sensor_enable", 0x0495, null, listOf(), null,
            0x2201, listOf("UINT8", "UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "sensor_state", 0x0495, 0x2202, listOf("UINT8", "UINT8"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "reboot", 0x0495, null, listOf(), null,
            0x060F, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_add", 0x0495, null, listOf(), null,
            0x2A02, listOf("UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_remove", 0x0495, null, listOf(), null,
            0x2A05, listOf("UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_code", 0x0495, null, listOf(), null,
            0x2A04, listOf("UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8"), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_ids", 0x0495, 0x2A22, listOf("UINT8", "UINT8"), 0x2AA2,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_state", 0x0495, 0x2A21, listOf("UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT32", "UINT8", "UINT8"), null,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_scan", 0x0495, null, listOf(), null,
            0x2A23, listOf("UINT16"), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_scan_stop", 0x0495, null, listOf(), null,
            0x2A24, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_result", 0x0495, 0x2A20, listOf("UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT8", "UINT16", "UINT8", "UINT32", "UINT8", "UINT8"), 0x2AA0,
            null, listOf(), mapOf(), false,
        ),
        SennheiserCommand(
            "auracast_scan_status", 0x0495, 0x2A25, listOf("UINT8"), 0x2AA5,
            null, listOf(), mapOf("STOPPED" to 0, "STARTED" to 1, "IN_PROGRESS" to 2, "TIMEOUT" to 3, "FAILED" to 4), false,
        ),
    )
    public const val BATTERY_PERCENT: String = "battery_percent"
    public const val BATTERY_CHARGING: String = "battery_charging"
    public const val CODEC: String = "codec"
    public const val FIRMWARE_VERSION: String = "firmware_version"
    public const val MODEL_ID: String = "model_id"
    public const val ANC_STATUS: String = "anc_status"
    public const val ANC_MODE: String = "anc_mode"
    public const val TRANSPARENCY_STATUS: String = "transparency_status"
    public const val TRANSPARENCY_PAUSE: String = "transparency_pause"
    public const val ON_HEAD: String = "on_head"
    public const val SMART_PAUSE: String = "smart_pause"
    public const val AUTO_CALL: String = "auto_call"
    public const val COMFORT_CALL: String = "comfort_call"
    public const val LOW_LATENCY: String = "low_latency"
    public const val TOUCH_LOCK: String = "touch_lock"
    public const val ECO_MODE: String = "eco_mode"
    public const val BATTERY_PROTECTION: String = "battery_protection"
    public const val PROMPT_MODE: String = "prompt_mode"
    public const val SIDETONE: String = "sidetone"
    public const val BT_COMPAT: String = "bt_compat"
    public const val ANC_LEVEL: String = "anc_level"
    public const val TRANSPARENCY_LEVEL: String = "transparency_level"
    public const val PROMPT_LANGUAGE: String = "prompt_language"
    public const val TAP_SENSITIVITY: String = "tap_sensitivity"
    public const val OPEN_EARTIP: String = "open_eartip"
    public const val LOSSLESS: String = "lossless"
    public const val PHYSICAL_STATE: String = "physical_state"
    public const val SAMPLE_RATE: String = "sample_rate"
    public const val TOUCH_AREA: String = "touch_area"
    public const val AUTO_OFF: String = "auto_off"
    public const val MMI_IS_DEFAULT: String = "mmi_is_default"
    public const val MMI_DEFAULT: String = "mmi_default"
    public const val MMI: String = "mmi"
    public const val AUDIO_MODE: String = "audio_mode"
    public const val EQ2_CONFIG: String = "eq2_config"
    public const val EQ2_SLIDER: String = "eq2_slider"
    public const val EQ_SUBMODE: String = "eq_submode"
    public const val EQ1_KNOB: String = "eq1_knob"
    public const val EQ1_PARAMS: String = "eq1_params"
    public const val EQ1_LEVEL_SHIFT: String = "eq1_level_shift"
    public const val FIND_RING: String = "find_ring"
    public const val FIND_STOP: String = "find_stop"
    public const val FIND_QUERY: String = "find_query"
    public const val PERSONALIZED_MODE: String = "personalized_mode"
    public const val PERSONALIZED_RESET: String = "personalized_reset"
    public const val FIT_PRECONDITION: String = "fit_precondition"
    public const val FIT_CHECK: String = "fit_check"
    public const val PEER_COUNT: String = "peer_count"
    public const val PEER_INFO: String = "peer_info"
    public const val PEER_OWN: String = "peer_own"
    public const val PEER_CONNECT: String = "peer_connect"
    public const val PEER_DISCONNECT: String = "peer_disconnect"
    public const val PEER_DELETE: String = "peer_delete"
    public const val PEER_STATUS: String = "peer_status"
    public const val SENSOR_DATA: String = "sensor_data"
    public const val SENSOR_ENABLE: String = "sensor_enable"
    public const val SENSOR_STATE: String = "sensor_state"
    public const val REBOOT: String = "reboot"
    public const val AURACAST_ADD: String = "auracast_add"
    public const val AURACAST_REMOVE: String = "auracast_remove"
    public const val AURACAST_CODE: String = "auracast_code"
    public const val AURACAST_IDS: String = "auracast_ids"
    public const val AURACAST_STATE: String = "auracast_state"
    public const val AURACAST_SCAN: String = "auracast_scan"
    public const val AURACAST_SCAN_STOP: String = "auracast_scan_stop"
    public const val AURACAST_RESULT: String = "auracast_result"
    public const val AURACAST_SCAN_STATUS: String = "auracast_scan_status"
}

/** The equalizers' numbers (data/sennheiser/eq.json): the five-band shelf filter sets, the three-band constants and the presets. */
public object SennheiserEqTables {
    public val GEN2_HZ: List<Int> = listOf(63, 250, 1000, 4000, 8000)
    public const val GEN2_RANGE_DB: Int = 6
    public val THREE_BAND_HZ: List<Int> = listOf(50, 1000, 8000)
    public const val THREE_BAND_BASS_BOOST: Double = 5.0
    public const val THREE_BAND_BASS_FREQUENCY: Int = 150
    public const val THREE_BAND_LOWER_MID_FREQUENCY: Int = 280
    public const val THREE_BAND_UPPER_MID_FREQUENCY: Int = 1600
    public const val THREE_BAND_RANGE_DB: Int = 6
    public val GEN1: Map<String, SennheiserShelfEq> = mapOf(
        "momentum4" to SennheiserShelfEq(listOf(5.0, 5.0, 0.0, 0.0, 0.0), listOf(-26.683, -10.813, -4.773, -4.813, -5.993), listOf(5.0, 5.0, 4.0, 3.0, 2.0), listOf(0.707107, 0.707107, 0.707107, 0.707107), listOf(0, 120, 400, 3000, 6000), listOf(63, 250, 1000, 4000, 8000), 6),
        "accentum" to SennheiserShelfEq(listOf(5.0, -2.0, 0.0, 0.0, 0.0), listOf(-26.683, -10.813, -4.773, -4.813, -5.993), listOf(0.0, 0.0, 0.0, 0.0, 0.0), listOf(0.707107, 0.707107, 0.707107, 0.707107), listOf(0, 125, 400, 1600, 5000), listOf(50, 250, 800, 3000, 8000), 6),
        "mtw3" to SennheiserShelfEq(listOf(4.0, 1.5, 0.0, 0.0, 0.0), listOf(-28.4, -10.6, -3.7, -3.6, -13.9), listOf(3.0, 6.0, 3.0, 3.0, 3.0), listOf(0.5, 0.707107, 0.707107, 0.707107), listOf(0, 90, 325, 1500, 6500), listOf(63, 250, 1000, 4000, 8000), 6),
        "momentum_sport" to SennheiserShelfEq(listOf(3.0, 3.0, 0.0, 0.0, 0.0), listOf(-28.4, -10.6, -3.7, -3.6, -13.9), listOf(2.0, 2.0, 2.0, 2.0, 2.0), listOf(0.5, 0.707107, 0.707107, 0.707107), listOf(0, 90, 325, 1500, 6500), listOf(63, 250, 1000, 4000, 8000), 6),
        "accentum_tw" to SennheiserShelfEq(listOf(6.0, 3.0, 0.0, 1.5, 0.0), listOf(-26.683, -10.813, -4.773, -4.813, -5.993), listOf(2.5, 2.5, 2.5, 2.5, 2.5), listOf(0.5, 0.707107, 0.707107, 0.707107), listOf(0, 90, 325, 1500, 6500), listOf(63, 250, 1000, 4000, 8000), 6),
        "mtw4" to SennheiserShelfEq(listOf(4.0, 1.5, 0.0, 0.0, 0.0), listOf(-28.4, -10.6, -3.7, -3.6, -13.9), listOf(3.0, 3.0, 3.0, 3.0, 3.0), listOf(0.5, 0.707107, 0.707107, 0.707107), listOf(0, 90, 325, 1500, 6500), listOf(63, 250, 1000, 4000, 8000), 6),
    )
    public val PRESETS: Map<String, List<Pair<String, List<Double>>>> = mapOf(
        "default3" to listOf("Rock" to listOf(0.0, 3.0, 0.0), "Pop" to listOf(0.0, 2.0, 3.0), "Dance" to listOf(2.0, -2.0, 2.0), "Hip hop" to listOf(3.0, 2.0, 0.0), "Classical" to listOf(-2.0, 0.0, 1.0), "Movie" to listOf(0.7, 1.2, -2.2)),
        "momentum4" to listOf("Rock" to listOf(0.0, 2.0, 2.5, 1.5, -2.0), "Pop" to listOf(0.0, -2.5, 0.0, 2.5, 0.0), "Dance" to listOf(3.5, 2.0, -1.5, 1.5, 3.0), "Hip hop" to listOf(3.0, 1.5, -1.5, 0.0, -1.5), "Classical" to listOf(-2.0, -1.5, 0.0, 3.5, 4.0), "Movie" to listOf(0.0, 0.0, 2.0, 2.0, -2.0), "Jazz" to listOf(-3.2, 0.0, 2.2, 2.2, 0.0)),
        "accentum" to listOf("Rock" to listOf(0.0, 0.0, 3.0, 3.0, -1.0), "Pop" to listOf(0.0, -5.0, 0.0, 5.0, 0.0), "Dance" to listOf(2.0, -3.0, -3.0, 1.0, 1.0), "Hip hop" to listOf(3.0, -1.0, -4.0, 2.0, 0.0), "Classical" to listOf(0.0, 0.0, 0.0, 1.0, 2.0), "Movie" to listOf(0.0, 0.0, 2.0, 2.0, -1.0), "Jazz" to listOf(-3.0, 0.0, 2.0, 2.0, 0.0)),
        "mtw3" to listOf("Rock" to listOf(-2.5, 0.5, 2.5, -0.5, -3.5), "Pop" to listOf(0.0, -2.5, 0.0, 2.5, -1.0), "Dance" to listOf(3.0, -1.0, -2.0, 0.0, 1.0), "Hip hop" to listOf(2.5, 1.5, -1.5, -1.5, -1.5), "Classical" to listOf(-3.5, -1.5, 0.0, 1.5, 0.5), "Movie" to listOf(-3.0, -1.0, 0.0, 1.0, -4.0), "Jazz" to listOf(-4.0, 0.0, 1.0, 3.0, -1.0)),
        "momentum_sport" to listOf("Natural" to listOf(-2.0, 1.0, 0.0, 0.7, 0.0), "Rock" to listOf(-2.5, 0.5, 2.5, -0.5, -3.5), "Pop" to listOf(0.0, -2.5, 0.0, 2.5, -1.0), "Dance" to listOf(3.0, -1.0, -2.0, 0.0, 1.0), "Hip hop" to listOf(2.5, 1.5, -1.5, -1.5, -1.5), "Classical" to listOf(-3.5, -1.5, 0.0, 1.5, 0.5), "Movie" to listOf(-3.0, -1.0, 0.0, 1.0, -4.0), "Jazz" to listOf(-4.0, 0.0, 1.0, 3.0, -1.0)),
    )
}

/** The touch and button numbers and the choices of auto power-off and transparency (data/sennheiser/touch.json). */
public object SennheiserTouchTables {
    public val ACTIONS: Map<String, Int> = mapOf("none" to 0, "play_pause" to 1, "next_song" to 2, "previous_song" to 3, "volume_up" to 4, "volume_down" to 5, "transparent_hearing" to 6, "voice_assistant" to 7, "anc" to 9, "toggle_lock" to 13, "toggle_open_ear_tip" to 16, "anc_th_toggle" to 18, "toggle_bass_boost" to 21, "sound_mode_toggle" to 15)
    public val GESTURES: Map<String, Int> = mapOf("single" to 1, "double" to 2, "triple" to 3, "long_press" to 4)
    public val BUTTONS: Map<String, Int> = mapOf("right" to 0, "left" to 1)
    public val AUTO_OFF_SECONDS: List<Int> = listOf(0, 900, 1800, 3600)
    public val TRANSPARENCY_LEVELS: List<Int> = listOf(1, 50, 100)
}

/** The older GAIA v2 products (data/sennheiser/gaia2.json): their serial service and vendors. */
public object Gaia2Wire {
    public const val SPP_UUID: String = "a2129ff3-081b-4c45-8afe-469d9c4842eb"
    public const val VENDOR: Int = 0x0494
    public const val QUALCOMM_VENDOR: Int = 0x000A
}

/** One property of a GAIA v2 product: the vendor and command of its read and its write (null when it has none), and the app's map of names to numbers. */
public class Gaia2Prop(public val id: String, public val getVendor: Int?, public val get: Int?, public val setVendor: Int?, public val set: Int?, public val values: Map<String, Int>)

public class Gaia2Model(public val name: String, public val form: io.github.omegadestroyer.pairfree.protocol.Form, public val names: List<String>, public val ble: Boolean, public val eq: Boolean, public val props: Map<String, Gaia2Prop>, public val bleUuids: SennheiserBle? = null)

internal val GAIA2_MODELS: List<Gaia2Model> = listOf(
    Gaia2Model("CX 350BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("CX 350BT"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("HD 250BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HD 250BT"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("HD 350BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HD 350BT"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "MIN" to 1, "MAX" to 2)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("HD 450BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HD 450BT"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "MIN" to 1, "MAX" to 2)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("HD 450SE", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HD 450SE"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "MIN" to 1, "MAX" to 2)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("HD 458BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HD 458BT"), false, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "battery_charging" to Gaia2Prop("battery_charging", 0x0494, 0x0185, null, null, mapOf("DISCONNECTED" to 0, "NORMAL_CHARGING" to 1, "CHARGING_COMPLETE" to 2)), "audio_mode" to Gaia2Prop("audio_mode", 0x0494, 0x0786, 0x0494, 0x0706, mapOf("USEREQ" to 1, "SPEECHMODE" to 2)), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "MIN" to 1, "MAX" to 2)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()),
    ), null),
    Gaia2Model("IE 80S BT", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("IE 80S BT"), false, false, mapOf(
            "prompt_mode" to Gaia2Prop("prompt_mode", 0x0494, 0x0781, 0x0494, 0x0701, mapOf("toneVoiceOff" to 0, "toneOn" to 1, "toneVoiceOn" to 2)), "auto_call" to Gaia2Prop("auto_call", 0x0494, 0x0684, 0x0494, 0x0604, mapOf("on" to 1, "off" to 0)), "smart_pause" to Gaia2Prop("smart_pause", 0x0494, 0x0682, 0x0494, 0x0602, mapOf("on" to 1, "off" to 0)), "codec" to Gaia2Prop("codec", 0x0494, 0x0184, null, null, mapOf("SBC" to 0, "AAC" to 1, "aptX" to 2, "aptX-LL" to 3, "MP3" to 4, "aptX-HD" to 5, "FastStream" to 6, "LHDC" to 7, "aptX adaptive" to 8, "" to 255)), "auto_off" to Gaia2Prop("auto_off", 0x000A, 0x0189, 0x000A, 0x0109, mapOf()), "multi_function" to Gaia2Prop("multi_function", 0x0494, 0x0186, 0x0494, 0x0106, mapOf("VoiceAssistant" to 0, "EQModes" to 1)), "prompt_language" to Gaia2Prop("prompt_language", 0x000A, 0x0292, 0x000A, 0x0212, mapOf("ENGLISH" to 0, "GERMAN" to 1, "CHINESE" to 2, "JAPANESE" to 3, "KOREAN" to 4)), "eq5_param" to Gaia2Prop("eq5_param", 0x000A, 0x029A, 0x000A, 0x021A, mapOf()), "eq5_group" to Gaia2Prop("eq5_group", null, null, 0x000A, 0x021B, mapOf()), "eq5_store" to Gaia2Prop("eq5_store", null, null, 0x0494, 0x0606, mapOf()), "eq_control" to Gaia2Prop("eq_control", 0x000A, 0x0294, 0x000A, 0x0214, mapOf("on" to 1, "off" to 2, "off_old" to 0)),
    ), null),
    Gaia2Model("CX 400BT True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("CX TW", "CX 400BT TW"), true, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "ON" to 1)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()), "prompt_mode" to Gaia2Prop("prompt_mode", 0x0494, 0x0781, 0x0494, 0x0701, mapOf("toneVoiceOff" to 0, "toneOn" to 1, "toneVoiceOn" to 2)), "auto_call" to Gaia2Prop("auto_call", 0x0494, 0x0684, 0x0494, 0x0604, mapOf("on" to 1, "off" to 0)), "smart_pause" to Gaia2Prop("smart_pause", 0x0494, 0x0682, 0x0494, 0x0602, mapOf("on" to 1, "off" to 0)), "prompt_language" to Gaia2Prop("prompt_language", 0x0494, 0x0783, 0x0494, 0x0703, mapOf("ENGLISH" to 0, "GERMAN" to 1, "CHINESE" to 2)), "touch_lock" to Gaia2Prop("touch_lock", 0x0494, 0x0681, 0x0494, 0x0601, mapOf("OFF" to 0, "ON" to 1)), "transparency_status" to Gaia2Prop("transparency_status", 0x0494, 0x0785, 0x0494, 0x0705, mapOf("off" to 0, "low" to 1, "mid" to 2, "high" to 3)), "anc_state" to Gaia2Prop("anc_state", 0x0494, 0x0788, 0x0494, 0x0708, mapOf("OFF" to 0, "ON" to 1, "ADAPTIVE" to 2)),
    ), SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "63331338-23C1-11E5-B696-FEFF819CDC9F", "63331339-23C1-11E5-B696-FEFF819CDC9F", "6333133A-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    Gaia2Model("Momentum True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM TW"), true, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0281, null, null, mapOf()), "prompt_mode" to Gaia2Prop("prompt_mode", 0x0494, 0x0781, 0x0494, 0x0701, mapOf("toneVoiceOff" to 0, "toneOn" to 1, "toneVoiceOn" to 2)), "auto_call" to Gaia2Prop("auto_call", 0x0494, 0x0684, 0x0494, 0x0604, mapOf("on" to 1, "off" to 0)), "smart_pause" to Gaia2Prop("smart_pause", 0x0494, 0x0682, 0x0494, 0x0602, mapOf("on" to 1, "off" to 0)), "prompt_language" to Gaia2Prop("prompt_language", 0x000A, 0x0292, 0x000A, 0x0212, mapOf("ENGLISH" to 0, "GERMAN" to 1, "CHINESE" to 2)), "transparency_status" to Gaia2Prop("transparency_status", 0x0494, 0x0785, 0x0494, 0x0705, mapOf("on" to 1, "off" to 0)),
    ), SennheiserBle("63331337-23C1-11E5-B696-FEFF819CDC9F", "63331338-23C1-11E5-B696-FEFF819CDC9F", "63331339-23C1-11E5-B696-FEFF819CDC9F", "6333133A-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    Gaia2Model("Momentum True Wireless 2", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM TW 2"), true, true, mapOf(
            "battery_percent" to Gaia2Prop("battery_percent", 0x0494, 0x0182, null, null, mapOf()), "eq_knob" to Gaia2Prop("eq_knob", 0x0494, 0x0685, 0x0494, 0x0605, mapOf()), "eq_params" to Gaia2Prop("eq_params", null, null, 0x000A, 0x021B, mapOf()), "sidetone" to Gaia2Prop("sidetone", 0x0494, 0x0787, 0x0494, 0x0707, mapOf("OFF" to 0, "ON" to 1)), "firmware_version" to Gaia2Prop("firmware_version", 0x0494, 0x0280, null, null, mapOf()), "prompt_mode" to Gaia2Prop("prompt_mode", 0x0494, 0x0781, 0x0494, 0x0701, mapOf("toneVoiceOff" to 0, "toneOn" to 1, "toneVoiceOn" to 2)), "auto_call" to Gaia2Prop("auto_call", 0x0494, 0x0684, 0x0494, 0x0604, mapOf("on" to 1, "off" to 0)), "smart_pause" to Gaia2Prop("smart_pause", 0x0494, 0x0682, 0x0494, 0x0602, mapOf("on" to 1, "off" to 0)), "prompt_language" to Gaia2Prop("prompt_language", 0x0494, 0x0783, 0x0494, 0x0703, mapOf("ENGLISH" to 0, "GERMAN" to 1, "CHINESE" to 2)), "touch_lock" to Gaia2Prop("touch_lock", 0x0494, 0x0681, 0x0494, 0x0601, mapOf("OFF" to 0, "ON" to 1)), "transparency_status" to Gaia2Prop("transparency_status", 0x0494, 0x0785, 0x0494, 0x0705, mapOf("off" to 0, "low" to 1)), "anc_state" to Gaia2Prop("anc_state", 0x0494, 0x0788, 0x0494, 0x0708, mapOf("OFF" to 0, "ON" to 1, "ADAPTIVE" to 2)),
    ), SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "63331338-23C1-11E5-B696-FEFF819CDC9F", "63331339-23C1-11E5-B696-FEFF819CDC9F", "6333133A-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
)

/** The Nautilus headphones (data/sennheiser/nautilus.json): their serial service. */
public object NautilusWire {
    public const val SPP_UUID: String = "1ddce62a-ecb1-4455-8153-0743c87aec9f"
}

/** A Nautilus command: module, optional submodule, command, and the same of the answer (the answer's module and command are the app's own). */
public class NautilusCmd(public val module: Int, public val submodule: Int?, public val command: Int, public val replyModule: Int?, public val replySubmodule: Int?, public val replyCommand: Int?)

public class NautilusProp(public val id: String, public val get: NautilusCmd?, public val set: NautilusCmd?, public val values: Map<String, Int>)

public class NautilusModel(public val name: String, public val form: io.github.omegadestroyer.pairfree.protocol.Form, public val names: List<String>, public val props: Map<String, NautilusProp>)

internal val NAUTILUS_MODELS: List<NautilusModel> = listOf(
    NautilusModel("Momentum 3 Wireless", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("MOMENTUM 3"), mapOf("battery_percent" to NautilusProp("battery_percent", NautilusCmd(0x0012, null, 0x0003, 0x0012, null, 0x0003), null, mapOf()), "battery_level" to NautilusProp("battery_level", NautilusCmd(0x0012, null, 0x0001, 0x0012, null, 0x0001), null, mapOf()), "anc_mode" to NautilusProp("anc_mode", NautilusCmd(0x0017, null, 0x0009, 0x0017, null, 0x0009), NautilusCmd(0x0017, null, 0x0008, 0x0017, null, 0x0008), mapOf()), "ambient_audio" to NautilusProp("ambient_audio", NautilusCmd(0x0017, null, 0x000B, 0x0017, null, 0x000B), NautilusCmd(0x0017, null, 0x000A, 0x0017, null, 0x000A), mapOf("on" to 1, "off" to 0)), "anc_control" to NautilusProp("anc_control", NautilusCmd(0x0017, null, 0x0010, 0x0017, null, 0x0010), null, mapOf()), "ambient_toggle" to NautilusProp("ambient_toggle", null, NautilusCmd(0x0017, null, 0x0011, 0x0017, null, 0x0011), mapOf()), "proximity" to NautilusProp("proximity", NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), mapOf("DISABLED" to 0, "ENABLED" to 1, "STATUS" to 2)), "prompt_mode" to NautilusProp("prompt_mode", NautilusCmd(0x0007, null, 0x0005, 0x0007, null, 0x0005), NautilusCmd(0x0007, null, 0x0001, 0x0007, null, 0x0001), mapOf("ALL_DISABLED" to 0, "VOICE_ENABLED" to 1, "TONE_ENABLED" to 2, "TEMPORARY_ALL_DISABLED" to 3)), "prompt_language" to NautilusProp("prompt_language", NautilusCmd(0x0007, null, 0x0003, 0x0007, null, 0x0003), NautilusCmd(0x0007, null, 0x0002, 0x0007, null, 0x0002), mapOf("ENGLISH" to 0, "GERMAN" to 1, "FRENCH" to 2, "SPANISH" to 3, "CHINESE" to 4, "JAPANESE" to 5, "RUSSIAN" to 6, "KOREAN" to 7)), "codec" to NautilusProp("codec", NautilusCmd(0x000A, null, 0x0010, 0x000A, null, 0x0010), null, mapOf("CODEC_SBC" to 0, "CODEC_PCM" to 1, "CODEC_CVSD" to 2, "CODEC_ALAW" to 3, "CODEC_ULAW" to 4, "CODEC_G722" to 5, "CODEC_APTX" to 6, "CODEC_MSBC" to 7, "CODEC_CELT" to 8, "CODEC_BV16" to 9, "CODEC_AAC" to 10, "CODEC_APTXLL" to 90)), "firmware_version" to NautilusProp("firmware_version", NautilusCmd(0x0001, null, 0x0016, 0x0001, null, 0x0016), NautilusCmd(0x0001, null, 0x0017, 0x0001, null, 0x0017), mapOf()), "software_version" to NautilusProp("software_version", NautilusCmd(0x0001, null, 0x0003, 0x0001, null, 0x0003), null, mapOf()), "eq_params" to NautilusProp("eq_params", null, NautilusCmd(0x000A, null, 0x000D, 0x000A, null, 0x000D), mapOf()), "eq_knob" to NautilusProp("eq_knob", NautilusCmd(0x000A, null, 0x000F, 0x000A, null, 0x000F), NautilusCmd(0x000A, null, 0x000E, 0x000A, null, 0x000E), mapOf()), "assistant" to NautilusProp("assistant", NautilusCmd(0x0006, null, 0x0042, 0x0006, null, 0x0042), NautilusCmd(0x0006, null, 0x0041, 0x0006, null, 0x0041), mapOf("STANDARD" to 0, "GOOGLE_BISTO" to 1, "BAIDUS_DUEROS" to 2, "ALEXA" to 3)))),
    NautilusModel("PXC 550", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("PXC 550"), mapOf("battery_percent" to NautilusProp("battery_percent", NautilusCmd(0x0012, null, 0x0001, 0x0012, null, 0x0001), null, mapOf("0" to 0, "20" to 1, "40" to 2, "60" to 3, "80" to 4, "100" to 5)), "battery_level" to NautilusProp("battery_level", NautilusCmd(0x0012, null, 0x0001, 0x0012, null, 0x0001), null, mapOf()), "anc_mode" to NautilusProp("anc_mode", NautilusCmd(0x0017, null, 0x0009, 0x0017, null, 0x0009), NautilusCmd(0x0017, null, 0x0008, 0x0017, null, 0x0008), mapOf()), "anc_control" to NautilusProp("anc_control", NautilusCmd(0x0017, null, 0x0010, 0x0017, null, 0x0010), null, mapOf()), "proximity" to NautilusProp("proximity", NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), mapOf("DISABLED" to 0, "ENABLED" to 1, "STATUS" to 2)), "prompt_mode" to NautilusProp("prompt_mode", NautilusCmd(0x0007, null, 0x0005, 0x0007, null, 0x0005), NautilusCmd(0x0007, null, 0x0001, 0x0007, null, 0x0001), mapOf("ALL_DISABLED" to 0, "VOICE_ENABLED" to 1, "TONE_ENABLED" to 2, "TEMPORARY_ALL_DISABLED" to 3)), "prompt_language" to NautilusProp("prompt_language", NautilusCmd(0x0007, null, 0x0003, 0x0007, null, 0x0003), NautilusCmd(0x0007, null, 0x0002, 0x0007, null, 0x0002), mapOf("ENGLISH" to 0, "GERMAN" to 1, "FRENCH" to 2, "SPANISH" to 3, "CHINESE" to 4, "JAPANESE" to 5, "RUSSIAN" to 6, "KOREAN" to 7)), "anc_state" to NautilusProp("anc_state", NautilusCmd(0x0017, null, 0x0004, 0x0017, null, 0x0004), NautilusCmd(0x0017, null, 0x0003, 0x0017, null, 0x0003), mapOf("OFF" to 0, "ON" to 1, "ADAPTIVE" to 2)), "call_enhancement" to NautilusProp("call_enhancement", NautilusCmd(0x000A, null, 0x0004, 0x000A, null, 0x0004), NautilusCmd(0x000A, null, 0x0003, 0x000A, null, 0x0003), mapOf("DISABLED" to 0, "ENABLED" to 1)), "software_version" to NautilusProp("software_version", NautilusCmd(0x0001, null, 0x0003, 0x0001, null, 0x0003), null, mapOf()), "sound_preset" to NautilusProp("sound_preset", NautilusCmd(0x000A, null, 0x0008, 0x000A, null, 0x0008), NautilusCmd(0x000A, null, 0x0007, 0x000A, null, 0x0007), mapOf("NEUTRAL" to 0, "CLUB" to 1, "MOVIE" to 2, "SPEECH" to 3, "DIRECTOR" to 4)), "anc_level" to NautilusProp("anc_level", NautilusCmd(0x0017, null, 0x0006, 0x0017, null, 0x0006), NautilusCmd(0x0017, null, 0x0005, 0x0017, null, 0x0005), mapOf()), "boost" to NautilusProp("boost", NautilusCmd(0x000A, 0x00FF, 0x0008, 0x000A, 0x00FF, 0x0008), NautilusCmd(0x000A, 0x00FF, 0x0007, 0x000A, 0x00FF, 0x0007), mapOf()), "reverb" to NautilusProp("reverb", NautilusCmd(0x000A, 0x00FF, 0x0004, 0x000A, 0x00FF, 0x0004), NautilusCmd(0x000A, 0x00FF, 0x0003, 0x000A, 0x00FF, 0x0003), mapOf()), "dlc" to NautilusProp("dlc", NautilusCmd(0x000A, 0x00FF, 0x000A, 0x000A, 0x00FF, 0x000A), NautilusCmd(0x000A, 0x00FF, 0x0009, 0x000A, 0x00FF, 0x0009), mapOf()), "spatial" to NautilusProp("spatial", NautilusCmd(0x000A, 0x00FF, 0x0002, 0x000A, 0x00FF, 0x0002), NautilusCmd(0x000A, 0x00FF, 0x0001, 0x000A, 0x00FF, 0x0001), mapOf()))),
    NautilusModel("PXC 550-II", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("PXC 550-II"), mapOf("battery_percent" to NautilusProp("battery_percent", NautilusCmd(0x0012, null, 0x0001, 0x0012, null, 0x0001), null, mapOf("0" to 0, "20" to 1, "40" to 2, "60" to 3, "80" to 4, "100" to 5)), "battery_level" to NautilusProp("battery_level", NautilusCmd(0x0012, null, 0x0001, 0x0012, null, 0x0001), null, mapOf()), "anc_mode" to NautilusProp("anc_mode", NautilusCmd(0x0017, null, 0x0009, 0x0017, null, 0x0009), NautilusCmd(0x0017, null, 0x0008, 0x0017, null, 0x0008), mapOf()), "anc_control" to NautilusProp("anc_control", NautilusCmd(0x0017, null, 0x0010, 0x0017, null, 0x0010), null, mapOf()), "proximity" to NautilusProp("proximity", NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), NautilusCmd(0x0008, 0x00EF, 0x0001, 0x0008, 0x00EF, 0x0001), mapOf("DISABLED" to 0, "ENABLED" to 1, "STATUS" to 2)), "prompt_mode" to NautilusProp("prompt_mode", NautilusCmd(0x0007, null, 0x0005, 0x0007, null, 0x0005), NautilusCmd(0x0007, null, 0x0001, 0x0007, null, 0x0001), mapOf("ALL_DISABLED" to 0, "VOICE_ENABLED" to 1, "TONE_ENABLED" to 2, "TEMPORARY_ALL_DISABLED" to 3)), "prompt_language" to NautilusProp("prompt_language", NautilusCmd(0x0007, null, 0x0003, 0x0007, null, 0x0003), NautilusCmd(0x0007, null, 0x0002, 0x0007, null, 0x0002), mapOf("ENGLISH" to 0, "GERMAN" to 1, "FRENCH" to 2, "SPANISH" to 3, "CHINESE" to 4, "JAPANESE" to 5, "RUSSIAN" to 6, "KOREAN" to 7)), "anc_state" to NautilusProp("anc_state", NautilusCmd(0x0017, null, 0x0004, 0x0017, null, 0x0004), NautilusCmd(0x0017, null, 0x0003, 0x0017, null, 0x0003), mapOf("OFF" to 0, "ON" to 1, "ADAPTIVE" to 2)), "call_enhancement" to NautilusProp("call_enhancement", NautilusCmd(0x000A, null, 0x0004, 0x000A, null, 0x0004), NautilusCmd(0x000A, null, 0x0003, 0x000A, null, 0x0003), mapOf("DISABLED" to 0, "ENABLED" to 1)), "anc_middle" to NautilusProp("anc_middle", NautilusCmd(0x0017, null, 0x0013, 0x0017, null, 0x0013), NautilusCmd(0x0017, null, 0x0012, 0x0017, null, 0x0012), mapOf("ADNC" to 0, "FFDIS" to 1)), "firmware_version" to NautilusProp("firmware_version", NautilusCmd(0x0001, null, 0x0016, 0x0001, null, 0x0016), NautilusCmd(0x0001, null, 0x0017, 0x0001, null, 0x0017), mapOf()), "software_version" to NautilusProp("software_version", NautilusCmd(0x0001, null, 0x0003, 0x0001, null, 0x0003), null, mapOf()), "sound_preset" to NautilusProp("sound_preset", NautilusCmd(0x000A, null, 0x0008, 0x000A, null, 0x0008), NautilusCmd(0x000A, null, 0x0007, 0x000A, null, 0x0007), mapOf("NEUTRAL" to 0, "CLUB" to 1, "MOVIE" to 2, "SPEECH" to 3, "DIRECTOR" to 4)), "anc_level" to NautilusProp("anc_level", NautilusCmd(0x0017, null, 0x0006, 0x0017, null, 0x0006), NautilusCmd(0x0017, null, 0x0005, 0x0017, null, 0x0005), mapOf()), "assistant" to NautilusProp("assistant", NautilusCmd(0x0006, null, 0x0042, 0x0006, null, 0x0042), NautilusCmd(0x0006, null, 0x0041, 0x0006, null, 0x0041), mapOf("STANDARD" to 0, "GOOGLE_BISTO" to 1, "BAIDUS_DUEROS" to 2, "ALEXA" to 3)), "boost" to NautilusProp("boost", NautilusCmd(0x000A, 0x00FF, 0x0008, 0x000A, 0x00FF, 0x0008), NautilusCmd(0x000A, 0x00FF, 0x0007, 0x000A, 0x00FF, 0x0007), mapOf()), "reverb" to NautilusProp("reverb", NautilusCmd(0x000A, 0x00FF, 0x0004, 0x000A, 0x00FF, 0x0004), NautilusCmd(0x000A, 0x00FF, 0x0003, 0x000A, 0x00FF, 0x0003), mapOf()), "dlc" to NautilusProp("dlc", NautilusCmd(0x000A, 0x00FF, 0x000A, 0x000A, 0x00FF, 0x000A), NautilusCmd(0x000A, 0x00FF, 0x0009, 0x000A, 0x00FF, 0x0009), mapOf()), "spatial" to NautilusProp("spatial", NautilusCmd(0x000A, 0x00FF, 0x0002, 0x000A, 0x00FF, 0x0002), NautilusCmd(0x000A, 0x00FF, 0x0001, 0x000A, 0x00FF, 0x0001), mapOf()))),
)

/** Every model in data/sennheiser/devices.json. */
internal val SENNHEISER_MODELS: List<SennheiserModel> = listOf(
    SennheiserModel("Accentum", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("AC1", "AC1 BLACK", "AC1 WHITE", "ACAEBT", "ACAEBT Black", "ACAEBT R", "ACAEBT SE", "ACAEBT White", "ACCENTUM", "VENUS", "VENUS Black", "VENUS White"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "on_head", "auto_call", "comfort_call", "low_latency", "touch_lock", "prompt_mode", "sidetone", "anc_level", "transparency_level", "prompt_language", "physical_state", "sample_rate", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "accentum", "2.12.0", 4, "accentum"), 2, null, null, mapOf("audio-mode-1" to "0.0.0", "audio-mode-2" to "3.16.4"), true, false, false, null),
    SennheiserModel("Accentum Plus", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("ACCENTUM Plus", "ACP1", "ACP1 BLACK", "ACP1 WHITE", "ACPAEBT Black", "ACPAEBT White", "APHRODITE", "APHRODITE Black", "APHRODITE White"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "on_head", "smart_pause", "auto_call", "comfort_call", "low_latency", "touch_lock", "prompt_mode", "sidetone", "anc_level", "transparency_level", "prompt_language", "physical_state", "sample_rate", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "accentum", "2.12.0", 4, "accentum"), 4, "slider", null, mapOf("audio-mode-1" to "0.0.0", "audio-mode-2" to "3.16.4", "sound-personalization-1" to "2.12.0", "sound-personalization-2" to "3.16.4"), true, false, false, null),
    SennheiserModel("Accentum True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("ACCENTUM TW", "ATW1", "ATW1 Black", "ATW1 Blue", "ATW1 SE", "ATW1 White", "Accentum TW"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "low_latency", "touch_lock", "eco_mode", "battery_protection", "prompt_mode", "sidetone", "bt_compat", "transparency_level", "prompt_language", "physical_state", "sample_rate", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "accentum_tw", "2.10.5", 4, "mtw3"), 2, "levels", listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("anc", listOf(), null), SennheiserTouchAction("transparent_hearing", listOf(), null), SennheiserTouchAction("toggle_lock", listOf("triple", "long_press"), null)), mapOf("audio-mode-1" to "0.0.0", "audio-mode-2" to "5.0.26", "find-device-1" to "5.8.17", "auracast-1" to "5.13.1", "reboot" to "0.0.0"), true, true, false, null),
    SennheiserModel("CX 200 True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("CX 200BT TW", "CX True Wireless", "CX200TW1", "CX200TW1 Black", "CX200TW1 White"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "touch_lock", "prompt_mode", "sidetone", "prompt_language", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(false, null, null, 4, "default3"), 2, null, listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null)), mapOf("audio-mode-1" to "0.0.0"), true, false, false, SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "63331338-23C1-11E5-B696-FEFF819CDC9F", "63331339-23C1-11E5-B696-FEFF819CDC9F", "6333133A-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    SennheiserModel("CX Sport True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("CX200TW1 S", "CX200TW1 S Black", "Sport True Wireless"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "touch_lock", "prompt_mode", "sidetone", "prompt_language", "open_eartip", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(false, null, null, 0, "default3"), 2, null, listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("toggle_open_ear_tip", listOf(), "2.9.5"), SennheiserTouchAction("toggle_lock", listOf("triple"), "2.9.5")), mapOf("audio-mode-1" to "0.0.0"), true, false, false, SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "63331338-23C1-11E5-B696-FEFF819CDC9F", "63331339-23C1-11E5-B696-FEFF819CDC9F", "6333133A-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    SennheiserModel("CX Plus True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("CX 400BT TW2", "CX 400iiBT TW", "CX Plus SE True Wireless", "CX Plus True Wireless", "CX400TW2", "CXPLUSTW1 Black", "CXPLUSTW1 SE", "CXPLUSTW1 White"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "touch_lock", "prompt_mode", "sidetone", "transparency_level", "prompt_language", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(false, null, null, 4, "default3"), 2, null, listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("anc", listOf(), null), SennheiserTouchAction("transparent_hearing", listOf(), null)), mapOf("audio-mode-1" to "0.0.0"), true, false, false, SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "6333133B-23C1-11E5-B696-FEFF819CDC9F", "6333133C-23C1-11E5-B696-FEFF819CDC9F", "6333133D-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    SennheiserModel("CX 500BT True Wireless", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("CX 500BT", "CX500BT1", "CX500BT1 Grey"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "touch_lock", "prompt_mode", "sidetone", "transparency_level", "prompt_language", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(false, null, null, 4, "default3"), 2, null, listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("anc", listOf(), null), SennheiserTouchAction("transparent_hearing", listOf(), null)), mapOf("audio-mode-1" to "0.0.0"), true, false, false, SennheiserBle("0000FDCE-0000-1000-8000-00805F9B34FB", "6333133B-23C1-11E5-B696-FEFF819CDC9F", "6333133C-23C1-11E5-B696-FEFF819CDC9F", "6333133D-23C1-11E5-B696-FEFF819CDC9F", "63331379-23C1-11E5-B696-FEFF819CDC9F")),
    SennheiserModel("Momentum 4 Wireless", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("M4AEBT", "M4AEBT Black", "M4AEBT Denim", "M4AEBT Graphite", "M4AEBT JD", "M4AEBT Olive", "M4AEBT PRIDE", "M4AEBT SE", "M4AEBT White", "MARS", "MARS Black", "MARS White", "MOMENTUM 4", "Mars"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "on_head", "smart_pause", "auto_call", "comfort_call", "low_latency", "touch_lock", "prompt_mode", "sidetone", "bt_compat", "anc_level", "transparency_level", "prompt_language", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "momentum4", "2.12.0", 2, "momentum4"), 4, "slider", null, mapOf("audio-mode-1" to "0.0.0", "sound-personalization-1" to "2.12.0"), true, false, false, null),
    SennheiserModel("Momentum Sport", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM SPORT", "MOMENTUM SPORT1", "MOMENTUM Sport", "MSPORT1", "MSPORT1 Black", "MSPORT1 Graphite", "MSPORT1 Olive", "Magnum", "Magnum Black", "Magnum Graphite", "Magnum Olive"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "low_latency", "touch_lock", "eco_mode", "battery_protection", "prompt_mode", "sidetone", "bt_compat", "anc_level", "transparency_level", "prompt_language", "tap_sensitivity", "physical_state", "sample_rate", "touch_area", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "momentum_sport", "0.0.0", 4, "momentum_sport"), 2, "levels", listOf(SennheiserTouchAction("none", listOf("double", "triple"), null), SennheiserTouchAction("play_pause", listOf("double", "triple"), null), SennheiserTouchAction("previous_song", listOf("double", "triple"), null), SennheiserTouchAction("next_song", listOf("double", "triple"), null), SennheiserTouchAction("anc_th_toggle", listOf("double", "triple"), null), SennheiserTouchAction("toggle_lock", listOf("double", "triple"), null), SennheiserTouchAction("toggle_bass_boost", listOf("double", "triple"), "3.17.3"), SennheiserTouchAction("sound_mode_toggle", listOf("double", "triple"), "3.17.3"), SennheiserTouchAction("voice_assistant", listOf("double", "triple"), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null)), mapOf("audio-mode-1" to "0.0.0", "audio-mode-2" to "3.16.4", "find-device-1" to "3.18.30", "reboot" to "0.0.0"), true, true, true, null),
    SennheiserModel("Momentum True Wireless 3", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM TW 3", "MTW3", "MTW3 Black", "MTW3 Graphite", "MTW3 White"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "low_latency", "touch_lock", "prompt_mode", "bt_compat", "transparency_level", "prompt_language", "physical_state", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(false, "mtw3", "2.10.5", 4, "mtw3"), null, "levels", listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("anc", listOf(), null), SennheiserTouchAction("transparent_hearing", listOf(), null)), mapOf("audio-mode-1" to "0.0.0", "sound-personalization-1" to "2.12.0"), true, true, false, null),
    SennheiserModel("Momentum True Wireless 4", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM TW 4", "MTW4", "MTW4 Black", "MTW4 Black Copper", "MTW4 Black Graphite", "MTW4 Copper", "MTW4 Denim", "MTW4 Graphite", "MTW4 JD", "MTW4 Silver", "MTW4 White", "MTW4 White Silver"), setOf("battery_percent", "battery_charging", "codec", "firmware_version", "model_id", "anc_status", "anc_mode", "transparency_status", "transparency_pause", "smart_pause", "auto_call", "low_latency", "touch_lock", "eco_mode", "battery_protection", "prompt_mode", "sidetone", "bt_compat", "transparency_level", "prompt_language", "lossless", "physical_state", "sample_rate", "auto_off", "auto_off", "mmi_is_default", "mmi_default", "mmi", "mmi"), SennheiserModelEq(true, "mtw4", "0.0.0", 4, "mtw3"), 2, "levels", listOf(SennheiserTouchAction("none", listOf(), null), SennheiserTouchAction("play_pause", listOf("single", "double", "triple"), null), SennheiserTouchAction("next_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("previous_song", listOf("single", "double", "triple"), null), SennheiserTouchAction("voice_assistant", listOf(), null), SennheiserTouchAction("volume_up", listOf("long_press"), null), SennheiserTouchAction("volume_down", listOf("long_press"), null), SennheiserTouchAction("anc", listOf(), null), SennheiserTouchAction("transparent_hearing", listOf(), null), SennheiserTouchAction("toggle_lock", listOf("triple", "long_press"), null)), mapOf("audio-mode-1" to "0.0.0", "audio-mode-2" to "5.0.0", "sound-personalization-1" to "0.0.0", "sound-personalization-2" to "5.0.0", "find-device-1" to "5.8.17", "auracast-1" to "5.13.1", "reboot" to "0.0.0"), true, true, false, null),
    SennheiserModel("Momentum 5 Wireless", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("M5AEBT", "MOMENTUM 5"), null, SennheiserModelEq(true, null, null, 0, "none"), null, "slider", null, mapOf(), false, false, false, null),
    SennheiserModel("Momentum True Wireless 5", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("MOMENTUM TW 5", "MTW5", "PHOBOS", "Phobos", "phobos"), null, SennheiserModelEq(true, null, null, 0, "none"), null, null, null, mapOf(), false, false, false, null),
    SennheiserModel("HDB 630", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HDB 630", "HDBT"), null, null, null, null, null, mapOf(), false, false, false, null),
    SennheiserModel("HDR 275 / 255", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("HDR 275", "HDR275", "HDR275 Black", "Venus TVL", "VENUS TVL"), null, null, null, null, null, mapOf(), false, false, false, null),
)
