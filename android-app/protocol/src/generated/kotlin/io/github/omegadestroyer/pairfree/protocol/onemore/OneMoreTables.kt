// Generated from data/1more by the generateOneMoreTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.onemore

/** The frame's constants (data/1more/commands.json, frame). */
public object OneMoreWire {
    /** The serial service 1MORE's app opens: the standard serial port. */
    public const val SERVICE_UUID: String = "00001101-0000-1000-8000-00805F9B34FB"
    /** The first two bytes of a frame from the phone ... */
    public const val SENT: Int = 0x1101
    /** ... and of one from the earbuds. */
    public const val REPLY: Int = 0x0100
    public const val HEADER: Int = 9
}

/** 1MORE's commands (data/1more/commands.json), by the names 1MORE's app gives them. */
public object OneMoreCommand {
    public const val GET_MUSIC_STATUS: Int = 0x0038
    public const val GET_MUSIC_LIST: Int = 0x0039
    public const val PLAY_CONTROL: Int = 0x003A
    public const val SET_EQ_MODE: Int = 0x003B
    public const val GET_EQ_MODE: Int = 0x003C
    public const val DELETE_MUSIC: Int = 0x0049
    public const val SET_VOLUME: Int = 0x004C
    public const val HANDSHAKE: Int = 0x004D
    public const val GET_BINAURAL_INFO: Int = 0x004E
    public const val GET_AI_LICENSE: Int = 0x004F
    public const val SET_EQ_PARAMETERS: Int = 0x0053
    public const val GET_EQ_PARAMETERS: Int = 0x0054
    public const val FIND_DEVICE: Int = 0x005A
    public const val FIND_DEVICE_SUPPORT: Int = 0x005B
    public const val SET_LISTEN_MODE: Int = 0x005E
    public const val GET_LISTEN_MODE: Int = 0x005F
    public const val SET_AUTOPLAY: Int = 0x0062
    public const val GET_AUTOPLAY: Int = 0x0063
    public const val SET_DOUBLE_CLICK: Int = 0x0064
    public const val GET_DOUBLE_CLICK: Int = 0x0065
    public const val SET_TRIPLE_CLICK: Int = 0x0066
    public const val GET_TRIPLE_CLICK: Int = 0x0067
    public const val SET_PLAY_TIME: Int = 0x0068
    public const val SET_PRESET_SOUND: Int = 0x0069
    public const val GET_PRESET_SOUND: Int = 0x006A
    public const val SET_CONNECTION_MODE: Int = 0x006B
    public const val GET_CONNECTION_MODE: Int = 0x006C
    public const val SET_LONG_TOUCH: Int = 0x006D
    public const val GET_LONG_TOUCH: Int = 0x006E
    public const val SET_SLEEP_DETECTION: Int = 0x006F
    public const val GET_SLEEP_DETECTION: Int = 0x0070
    public const val TRANSFER_START: Int = 0x0071
    public const val TRANSFER_DATA: Int = 0x0072
    public const val TRANSFER_END: Int = 0x0073
    public const val SET_TOUCH_DISABLE: Int = 0x0074
    public const val GET_TOUCH_DISABLE: Int = 0x0075
    public const val SET_DUAL_DEVICE: Int = 0x0076
    public const val GET_DUAL_DEVICE: Int = 0x0077
    public const val SET_HOT_WORD: Int = 0x0080
    public const val GET_HOT_WORD: Int = 0x0081
    public const val SET_SPATIAL_AUDIO: Int = 0x0082
    public const val GET_SPATIAL_AUDIO: Int = 0x0083
    public const val SET_CUSTOM: Int = 0x0084
    public const val GET_ALL_CUSTOM: Int = 0x0087
    public const val GET_LIGHT_MODE: Int = 0x008A
    public const val SET_LIGHT_MODE: Int = 0x008B
    public const val GET_LIGHT_COLOR: Int = 0x008C
    public const val SET_LIGHT_COLOR: Int = 0x008D
    public const val SET_EAR_RETURN: Int = 0x0090
    public const val GET_EAR_RETURN: Int = 0x0091
    public const val SET_EAR_RETURN_DEPTH: Int = 0x0092
    public const val GET_EAR_RETURN_DEPTH: Int = 0x0093
    public const val SET_MAX_SOUND_LIMIT: Int = 0x0094
    public const val GET_MAX_SOUND_LIMIT: Int = 0x0095
    public const val SET_VOCAL_ENHANCEMENT: Int = 0x0096
    public const val GET_VOCAL_ENHANCEMENT: Int = 0x0097
    /** The handshake, the AI licence read, and deleting or uploading music: never sent. */
    public val NEVER_SEND: Set<Int> = setOf(0x0049, 0x004F, 0x0071, 0x0072, 0x0073)
    public val NAMES: Map<Int, String> = mapOf(0x0038 to "GET_MUSIC_STATUS", 0x0039 to "GET_MUSIC_LIST", 0x003A to "PLAY_CONTROL", 0x003B to "SET_EQ_MODE", 0x003C to "GET_EQ_MODE", 0x0049 to "DELETE_MUSIC", 0x004C to "SET_VOLUME", 0x004D to "HANDSHAKE", 0x004E to "GET_BINAURAL_INFO", 0x004F to "GET_AI_LICENSE", 0x0053 to "SET_EQ_PARAMETERS", 0x0054 to "GET_EQ_PARAMETERS", 0x005A to "FIND_DEVICE", 0x005B to "FIND_DEVICE_SUPPORT", 0x005E to "SET_LISTEN_MODE", 0x005F to "GET_LISTEN_MODE", 0x0062 to "SET_AUTOPLAY", 0x0063 to "GET_AUTOPLAY", 0x0064 to "SET_DOUBLE_CLICK", 0x0065 to "GET_DOUBLE_CLICK", 0x0066 to "SET_TRIPLE_CLICK", 0x0067 to "GET_TRIPLE_CLICK", 0x0068 to "SET_PLAY_TIME", 0x0069 to "SET_PRESET_SOUND", 0x006A to "GET_PRESET_SOUND", 0x006B to "SET_CONNECTION_MODE", 0x006C to "GET_CONNECTION_MODE", 0x006D to "SET_LONG_TOUCH", 0x006E to "GET_LONG_TOUCH", 0x006F to "SET_SLEEP_DETECTION", 0x0070 to "GET_SLEEP_DETECTION", 0x0071 to "TRANSFER_START", 0x0072 to "TRANSFER_DATA", 0x0073 to "TRANSFER_END", 0x0074 to "SET_TOUCH_DISABLE", 0x0075 to "GET_TOUCH_DISABLE", 0x0076 to "SET_DUAL_DEVICE", 0x0077 to "GET_DUAL_DEVICE", 0x0080 to "SET_HOT_WORD", 0x0081 to "GET_HOT_WORD", 0x0082 to "SET_SPATIAL_AUDIO", 0x0083 to "GET_SPATIAL_AUDIO", 0x0084 to "SET_CUSTOM", 0x0087 to "GET_ALL_CUSTOM", 0x008A to "GET_LIGHT_MODE", 0x008B to "SET_LIGHT_MODE", 0x008C to "GET_LIGHT_COLOR", 0x008D to "SET_LIGHT_COLOR", 0x0090 to "SET_EAR_RETURN", 0x0091 to "GET_EAR_RETURN", 0x0092 to "SET_EAR_RETURN_DEPTH", 0x0093 to "GET_EAR_RETURN_DEPTH", 0x0094 to "SET_MAX_SOUND_LIMIT", 0x0095 to "GET_MAX_SOUND_LIMIT", 0x0096 to "SET_VOCAL_ENHANCEMENT", 0x0097 to "GET_VOCAL_ENHANCEMENT")
}

