// Generated from data/samsung by the generateSamsungTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.samsung

/** Samsung message numbers (data/samsung/messages.json), from GalaxyBudsClient. */
public object SamsungMessage {
    /** Extra clear call sound. Payload: 1 on, 0 off. */
    public const val EXTRA_CLEAR_SOUND_CALL: Int = 72
    /** Acknowledges a setting: the message id, then the value as set (for the seamless connection and call path messages, inverted as sent). */
    public const val UNIVERSAL_ACK: Int = 66
    /** Factory reset. */
    public const val RESET: Int = 80
    /** A result: the message id, a result code, sometimes one more byte. */
    public const val RESP: Int = 81
    public const val REBOOT: Int = 82
    public const val POWEROFF: Int = 83
    /** Sent unasked: batteries, whether both earbuds are linked, where each is; the layout depends on the model (docs/samsung/PROTOCOL.md section 5). */
    public const val STATUS_UPDATED: Int = 96
    /** Sent unasked on connecting and after changes: every setting, laid out by model and revision (docs/samsung/PROTOCOL.md section 5). */
    public const val EXTENDED_STATUS_UPDATED: Int = 97
    /** No payload to ask; the reply holds each earbud's hardware and software version. The Buds3 and later do not answer. */
    public const val VERSION_INFO: Int = 99
    /** No payload to ask; the reply holds the preset count, the band count, every preset's bands but the flat one, then the custom bands. */
    public const val CUSTOM_EQUALIZE_RECV: Int = 105
    /** Switch calls to the earbuds when they go in. Payload: 0 on, 1 off. */
    public const val SET_CALL_PATH_CONTROL: Int = 110
    /** Noise controls with one earbud in. Payload: 1 on, 0 off. */
    public const val SET_ANC_WITH_ONE_EARBUD: Int = 111
    /** The noise control mode after a change by touch: 0 off, 1 noise cancelling, 2 ambient sound, 3 adaptive; sometimes the wearing state after it. */
    public const val NOISE_CONTROLS_UPDATE: Int = 119
    /** Payload: the noise control mode, as in 119. */
    public const val NOISE_CONTROLS: Int = 120
    /** Which modes touch and hold switches between, per side (docs/samsung/PROTOCOL.md section 7). On the Buds4 family (Samsung's plugin): left, then right, each 1 ambient + 2 adaptive + 4 off + 8 noise cancelling. */
    public const val SET_TOUCH_AND_HOLD_NOISE_CONTROLS: Int = 121
    /** Voice detect. Payload: 1 on, 0 off. */
    public const val SET_DETECT_CONVERSATIONS: Int = 122
    /** How long voice detect waits after you stop talking. Payload: 0 for 5 s, 1 for 10 s, 2 for 15 s. */
    public const val SET_DETECT_CONVERSATIONS_DURATION: Int = 123
    /** Ambient sound on the Galaxy Buds and Buds+. Payload: 1 on, 0 off. */
    public const val SET_AMBIENT_MODE: Int = 128
    /** Ambient sound after a change by touch: 1 on, 0 off. */
    public const val AMBIENT_MODE_UPDATED: Int = 129
    /** Payload: on, left volume, right volume, tone. On the Buds4 family (Samsung's plugin): on, left, right, conversation boost, noise reduction amplify, its level. */
    public const val CUSTOMIZE_AMBIENT_SOUND: Int = 130
    /** Noise cancelling level on models with two. Payload: 1 high, 0 low. */
    public const val NOISE_REDUCTION_LEVEL: Int = 131
    /** Ambient sound volume step, 0 to the model's highest. */
    public const val AMBIENT_VOLUME: Int = 132
    /** Voice focus on the Galaxy Buds (2019). Payload: 1 on, 0 off. Later models use 133 for another setting. */
    public const val AMBIENT_VOICE_FOCUS: Int = 133
    /** Payload: 0 off, or the preset + 1 (presets: 0 bass boost, 1 soft, 2 dynamic, 3 clear, 4 treble boost; 6 the custom curve). The Galaxy Buds (2019): on, then the preset + 5. */
    public const val EQUALIZER: Int = 134
    /** Sent after the first extended status. Payload: 1, the phone (1 Samsung, 2 other), its Android SDK version. */
    public const val MANAGER_INFO: Int = 136
    /** The custom EQ curve, on models with it: the band count (9), then each band's gain from -10 to 10. It takes effect with equalizer preset 6. */
    public const val CUSTOM_EQUALIZE_SEND: Int = 137
    /** Ambient sound during calls. Payload: 1 on, 0 off. */
    public const val SET_SIDETONE: Int = 139
    /** Left-right balance, 0 to 32; 16 is the middle. */
    public const val SET_HEARING_ENHANCEMENTS: Int = 143
    /** Older models: 1 locks touch, 0 unlocks. Models with per-gesture locks: touch on, single tap, double tap, triple tap, touch and hold, then on some double tap and hold during calls; each 1 on, 0 off. On the Buds4 family (Samsung's plugin): touch on, single, double, triple, hold, double for calls, hold for calls, swipe, 1, 1. */
    public const val LOCK_TOUCHPAD: Int = 144
    /** 1 when touch is locked. */
    public const val TOUCH_UPDATED: Int = 145
    /** What touch and hold does: the left earbud's option byte, then the right's (data/samsung/devices.json touch_hold). On the Buds4 family (Samsung's plugin) two more bytes follow: each side's assistant, 1 Google, 2 another, 0 when the option is not the digital assistant. */
    public const val SET_TOUCHPAD_OPTION: Int = 146
    /** Double tap the earbud's edge for volume. Payload: 1 on, 0 off. */
    public const val OUTSIDE_DOUBLE_TAP: Int = 149
    /** Extra loud ambient sound: one more volume step. Payload: 1 on, 0 off. */
    public const val EXTRA_HIGH_AMBIENT: Int = 150
    /** Wake up the voice assistant by voice. Payload: 1 on, 0 off. */
    public const val SET_VOICE_WAKE_UP: Int = 151
    /** Noise cancelling on the Galaxy Buds Live. Payload: 1 on, 0 off. */
    public const val SET_NOISE_REDUCTION: Int = 152
    /** Noise cancelling on the Galaxy Buds Live after a change by touch: 1 on, 0 off. */
    public const val NOISE_REDUCTION_MODE_UPDATE: Int = 155
    /** Fit test. Payload: 1 starts, 0 stops. */
    public const val CHECK_THE_FIT_OF_EARBUDS: Int = 157
    /** Fit test result, left then right: 0 poor, 1 good, 2 the test failed. */
    public const val CHECK_THE_FIT_OF_EARBUDS_RESULT: Int = 158
    /** Relieve pressure with ambient sound, on the Galaxy Buds Live. Payload: 1 on, 0 off. */
    public const val PASS_THROUGH: Int = 159
    /** The earbuds start to beep. No payload. */
    public const val FIND_MY_EARBUDS_START: Int = 160
    /** No payload. */
    public const val FIND_MY_EARBUDS_STOP: Int = 161
    /** While finding: mute left, mute right; each 1 muted, 0 not. */
    public const val MUTE_EARBUD: Int = 162
    /** Left muted, right muted. */
    public const val MUTE_EARBUD_STATUS_UPDATED: Int = 163
    /** Start beeping, also while the earbuds are worn, on models with that. No payload. */
    public const val FIND_MY_EARBUDS_ON_WEARING_START: Int = 166
    /** Seamless earbud connection. Payload: 0 on, 1 off; on the Buds4 family 1 on, 0 off (Samsung's plugin). */
    public const val SET_SEAMLESS_CONNECTION: Int = 175
    public const val HIDDEN_CMD_MODE: Int = 18
    public const val HIDDEN_CMD_DATA: Int = 19
    public const val SET_DEBUG_MODE: Int = 32
    public const val SELF_TEST: Int = 171
    public const val FOTA_V1_SESSION: Int = 176
    public const val FOTA_V1_CONTROL: Int = 177
    public const val FOTA_V1_DOWNLOAD_DATA: Int = 178
    public const val FOTA_OPEN: Int = 187
    public const val FOTA_CONTROL: Int = 188
    public const val FOTA_DOWNLOAD_DATA: Int = 189
    public const val FOTA_UPDATE: Int = 190
    /** Asks for the serial numbers. PairFree never needs them. */
    public const val DEBUG_SERIAL_NUMBER: Int = 41
    /** No payload to ask; the reply holds each earbud's hardware version (1 byte each), then each earbud's software version as 20 bytes of text, left first, then 2 bytes. The Buds4 family answers it (Samsung's plugin). */
    public const val VERSION_INFO_LONG: Int = 104
    /** Pause media when one earbud is taken out. Payload: 1 on, 0 off (Samsung's plugin). */
    public const val SET_PAUSE_MEDIA_ONE_BUD_REMOVED: Int = 108
    /** Adaptive volume. Payload: 1 on, 0 off (Samsung's plugin). */
    public const val SET_ADAPTIVE_VOLUME: Int = 217
    /** Siren detection. Payload: 1 on, 0 off (Samsung's plugin). */
    public const val SET_SIREN_DETECT: Int = 222
    /** Runs the earbuds' self diagnostics. */
    public const val SELF_DIAGNOSTICS: Int = 234
    /** Buds4 Pro: the adaptive response level, loud noise reduction (1 on), then 0 (Samsung's plugin). */
    public const val ADAPTIVE_RESPONSE_LEVEL: Int = 73
    /** Buds4 family: voice boost, then volume normalisation, 1 on each (Samsung's plugin). */
    public const val SET_BOOST_LOUDNESS: Int = 106
    /** H1: the minutes before it turns itself off, 30, 60 or 120 (Samsung's plugin). */
    public const val AUTO_POWER_OFF_TIMER: Int = 107
    /** 360 audio, then head tracking, 1 on each (Samsung's plugin; GalaxyBudsClient's SpatialSensorManager). */
    public const val SET_SPATIAL_AUDIO: Int = 124
    /** Buds4 family: the neck stretch reminder, 1 on (Samsung's plugin). */
    public const val NECK_STRETCH: Int = 201
    /** Buds4 family: adjust sound to fit, 1 on (Samsung's plugin). */
    public const val ADAPTIVE_EQ_CONTROL: Int = 218
    /** Messages PairFree never sends. */
    public val NEVER_SEND: Set<Int> = setOf(80, 82, 83, 18, 19, 32, 171, 176, 177, 178, 187, 188, 189, 190, 41, 234)
    /** Each message's name in data/samsung/messages.json. */
    public val NAMES: Map<Int, String> = mapOf(72 to "extra_clear_sound_call", 66 to "universal_ack", 80 to "reset", 81 to "resp", 82 to "reboot", 83 to "poweroff", 96 to "status_updated", 97 to "extended_status_updated", 99 to "version_info", 105 to "custom_equalize_recv", 110 to "set_call_path_control", 111 to "set_anc_with_one_earbud", 119 to "noise_controls_update", 120 to "noise_controls", 121 to "set_touch_and_hold_noise_controls", 122 to "set_detect_conversations", 123 to "set_detect_conversations_duration", 128 to "set_ambient_mode", 129 to "ambient_mode_updated", 130 to "customize_ambient_sound", 131 to "noise_reduction_level", 132 to "ambient_volume", 133 to "ambient_voice_focus", 134 to "equalizer", 136 to "manager_info", 137 to "custom_equalize_send", 139 to "set_sidetone", 143 to "set_hearing_enhancements", 144 to "lock_touchpad", 145 to "touch_updated", 146 to "set_touchpad_option", 149 to "outside_double_tap", 150 to "extra_high_ambient", 151 to "set_voice_wake_up", 152 to "set_noise_reduction", 155 to "noise_reduction_mode_update", 157 to "check_the_fit_of_earbuds", 158 to "check_the_fit_of_earbuds_result", 159 to "pass_through", 160 to "find_my_earbuds_start", 161 to "find_my_earbuds_stop", 162 to "mute_earbud", 163 to "mute_earbud_status_updated", 166 to "find_my_earbuds_on_wearing_start", 175 to "set_seamless_connection", 18 to "hidden_cmd_mode", 19 to "hidden_cmd_data", 32 to "set_debug_mode", 171 to "self_test", 176 to "fota_v1_session", 177 to "fota_v1_control", 178 to "fota_v1_download_data", 187 to "fota_open", 188 to "fota_control", 189 to "fota_download_data", 190 to "fota_update", 41 to "debug_serial_number", 104 to "version_info_long", 108 to "set_pause_media_one_bud_removed", 217 to "set_adaptive_volume", 222 to "set_siren_detect", 234 to "self_diagnostics", 73 to "adaptive_response_level", 106 to "set_boost_loudness", 107 to "auto_power_off_timer", 124 to "set_spatial_audio", 201 to "neck_stretch", 218 to "adaptive_eq_control")
}