/** The preset sounds by the byte 1MORE's app sends for each (data/1more/commands.json, values.preset_sound). */
public val ONEMORE_PRESET_SOUNDS: Map<Int, String> = mapOf(0 to "studio", 1 to "bass_reducer", 2 to "bass_booster", 3 to "acoustic", 4 to "classical", 5 to "podcast", 6 to "deep", 7 to "electronic", 8 to "hiphop", 9 to "lounge", 10 to "pop", 11 to "loud", 12 to "custom", 13 to "thx")

/** The older preset sounds, sent as their index (data/1more/commands.json, values.preset_sound_classic). */
public val ONEMORE_PRESET_SOUNDS_CLASSIC: Map<Int, String> = mapOf(0 to "default", 1 to "bass_reducer_1", 2 to "bass_reducer_2", 3 to "bass_booster_1", 4 to "bass_booster_2", 5 to "acoustic_1", 6 to "acoustic_2", 7 to "classical_1", 8 to "classical_2", 9 to "podcast", 10 to "vocal_booster", 11 to "deep_1", 12 to "deep_2", 13 to "electronic_1", 14 to "electronic_2", 15 to "hiphop_1", 16 to "hiphop_2", 17 to "lounge_1", 18 to "lounge_2", 19 to "pop_1", 20 to "pop_2", 21 to "loud")

/** Every model in data/1more/devices.json. */
internal val ONEMORE_MODELS: List<OneMoreModel> = listOf(
    OneMoreModel(
        "1MORE Aero", "ES903", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "adaptive", "strong", "mild", "wind", "transparent", "pass_through"), connection = listOf(),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = true,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE AERO Q32", "AERO Q32", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE ColorBuds 2", "ES602", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf(),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("preset"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = true, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("default", "bass_reducer_1", "bass_reducer_2", "bass_booster_1", "bass_booster_2", "acoustic_1", "acoustic_2", "classical_1", "classical_2", "podcast", "vocal_booster", "deep_1", "deep_2", "electronic_1", "electronic_2", "hiphop_1", "hiphop_2", "lounge_1", "lounge_2", "pop_1", "pop_2", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE ComfoBuds 2", "ES303", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("preset", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE ComfoBuds Mini", "ES603", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "mild", "wind", "transparent"), connection = listOf(),
        autoplay = true, spatialAudio = false, sleepDetection = true, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = true, voiceEnhancement = false,
        eqClassic = false, aliases = listOf("1MORE ComfoBuds Mi"), touchLock = true, longTouch = listOf(),
        eqPresets = listOf(), eqBands = null,
    ),
    OneMoreModel(
        "1MORE ComfoBuds Pro", "ES901", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "mild", "wind", "transparent"), connection = listOf(),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("preset"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = true, aliases = listOf(), touchLock = false, longTouch = listOf("strong", "mild", "wind"),
        eqPresets = listOf("default", "bass_reducer_1", "bass_reducer_2", "bass_booster_1", "bass_booster_2", "acoustic_1", "acoustic_2", "classical_1", "classical_2", "podcast", "vocal_booster", "deep_1", "deep_2", "electronic_1", "electronic_2", "hiphop_1", "hiphop_2", "lounge_1", "lounge_2", "pop_1", "pop_2", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE EVO", "EH902", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "adaptive", "strong", "mild", "wind", "transparent", "pass_through", "voice_enhancement"), connection = listOf("ldac"),
        autoplay = true, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = true,
        touch = "both", touchAssistant = true, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE Fit", "EF906", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE Fit SE", "EF606", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf(), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE G50", "G50", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE HQ20", "HQ20", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = true, volumeLimit = true, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE HQ31", "HQ31", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(68, 288, 682, 1600, 2000, 3560, 4800, 7192, 9300, 13236), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1500, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE HQ36", "HQ36", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = OneMoreEqBands(listOf(74, 200, 800, 1200, 2000, 3200, 4800, 6700, 11000, 13500), listOf(80, 200, 110, 70, 90, 80, 150, 100, 200, 200), 1500, listOf(450, -800, 250, 0, 0, 300, 0, 0, 150, 0), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE HQ51", "HQ51", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(68, 282, 682, 1234, 2013, 3080, 4800, 6794, 9815, 13236), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1500, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE HQ60", "HQ60", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "luca", "bass_reducer", "bass_booster", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(76, 260, 680, 1200, 2200, 3200, 4800, 7300, 10000, 13000), listOf(130, 80, 90, 100, 120, 220, 120, 160, 200, 200), 1500, emptyList(), wholeDb = true),
    ),
    OneMoreModel(
        "1MORE NANO", "S200", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = true, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE PistonBuds Pro", "EC302", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "wind", "transparent"), connection = listOf("game"),
        autoplay = true, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("preset", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE PistonBuds PRO Q30", "EC305", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "adaptive", "strong", "mild", "wind", "transparent"), connection = listOf("game"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = true, voiceEnhancement = false,
        eqClassic = false, aliases = listOf("1MORE PistonBuds PRO"), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(20, 65, 160, 360, 800, 2800, 4600, 6000, 8500, 16000), listOf(50, 80, 100, 100, 80, 80, 200, 250, 200, 120), 1200, listOf(1100, 700, 100, 300, 650, 1300, 200, -400, 300, 800), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE Q12", "Q12", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = OneMoreEqBands(listOf(95, 200, 300, 650, 1000, 2000, 3200, 4500, 5500, 7500, 9800, 12000), listOf(80, 90, 80, 100, 100, 100, 160, 160, 160, 160, 160, 160), 1500, emptyList(), wholeDb = true),
    ),
    OneMoreModel(
        "1MORE Q21", "Q21", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE Q22", "Q22", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE Q50", "Q50", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "strong", "mild", "wind", "transparent"), connection = listOf("game", "ldac"),
        autoplay = true, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = true, voiceEnhancement = true,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S-31", "S-31", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = false, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S10AI", "S10AI", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S10S", "S10S", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S11", "S11", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S12", "S12", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = false, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S15", "S15", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(69, 282, 682, 1234, 2013, 3107, 4641, 6794, 9815, 14053), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1200, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE S20", "S20", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S20NOVA", "S20NOVA", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S20PRO", "S20PRO", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S20Ultra", "S20Ultra", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S21", "S21", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S21Air", "S21Air", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S22", "S22", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S22Ultra", "S22Ultra", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = true,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S25", "S25", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = false, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S31", "S31", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "each", touchAssistant = false, eq = listOf("preset"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S32", "S32", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = "both", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S51", "S51", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = false, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf("1MORE Fit S51"), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S52", "S52", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = true,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf(),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf(), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S70", "S70", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf("game"),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = false, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "loud", "classical", "pop"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE S90", "S90", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf("off", "adaptive", "strong", "mild", "wind", "transparent", "pass_through", "voice_enhancement"), connection = listOf("game", "ldac"),
        autoplay = true, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = "each", touchAssistant = true, eq = listOf("preset", "style"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = null,
    ),
    OneMoreModel(
        "1MORE SonoFlow", "HC905", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(100, 229, 682, 1232, 2570, 3107, 4641, 6749, 9550, 14500), listOf(80, 80, 80, 90, 140, 140, 150, 180, 110, 60), 1200, listOf(-800, -600, 0, 0, -300, 0, 0, -520, -350, 100), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE SonoFlow QC30", "SonoFlow QC30", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(68, 288, 682, 1600, 2000, 3560, 4800, 7400, 9308, 13236), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1500, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE SonoFlow S", "HC905S", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf("game", "ldac"),
        autoplay = false, spatialAudio = true, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "style", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(68, 288, 682, 1600, 2000, 3560, 4800, 7192, 9300, 13236), listOf(60, 70, 80, 90, 100, 140, 150, 200, 220, 200), 1500, emptyList(), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE SonoFlow SE", "HC306", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, case = false, tuya = false,
        listenModes = listOf("off", "strong", "transparent"), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = true, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf("preset", "custom"),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = false, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf("studio", "bass_reducer", "bass_booster", "acoustic", "classical", "podcast", "deep", "electronic", "hiphop", "lounge", "pop", "loud"), eqBands = OneMoreEqBands(listOf(100, 250, 1000, 1475, 2600, 3700, 5500, 6800, 9550, 13000), listOf(40, 120, 100, 180, 140, 60, 100, 300, 100, 60), 1200, listOf(-800, -300, -100, 700, -300, 1500, -400, 200, -100, 600), wholeDb = false),
    ),
    OneMoreModel(
        "1MORE Z30", "Z30", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, case = true, tuya = false,
        listenModes = listOf(), connection = listOf(),
        autoplay = false, spatialAudio = false, sleepDetection = false, dualDevice = false, hotWord = false,
        touch = null, touchAssistant = false, eq = listOf(),
        earReturn = false, volumeLimit = false, lights = false, sleepMode = true, voiceEnhancement = false,
        eqClassic = false, aliases = listOf(), touchLock = false, longTouch = listOf(),
        eqPresets = listOf(), eqBands = null,
    ),
)