/** Every model in data/samsung/devices.json, with GalaxyBudsClient's specification of it. */
internal val SAMSUNG_MODELS: List<SamsungModel> = listOf(
    SamsungModel("SM-R170", listOf("Galaxy Buds"), "Buds", 1, "Galaxy Buds (", "00001102-0000-1000-8000-00805f9b34fd", legacy = true, maxAmbientVolume = 4, touchHold = listOf(0 to "voice_assistant", 1 to "quick_ambient_sound", 2 to "volume", 3 to "ambient_sound", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(257 to "default", 14336 to "unknown"), features = mapOf("seamless_connection" to 3, "ambient_voice_focus" to null, "ambient_sound" to null, "legacy_ambient_sound_volume_levels" to null, "build_info" to null, "battery_type" to null, "voltage" to null, "current" to null, "pairing_mode" to null, "ambient_sound_volume" to null, "spp_legacy_message_header" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R175", listOf("Galaxy Buds+"), "BudsPlus", 2, "Galaxy Buds+ (", "00001101-0000-1000-8000-00805f9b34fb", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "ambient_sound", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(258 to "blue", 259 to "pink", 260 to "black", 261 to "white", 262 to "thom_brown", 263 to "red", 264 to "deep_blue", 265 to "olympic", 266 to "purple"), features = mapOf("ambient_sound" to null, "ambient_sidetone" to 8, "ambient_extra_loud" to 9, "seamless_connection" to 11, "firmware_updates" to 8, "gaming_mode" to null, "double_tap_volume" to null, "case_battery" to null, "fragmented_messages" to null, "build_info" to null, "voltage" to null, "call_path_control" to 13, "pairing_mode" to null, "ambient_sound_volume" to null, "device_color" to null, "smart_things_find" to 12, "usage_report" to null, "hidden_at_mode" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R180", listOf("Galaxy Buds Live"), "BudsLive", 3, "Buds Live", "00001101-0000-1000-8000-00805f9b34fb", legacy = false, maxAmbientVolume = 0, touchHold = listOf(1 to "voice_assistant", 2 to "anc", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(278 to "black", 279 to "white", 280 to "bronze", 281 to "red", 282 to "blue", 283 to "thom_brown", 284 to "grey"), features = mapOf("seamless_connection" to 3, "ambient_passthrough" to 5, "anc" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "stereo_pan" to 7, "spatial_sensor" to 9, "bixby_wakeup" to 1, "firmware_updates" to null, "build_info" to null, "voltage" to null, "debug_sku" to null, "call_path_control" to 8, "pairing_mode" to null, "ambient_sound_volume" to null, "device_color" to null, "smart_things_find" to 4, "usage_report" to null, "hidden_at_mode" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R190", listOf("Galaxy Buds Pro"), "BudsPro", 4, "Buds Pro", "00001101-0000-1000-8000-00805f9b34fb", legacy = false, maxAmbientVolume = 3, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(298 to "black", 299 to "silver", 300 to "violet", 301 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to 5, "double_tap_volume" to 7, "firmware_updates" to null, "detect_conversations" to null, "noise_control" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "spatial_sensor" to null, "voltage" to null, "bixby_wakeup" to null, "ambient_sound" to null, "anc" to null, "anc_noise_reduction_levels" to null, "build_info" to null, "ambient_sidetone" to 8, "ambient_customize" to 8, "ambient_customize_legacy" to 8, "debug_sku" to null, "call_path_control" to 10, "noise_control_mode_dual_side" to 8, "pairing_mode" to null, "ambient_sound_volume" to null, "noise_controls_with_one_earbud" to 8, "device_color" to null, "smart_things_find" to null, "usage_report" to null, "hidden_at_mode" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R177", listOf("Galaxy Buds2"), "Buds2", 5, "Buds2", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(313 to "white", 314 to "black", 315 to "yellow", 316 to "green", 317 to "violet", 318 to "thom_brown", 319 to "maison_kitsune", 320 to "absolute_black", 321 to "grey", 14337 to "unknown"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "firmware_updates" to null, "noise_control" to null, "ambient_sound" to null, "anc" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "bixby_wakeup" to null, "gear_fit_test" to null, "double_tap_volume" to 5, "advanced_touch_lock" to 4, "advanced_touch_lock_for_calls" to 7, "noise_controls_with_one_earbud" to 3, "ambient_customize" to 5, "ambient_sidetone" to 6, "fmg_ring_while_wearing" to 9, "debug_sku" to null, "call_path_control" to 7, "charging_state" to 10, "noise_control_mode_dual_side" to 5, "pairing_mode" to null, "ambient_sound_volume" to null, "device_color" to null, "rename" to null, "spatial_sensor" to 10, "smart_things_find" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R510", listOf("Galaxy Buds2 Pro"), "Buds2Pro", 6, "Buds2 Pro", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(325 to "unknown", 326 to "grey", 327 to "white", 328 to "violet"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "double_tap_volume" to null, "firmware_updates" to null, "detect_conversations" to null, "noise_control" to null, "noise_control_mode_dual_side" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "spatial_sensor" to null, "bixby_wakeup" to null, "gear_fit_test" to null, "extra_clear_call_sound" to 13, "ambient_extra_loud" to 13, "ambient_sound" to null, "anc" to null, "ambient_sidetone" to 1, "ambient_customize" to null, "noise_controls_with_one_earbud" to null, "debug_sku" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to 1, "fmg_ring_while_wearing" to 4, "call_path_control" to 1, "charging_state" to 11, "auto_adjust_sound" to 3, "head_tracking" to 8, "cradle_serial_number" to null, "device_color" to null, "rename" to null, "smart_things_find" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R400N", listOf("Galaxy Buds FE"), "BudsFe", 7, "Buds FE", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(330 to "graphite", 331 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "double_tap_volume" to null, "firmware_updates" to null, "noise_control" to null, "gaming_mode" to null, "case_battery" to null, "gear_fit_test" to null, "fragmented_messages" to null, "bixby_wakeup" to null, "ambient_sound" to null, "anc" to null, "anc_noise_reduction_levels" to null, "ambient_sidetone" to null, "ambient_customize" to null, "noise_controls_with_one_earbud" to null, "debug_sku" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "call_path_control" to null, "fmg_ring_while_wearing" to null, "charging_state" to null, "noise_control_mode_dual_side" to null, "device_color" to null, "rename" to null, "smart_things_find" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R410", listOf("Galaxy Buds Core"), "BudsCore", 8, "Buds Core", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(322 to "onyx", 323 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "double_tap_volume" to null, "firmware_updates" to null, "noise_control" to null, "gaming_mode" to null, "case_battery" to null, "gear_fit_test" to null, "fragmented_messages" to null, "bixby_wakeup" to null, "ambient_sound" to null, "anc" to null, "anc_noise_reduction_levels" to null, "ambient_sidetone" to null, "ambient_customize" to null, "noise_controls_with_one_earbud" to null, "debug_sku" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "call_path_control" to null, "fmg_ring_while_wearing" to null, "charging_state" to null, "noise_control_mode_dual_side" to null, "device_color" to null, "rename" to null, "smart_things_find" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R530", listOf("Galaxy Buds3"), "Buds3", 9, "Buds3", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(333 to "silver", 334 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "custom_equalizer" to null, "firmware_updates" to null, "noise_control" to null, "ambient_sound" to null, "anc" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "bixby_wakeup" to null, "gear_fit_test" to null, "double_tap_volume" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "noise_controls_with_one_earbud" to null, "ambient_customize" to null, "ambient_sidetone" to null, "fmg_ring_while_wearing" to null, "debug_sku" to null, "call_path_control" to null, "charging_state" to null, "noise_control_mode_dual_side" to null, "pairing_mode" to null, "ambient_sound_volume" to null, "device_color" to null, "rename" to null, "spatial_sensor" to null, "smart_things_find" to null, "usage_report" to null, "hot_command_language_update" to 2), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R630", listOf("Galaxy Buds3 Pro"), "Buds3Pro", 10, "Buds3 Pro", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(340 to "silver", 341 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "custom_equalizer" to null, "double_tap_volume" to null, "firmware_updates" to null, "detect_conversations" to null, "noise_control" to null, "noise_control_mode_dual_side" to null, "gaming_mode" to null, "case_battery" to null, "fragmented_messages" to null, "spatial_sensor" to null, "bixby_wakeup" to null, "gear_fit_test" to null, "extra_clear_call_sound" to null, "ambient_extra_loud" to null, "ambient_sound" to null, "anc" to null, "ambient_sidetone" to null, "ambient_customize" to null, "noise_controls_with_one_earbud" to null, "debug_sku" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "fmg_ring_while_wearing" to null, "call_path_control" to null, "charging_state" to null, "auto_adjust_sound" to null, "head_tracking" to null, "cradle_serial_number" to null, "device_color" to null, "rename" to null, "smart_things_find" to null, "usage_report" to null, "hot_command_language_update" to 2), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R420", listOf("Galaxy Buds3 FE"), "Buds3Fe", 11, "Buds3 FE", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "voice_assistant", 2 to "noise_control", 3 to "volume", 4 to "spotify", 5 to "custom", 6 to "custom"), colors = mapOf(347 to "silver", 348 to "white"), features = mapOf("seamless_connection" to null, "stereo_pan" to null, "custom_equalizer" to null, "double_tap_volume" to null, "firmware_updates" to null, "noise_control" to null, "gaming_mode" to null, "case_battery" to null, "gear_fit_test" to null, "fragmented_messages" to null, "bixby_wakeup" to null, "ambient_sound" to null, "anc" to null, "anc_noise_reduction_levels" to null, "ambient_sidetone" to null, "ambient_customize" to null, "noise_controls_with_one_earbud" to null, "debug_sku" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "call_path_control" to null, "fmg_ring_while_wearing" to null, "charging_state" to null, "noise_control_mode_dual_side" to null, "device_color" to null, "rename" to null, "smart_things_find" to null, "usage_report" to null), layout = null, matchNames = listOf(), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R540", listOf("Galaxy Buds4"), "Buds4", 12, "Buds4", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 2, touchHold = listOf(1 to "bixby", 2 to "noise_control", 3 to "digital_assistant", 6 to "volume", 5 to "custom"), colors = mapOf(355 to "black", 356 to "white"), features = mapOf("adaptive_eq" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "ambient_sidetone" to null, "ambient_sound" to null, "anc" to null, "bixby_wakeup" to null, "call_path_control" to null, "case_battery" to null, "charging_state" to null, "custom_equalizer" to null, "fmg_ring_while_wearing" to null, "neck_stretch" to null, "noise_control" to null, "noise_control_mode_dual_side" to null, "noise_controls_with_one_earbud" to null, "seamless_connection" to null, "spatial_audio" to null, "stereo_pan" to null, "voice_boost" to null), layout = "buds4", matchNames = listOf("Galaxy Buds4", "Buds4"), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-R640", listOf("Galaxy Buds4 Pro"), "Buds4Pro", 13, "Buds4 Pro", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 4, touchHold = listOf(1 to "bixby", 2 to "noise_control", 3 to "digital_assistant", 6 to "volume", 5 to "custom"), colors = mapOf(359 to "black", 360 to "white", 361 to "apricot"), features = mapOf("adaptive_eq" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "ambient_customize" to null, "ambient_sound" to null, "ambient_sound_volume" to null, "anc" to null, "anc_noise_reduction_levels" to null, "auto_pause" to null, "bixby_wakeup" to null, "call_path_control" to null, "case_battery" to null, "charging_state" to null, "custom_equalizer" to null, "detect_conversations" to null, "fmg_ring_while_wearing" to null, "gear_fit_test" to null, "loud_noise_reduction" to null, "neck_stretch" to null, "noise_control" to null, "noise_control_mode_dual_side" to null, "noise_controls_with_one_earbud" to null, "seamless_connection" to null, "siren_detect" to null, "spatial_audio" to null, "stereo_pan" to null, "voice_boost" to null), layout = "buds4", matchNames = listOf("Galaxy Buds4 Pro", "Buds4 Pro"), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-U600", listOf("Galaxy Buds On"), "BudsOn", 14, "Galaxy Buds On", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 4, touchHold = listOf(1 to "bixby", 2 to "noise_control", 3 to "digital_assistant", 6 to "volume", 5 to "custom"), colors = mapOf(363 to "unknown", 364 to "unknown"), features = mapOf(), layout = "buds4", matchNames = listOf("Galaxy Buds On", "Buds On"), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    SamsungModel("SM-U700", listOf("Samsung H1"), "H1", 15, "Galaxy H1", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 4, touchHold = listOf(1 to "bixby", 2 to "noise_control", 3 to "digital_assistant", 6 to "volume", 5 to "custom"), colors = mapOf(), features = mapOf("advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "ambient_sidetone" to null, "ambient_sound" to null, "ambient_sound_volume" to null, "anc" to null, "anc_noise_reduction_levels" to null, "auto_power_off_timer" to null, "bixby_wakeup" to null, "charging_state" to null, "custom_equalizer" to null, "fmg_ring_while_wearing" to null, "noise_control" to null, "seamless_connection" to null, "spatial_audio" to null, "stereo_pan" to null, "voice_boost" to null), layout = "buds4", matchNames = listOf("Galaxy H1", "Samsung H1"), form = io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    SamsungModel("SM-R545", listOf("Samsung T1"), "T1", 16, "Galaxy T1", "2e73a4ad-332d-41fc-90e2-16bef06523f2", legacy = false, maxAmbientVolume = 4, touchHold = listOf(1 to "bixby", 2 to "noise_control", 3 to "digital_assistant", 6 to "volume", 5 to "custom"), colors = mapOf(), features = mapOf("adaptive_volume" to null, "advanced_touch_lock" to null, "advanced_touch_lock_for_calls" to null, "ambient_sidetone" to null, "ambient_sound" to null, "ambient_sound_volume" to null, "anc" to null, "anc_noise_reduction_levels" to null, "bixby_wakeup" to null, "case_battery" to null, "charging_state" to null, "custom_equalizer" to null, "fmg_ring_while_wearing" to null, "gear_fit_test" to null, "noise_control" to null, "seamless_connection" to null, "siren_detect" to null, "stereo_pan" to null), layout = "buds4", matchNames = listOf("Galaxy T1", "Samsung T1"), form = io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
)
