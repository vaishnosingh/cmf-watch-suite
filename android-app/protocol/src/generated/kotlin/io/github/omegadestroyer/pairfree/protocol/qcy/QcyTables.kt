// Generated from data/qcy by the generateQcyTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.qcy

/** QCY's Bluetooth LE service, its characteristics and the advert's company id (data/qcy/commands.json). */
public object QcyWire {
    public const val SERVICE: String = "0000A001-0000-1000-8000-00805F9B34FB"
    public const val COMPANY: Int = 0x521C
    public const val COMMAND: String = "00001001-0000-1000-8000-00805F9B34FB"
    public const val COMMAND_SHORT: Int = 0x1001
    public const val SETTINGS: String = "00001002-0000-1000-8000-00805F9B34FB"
    public const val SETTINGS_SHORT: Int = 0x1002
    public const val VERSION: String = "00000007-0000-1000-8000-00805F9B34FB"
    public const val VERSION_SHORT: Int = 0x0007
    public const val BATTERY: String = "00000008-0000-1000-8000-00805F9B34FB"
    public const val BATTERY_SHORT: Int = 0x0008
    public const val EQ: String = "0000000B-0000-1000-8000-00805F9B34FB"
    public const val EQ_SHORT: Int = 0x000B
    public const val KEYS: String = "0000000D-0000-1000-8000-00805F9B34FB"
    public const val KEYS_SHORT: Int = 0x000D
}

/** The items QCY's packets carry (data/qcy/commands.json), by their names in QCY's app. */
public object QcyItem {
    public const val RESET_DEFAULT: Int = 0x01
    public const val CLEAR_PAIR: Int = 0x02
    public const val FACTORY_RESET: Int = 0x03
    public const val MUSIC_ACTION: Int = 0x04
    public const val LIGHT: Int = 0x05
    public const val IN_EAR: Int = 0x06
    public const val NOISE_VALUE: Int = 0x07
    public const val VOLUME: Int = 0x08
    public const val GAME_MODE: Int = 0x09
    public const val LISTEN: Int = 0x0A
    public const val NOISE_MODE: Int = 0x0C
    public const val TEST_MODE: Int = 0x0D
    public const val SLEEP_MODE: Int = 0x10
    public const val FIT_TEST: Int = 0x11
    public const val LED_MODE: Int = 0x12
    public const val POWER_MANAGER: Int = 0x14
    public const val BALANCE: Int = 0x16
    public const val ANC_SETTING: Int = 0x17
    public const val PAIR_NAME: Int = 0x18
    public const val VOICE_LANGUAGE: Int = 0x19
    public const val TONE_VOLUME: Int = 0x1D
    public const val TAKE_PHOTO: Int = 0x1E
    public const val STANDBY: Int = 0x1F
    public const val MULTI_EQ: Int = 0x20
    public const val MULTI_EQ_2: Int = 0x22
    public const val LDAC: Int = 0x23
    public const val MULTIPOINT: Int = 0x24
    public const val RESTART: Int = 0x25
    public const val RESET_KEYS: Int = 0x26
    public const val ADAPTIVE_EQ: Int = 0x27
    public const val ANC_RESULT: Int = 0x28
    public const val ANC_WEAR: Int = 0x29
    public const val WIND_DETECTION: Int = 0x2A
    public const val KEY_FUNCTION: Int = 0x2B
    public const val WEARING: Int = 0x2C
    public const val SPATIAL_AUDIO: Int = 0x2D
    public const val MUSIC_MODE: Int = 0x2E
    public const val BATTERY: Int = 0x2F
    public const val VERSION: Int = 0x30
    public const val ENV_ADAPTATION: Int = 0x32
    public const val TWS_ENABLE: Int = 0x34
    public const val LED_SWITCH: Int = 0x35
    public const val LED_EFFECT: Int = 0x36
    public const val PLAY_MODE: Int = 0x37
    public const val FOCUS_MODE: Int = 0x39
    public const val MUSIC_STATE: Int = 0x3A
    public const val MUSIC_INFO: Int = 0x3B
    public const val TONE_PLAY: Int = 0x3D
    public const val SYNC_TIME: Int = 0x3E
    public const val ALARM: Int = 0x3F
    public const val ADAPTIVE_VOLUME: Int = 0x40
    public const val AI: Int = 0x43
    public const val MAX_EQ_COUNT: Int = 0x44
    public const val CUSTOM_EQ_TEST: Int = 0x45
    public const val MULTI_EQ_LEFT: Int = 0x46
    public const val MULTI_EQ_RIGHT: Int = 0x47
    public const val IN_EAR_SENSITIVITY: Int = 0x48
    public const val REQUEST: Int = 0xFE
    /** Resets, pairing, test and firmware traffic, renaming, clock and alarm writes: never sent. */
    public val NEVER_SEND: Set<Int> = setOf(0x01, 0x02, 0x03, 0x0D, 0x18, 0x1E, 0x1F, 0x25, 0x26, 0x34, 0x3E, 0x3F)
    public val NAMES: Map<Int, String> = mapOf(0x01 to "RESET_DEFAULT", 0x02 to "CLEAR_PAIR", 0x03 to "FACTORY_RESET", 0x04 to "MUSIC_ACTION", 0x05 to "LIGHT", 0x06 to "IN_EAR", 0x07 to "NOISE_VALUE", 0x08 to "VOLUME", 0x09 to "GAME_MODE", 0x0A to "LISTEN", 0x0C to "NOISE_MODE", 0x0D to "TEST_MODE", 0x10 to "SLEEP_MODE", 0x11 to "FIT_TEST", 0x12 to "LED_MODE", 0x14 to "POWER_MANAGER", 0x16 to "BALANCE", 0x17 to "ANC_SETTING", 0x18 to "PAIR_NAME", 0x19 to "VOICE_LANGUAGE", 0x1D to "TONE_VOLUME", 0x1E to "TAKE_PHOTO", 0x1F to "STANDBY", 0x20 to "MULTI_EQ", 0x22 to "MULTI_EQ_2", 0x23 to "LDAC", 0x24 to "MULTIPOINT", 0x25 to "RESTART", 0x26 to "RESET_KEYS", 0x27 to "ADAPTIVE_EQ", 0x28 to "ANC_RESULT", 0x29 to "ANC_WEAR", 0x2A to "WIND_DETECTION", 0x2B to "KEY_FUNCTION", 0x2C to "WEARING", 0x2D to "SPATIAL_AUDIO", 0x2E to "MUSIC_MODE", 0x2F to "BATTERY", 0x30 to "VERSION", 0x32 to "ENV_ADAPTATION", 0x34 to "TWS_ENABLE", 0x35 to "LED_SWITCH", 0x36 to "LED_EFFECT", 0x37 to "PLAY_MODE", 0x39 to "FOCUS_MODE", 0x3A to "MUSIC_STATE", 0x3B to "MUSIC_INFO", 0x3D to "TONE_PLAY", 0x3E to "SYNC_TIME", 0x3F to "ALARM", 0x40 to "ADAPTIVE_VOLUME", 0x43 to "AI", 0x44 to "MAX_EQ_COUNT", 0x45 to "CUSTOM_EQ_TEST", 0x46 to "MULTI_EQ_LEFT", 0x47 to "MULTI_EQ_RIGHT", 0x48 to "IN_EAR_SENSITIVITY", 0xFE to "REQUEST")
}

/** The key table's keys and actions (data/qcy/commands.json, keys). */
public object QcyKeys {
    public val KEYS: Map<Int, String> = mapOf(0x01 to "single_left", 0x02 to "single_right", 0x03 to "double_left", 0x04 to "double_right", 0x05 to "triple_left", 0x06 to "triple_right", 0x09 to "hold_left", 0x0A to "hold_right")
    public val ACTIONS: Map<Int, String> = mapOf(0x00 to "none", 0x01 to "play_pause", 0x02 to "previous", 0x03 to "next", 0x04 to "voice_assistant", 0x05 to "volume_up", 0x06 to "volume_down", 0x07 to "game_mode")
}

/** JieLi's RCSP as QCY's JieLi models speak it (data/qcy/commands.json, jieli). */
public object JieliWire {
    public const val SERVICE: String = "0000A002-0000-1000-8000-00805F9B34FB"
    public const val WRITE_SHORT: Int = 0x0001
    public const val NOTIFY_SHORT: Int = 0x0002
    public const val GET_TARGET_INFO: Int = 0x03
    public const val GET_SYS_INFO: Int = 0x07
    public const val SET_SYS_INFO: Int = 0x08
    public const val SYS_INFO_AUTO_UPDATE: Int = 0x09
    public const val FUNCTION: Int = 0x0E
    public const val ADV_SET: Int = 0xC0
    public const val ADV_GET: Int = 0xC1
    public const val ADV_NOTIFY: Int = 0xC2
    public const val ADV_NOTIFY_SETTINGS: Int = 0xC3
    public const val ADV_REQUEST_OPERATION: Int = 0xC4
    public const val ADV_SYSTEM_OPERATION: Int = 0xC5
    public const val SETTINGS_MTU: Int = 0xD1
    public const val REBOOT: Int = 0xE7
    public const val CUSTOM: Int = 0xFF
    /** Opcodes PairFree never sends. */
    public val NEVER_SEND: Set<Int> = setOf(0x0E, 0xC5, 0xE7)
    public const val ADV_BATTERY: Int = 0
    public const val ADV_DEVICE_NAME: Int = 1
    public const val ADV_KEY_SETTINGS: Int = 2
    public const val ADV_LED: Int = 3
    public const val ADV_MIC_CHANNEL: Int = 4
    public const val ADV_WORK_MODE: Int = 5
    public const val ADV_PRODUCT: Int = 6
    public const val ADV_IN_EAR: Int = 8
    public const val ADV_LANGUAGE: Int = 9
    public const val ADV_SLEEP_MODE: Int = 10
    public const val ADV_NOISE_MODE: Int = 11
    public const val ADV_BALANCE: Int = 12
    public const val TARGET_FIRMWARE: Int = 5
    public const val SYS_PUBLIC: Int = 255
    public const val SYS_EQ: Int = 4
}

private object QcyModelGroup0 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        4577, "QCY C1", listOf("QCY-C1", "C1", "QCY C1"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=2.0,3.0,3.0,-10.0,4.0,-4.0,2.0,1.0,-2.0,4.0;Bass=5.0,4.0,3.0,-8.0,3.0,-6.0,2.0,3.0,-6.0,6.0;Rock=5.0,3.0,4.0,-8.0,0.0,-3.0,-1.0,2.0,4.0,3.0;Soft=3.0,2.0,3.0,-8.0,1.0,-4.0,1.0,2.0,-3.0,4.0;Classic=4.0,3.0,4.0,-8.0,-2.0,-1.0,-3.0,5.0,1.0,6.0", "", ""),
    ),
    QcyModel(
        4578, "QCY C2", listOf("QCY-C2", "C2", "QCY C2"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-1.0,2.0,-1.0,-7.0,6.0,2.0,1.0,9.0,-6.0,3.0;Bass=3.0,4.0,2.0,-7.0,3.0,1.0,3.0,6.0,-2.0,2.0;Rock=2.0,3.0,2.0,-9.0,5.0,0.0,2.0,7.0,-1.0,4.0;Soft=-1.0,2.0,1.0,-8.0,4.0,1.0,2.0,7.0,-6.0,4.0;Classic=1.0,3.0,2.0,-8.0,3.0,0.0,3.0,5.0,1.0,3.0", "", ""),
    ),
    QcyModel(
        4579, "QCY Crossky Link2", listOf("QCY Crossky Link2"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(360, 500, 800, 1400, 2000, 2500, 4000, 8000, 12000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-4.0|100/-5.0/1.0/255 150/-12.0/0.7/255 200/2.0/0.7/255 500/1.0/2.0/255 800/-4.0/6.0/255 1400/1.0/4.0/255 2000/2.0/1.5/255 4000/3.0/3.0/255 7000/-4.0/0.7/255 12000/1.0/0.7/255;Pop||-5.0|100/-3.0/1.0/255 120/-12.0/0.7/255 150/-12.0/0.7/255 200/4.0/0.7/255 360/3.0/1.5/255 2500/2.0/3.0/255 4000/3.0/0.7/255;Bass||-5.0|100/-2.0/1.0/255 150/-8.0/0.7/255 200/-2.0/0.7/255 500/0.0/2.0/255 800/-1.0/6.0/255 1400/1.0/4.0/255 2000/1.0/1.5/255 4000/1.0/3.0/255 7000/-4.0/0.7/255 12000/-1.0/0.7/255;Rock||-5.0|120/-12.0/0.7/255 150/-12.0/0.7/255 240/3.0/0.7/255 360/3.0/0.7/255 2500/3.0/3.0/255 4500/3.0/2.0/255 7000/2.0/2.8/255 10000/1.0/0.7/255;Soft||-5.0|100/-6.0/0.7/255 120/-12.0/0.7/255 150/-12.0/0.7/255 200/2.0/0.7/255 500/3.0/0.7/255 1400/1.0/0.7/255 7000/2.0/0.7/255 8000/-1.0/0.7/255;Classic||-5.0|100/-6.0/1.0/255 120/-12.0/0.7/255 150/-12.0/0.7/255 240/3.0/0.7/255 360/3.0/0.7/255 2500/3.0/3.0/255 4500/-4.0/2.0/255 7000/-6.0/0.7/255 12000/-1.0/0.7/255", ""),
    ),
    QcyModel(
        4580, "QCY C1 OPEN", listOf("QCY C1 OPEN"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=2.0,3.0,3.0,-10.0,4.0,-4.0,2.0,1.0,-2.0,4.0;Bass=5.0,4.0,3.0,-8.0,3.0,-6.0,2.0,3.0,-6.0,6.0;Rock=5.0,3.0,4.0,-8.0,0.0,-3.0,-1.0,2.0,4.0,3.0;Soft=3.0,2.0,3.0,-8.0,1.0,-4.0,1.0,2.0,-3.0,4.0;Classic=4.0,3.0,4.0,-8.0,-2.0,-1.0,-3.0,5.0,1.0,6.0", "", ""),
    ),
    QcyModel(
        4581, "QCY C1 CANAL", listOf("QCY C1 CANAL"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-1.0,2.0,-1.0,-7.0,6.0,2.0,1.0,9.0,-6.0,3.0;Bass=3.0,4.0,2.0,-7.0,3.0,1.0,3.0,6.0,-2.0,2.0;Rock=2.0,3.0,2.0,-9.0,5.0,0.0,2.0,7.0,-1.0,4.0;Soft=-1.0,2.0,1.0,-8.0,4.0,1.0,2.0,7.0,-6.0,4.0;Classic=1.0,3.0,2.0,-8.0,3.0,0.0,3.0,5.0,1.0,3.0", "", ""),
    ),
    QcyModel(
        4583, "QCY Era 5", listOf("QCY Era 5"), "0xE0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|-4.0|20/3.5/0.7/2 65/4.11/0.7/2 110/-5.11/1.2/2 205/-9.02/1.0/2 940/3.52/1.2/2 1705/4.45/1.5/2 3657/7.5/0.8/2 7633/-0.28/1.0/2 12347/8.4/0.6/2 424/-4.86/1.5/2;Pop|2|-4.0|21/0.07/0.7/2 62/-0.89/0.7/2 105/-6.4/1.2/2 202/-9.88/1.0/2 940/3.52/1.2/2 1705/4.45/1.5/2 3657/7.5/0.8/2 7633/-0.28/1.0/2 12347/8.4/0.6/2 424/-4.86/1.5/2;Heavy Bass|3|-4.0|20/3.5/0.7/2 65/3.4/0.7/2 135/0.96/1.2/2 208/-4.52/1.0/2 940/3.52/1.2/2 1705/4.45/1.5/2 3730/7.93/0.8/2 6880/-3.0/1.0/2 12656/4.9/0.6/2 404/-2.36/1.5/2;Rock|4|-4.0|20/3.5/0.7/2 65/4.11/0.7/2 124/-2.18/1.2/2 211/-7.02/1.0/2 1027/0.59/1.2/2 1845/1.45/1.5/2 3675/6.21/0.8/2 7373/0.72/1.0/2 12347/7.47/0.6/2 424/-4.86/1.5/2;Soft|5|-4.0|21/0.07/0.7/2 62/-0.89/0.7/2 105/-6.4/1.2/2 202/-9.88/1.0/2 931/4.09/1.2/2 1765/1.66/1.5/2 3712/4.43/0.8/2 7863/-2.57/1.0/2 12470/4.33/0.6/2 424/-4.86/1.5/2;Classic|6|-4.0|20/-0.14/0.7/2 54/0.97/0.7/2 112/-4.04/1.2/2 209/-4.1/1.0/2 998/0.31/1.2/2 1748/2.16/1.5/2 3823/4.79/0.8/2 8060/-1.5/1.0/2 12973/5.47/0.6/2 432/-2.5/1.5/2", ""),
    ),
    QcyModel(
        6513, "QCY ArcBuds Lite", listOf("QCY ArcBuds Lite"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        6514, "QCY AilyBuds Lite", listOf("QCY AilyBuds Lite"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(20, 90, 300, 800, 900, 1500, 3000, 5000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Classic=-3.0,2.0,-11.0,-5.0,-9.0,-4.0,5.0,-5.0,5.0,4.0", "Default||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 200/-5.0/0.8/255 916/-12.0/0.6/255 865/-6.0/0.7/255 2736/6.0/2.5/255 4994/-9.6/2.5/255 8408/1.4/3.0/255;Pop||-5.0|20/-6.0/1.0/255 90/-1.0/0.6/255 300/-3.0/0.8/255 800/-3.0/0.7/255 900/-8.0/0.6/255 3000/5.0/2.5/255 5000/-9.6/2.5/255 8000/1.0/3.0/255;Bass||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 300/-11.0/0.8/255 800/-5.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/2.0/2.0/255 5000/-11.0/2.5/255 8000/-5.0/2.0/255;Rock||-5.0|90/5.0/0.6/255 300/-8.0/0.8/255 800/-6.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/5.0/2.0/255 5000/-7.0/2.5/255 8000/4.0/2.0/255 16000/4.0/3.0/255;Soft||-6.0|20/-3.0/1.0/255 90/2.0/0.7/255 300/-2.0/0.8/255 800/-2.0/0.7/255 900/-8.0/0.6/255 3000/6.0/2.5/255 5000/-4.0/2.5/255 8000/5.0/3.0/255", ""),
    ),
    QcyModel(
        6515, "QCY TWS QT29", listOf("TWS QT29", "QCY TWS QT29"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(20, 90, 300, 800, 900, 1500, 3000, 5000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Classic=-3.0,2.0,-11.0,-5.0,-9.0,-4.0,5.0,-5.0,5.0,4.0", "Default||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 200/-5.0/0.8/255 916/-12.0/0.6/255 865/-6.0/0.7/255 2736/6.0/2.5/255 4994/-9.6/2.5/255 8408/1.4/3.0/255;Pop||-5.0|20/-6.0/1.0/255 90/-1.0/0.6/255 300/-3.0/0.8/255 800/-3.0/0.7/255 900/-8.0/0.6/255 3000/5.0/2.5/255 5000/-9.6/2.5/255 8000/1.0/3.0/255;Bass||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 300/-11.0/0.8/255 800/-5.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/2.0/2.0/255 5000/-11.0/2.5/255 8000/-5.0/2.0/255;Rock||-5.0|90/5.0/0.6/255 300/-8.0/0.8/255 800/-6.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/5.0/2.0/255 5000/-7.0/2.5/255 8000/4.0/2.0/255 16000/4.0/3.0/255;Soft||-6.0|20/-3.0/1.0/255 90/2.0/0.7/255 300/-2.0/0.8/255 800/-2.0/0.7/255 900/-8.0/0.6/255 3000/6.0/2.5/255 5000/-4.0/2.5/255 8000/5.0/3.0/255", ""),
    ),
    QcyModel(
        6516, "QCY TWS QT27", listOf("TWS QT27", "QCY TWS QT27"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        6517, "QCY T29 APP", listOf("QCY T29 APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(20, 90, 300, 800, 900, 1500, 3000, 5000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Classic=-3.0,2.0,-11.0,-5.0,-9.0,-4.0,5.0,-5.0,5.0,4.0", "Default||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 200/-5.0/0.8/255 916/-12.0/0.6/255 865/-6.0/0.7/255 2736/6.0/2.5/255 4994/-9.6/2.5/255 8408/1.4/3.0/255;Pop||-5.0|20/-6.0/1.0/255 90/-1.0/0.6/255 300/-3.0/0.8/255 800/-3.0/0.7/255 900/-8.0/0.6/255 3000/5.0/2.5/255 5000/-9.6/2.5/255 8000/1.0/3.0/255;Bass||-2.2|20/-2.0/1.5/255 90/4.0/0.6/255 300/-11.0/0.8/255 800/-5.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/2.0/2.0/255 5000/-11.0/2.5/255 8000/-5.0/2.0/255;Rock||-5.0|90/5.0/0.6/255 300/-8.0/0.8/255 800/-6.0/0.7/255 900/-11.0/0.6/255 1500/-3.0/1.5/255 3000/5.0/2.0/255 5000/-7.0/2.5/255 8000/4.0/2.0/255 16000/4.0/3.0/255;Soft||-6.0|20/-3.0/1.0/255 90/2.0/0.7/255 300/-2.0/0.8/255 800/-2.0/0.7/255 900/-8.0/0.6/255 3000/6.0/2.5/255 5000/-4.0/2.5/255 8000/5.0/3.0/255", ""),
    ),
    QcyModel(
        6518, "QCY Buds", listOf("QCY Buds"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Heavy Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        6519, "QCY T43 Buds", listOf("QCY T43 Buds"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Heavy Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        6520, "QCY T41 Motif", listOf("QCY T41 Motif"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=0.0,0.0,0.0,-2.0,-8.0,0.0,3.0,4.0,2.0,0.0;Heavy Bass=5.0,6.0,0.0,-2.0,-10.0,-2.0,4.0,2.0,0.0,0.0;Rock=5.0,4.0,0.0,-2.0,-11.0,-2.0,4.0,2.0,6.0,6.0;Soft=-2.0,-3.0,0.0,-2.0,-10.0,0.0,4.0,4.0,2.0,0.0;Classic=4.0,4.0,0.0,-2.0,-6.0,0.0,5.0,4.0,4.0,6.0", "", ""),
    ),
    QcyModel(
        6577, "QCY AilyPodsBuds Lite", listOf("QCY AilyPodsBuds Lite"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        16737, "QCY Crossky Link", listOf("QCY Crossky Link"), "0x60", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        16738, "QCY-T22APP", listOf("QCY-T22APP"), "0x60", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        16753, "QCY H2", listOf("QCY-H2", "H2", "QCY H2"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Bass"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Heavy Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0;Bass=8.0,8.0,8.0,8.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        16754, "QCY H2 Pro", listOf("QCY-H2 Pro", "H2 Pro", "QCY H2 Pro"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic", "Bass"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        16755, "QCY H3", listOf("QCY H3"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|55/2.5/0.4/255 220/-11.0/0.8/255 500/1.0/0.7/255 1800/2.5/1.0/255 2800/3.0/0.8/255 4500/2.0/1.3/255 7500/2.5/1.2/255;Pop||-5.5|55/-3.0/0.4/255 220/-12.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/2.0/1.2/255 2800/3.5/0.8/255 7500/3.0/1.2/255;Heavy Bass||-5.0|55/6.0/0.4/255 220/-9.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/-3.5/0.9/255 2800/0.0/0.7/255 7500/-4.0/0.5/255;Rock||-5.5|55/5.5/0.4/255 220/-10.0/0.7/255 500/0.0/0.7/255 1000/-1.0/1.5/255 1800/1.5/0.7/255 2800/4.0/0.8/255 4500/3.0/0.7/255 7500/3.0/0.7/255;Soft||-5.5|55/-1.0/0.7/255 220/-12.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/2.0/1.2/255 2800/2.0/0.8/255 7500/2.0/1.2/255;Classic||-5.5|55/4.0/0.4/255 220/-5.0/1.5/255 500/1.0/1.5/255 1000/2.0/0.7/255 1800/2.0/1.2/255 2800/2.0/0.8/255 7500/3.0/1.2/255", ""),
    ),
)
}

private object QcyModelGroup1 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        16756, "QCY H2APP PRO HEADSET", listOf("QCY H2APP PRO HEADSET"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic", "Bass"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        16757, "QCY H3 ANC HEADSET", listOf("QCY H3 ANC HEADSET"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|55/2.5/0.4/255 220/-11.0/0.8/255 500/1.0/0.7/255 1800/2.5/1.0/255 2800/3.0/0.8/255 4500/2.0/1.3/255 7500/2.5/1.2/255;Pop||-5.5|55/-3.0/0.4/255 220/-12.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/2.0/1.2/255 2800/3.5/0.8/255 7500/3.0/1.2/255;Heavy Bass||-5.0|55/6.0/0.4/255 220/-9.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/-3.5/0.9/255 2800/0.0/0.7/255 7500/-4.0/0.5/255;Rock||-5.5|55/5.5/0.4/255 220/-10.0/0.7/255 500/0.0/0.7/255 1000/-1.0/1.5/255 1800/1.5/0.7/255 2800/4.0/0.8/255 4500/3.0/0.7/255 7500/3.0/0.7/255;Soft||-5.5|55/-1.0/0.7/255 220/-12.0/1.2/255 500/1.0/1.5/255 1000/-1.0/1.5/255 1800/2.0/1.2/255 2800/2.0/0.8/255 7500/2.0/1.2/255;Classic||-5.5|55/4.0/0.4/255 220/-5.0/1.5/255 500/1.0/1.5/255 1000/2.0/0.7/255 1800/2.0/1.2/255 2800/2.0/0.8/255 7500/3.0/1.2/255", ""),
    ),
    QcyModel(
        16758, "QCY H3 Lite", listOf("QCY H3 Lite"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010000, 0x010000, 0x010000, listOf(), strength = false), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-1.5|30/0.0/0.9/0 53/0.0/0.7/2 200/-5.0/0.8/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/2.0/1.2/2 2299/0.0/0.7/2 3500/2.0/0.8/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Pop||-1.5|30/0.0/0.7/0 55/-3.0/0.6/2 200/-6.0/0.8/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/2.0/1.2/2 2299/0.0/0.7/2 3500/2.0/0.8/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Heavy Bass||-1.5|30/0.0/1.0/0 50/4.0/0.6/2 200/-3.0/0.8/2 240/0.0/0.7/2 600/1.0/0.7/2 1500/0.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 8000/-3.0/0.5/2 22000/0.0/0.7/2;Rock||-1.5|30/0.0/1.0/0 55/4.0/0.7/2 200/-7.0/0.8/2 240/0.0/0.7/2 600/-1.0/0.7/2 1500/4.0/0.8/2 2299/0.0/0.7/2 3500/4.0/0.7/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Soft||-1.5|30/0.0/0.7/0 55/-4.0/0.6/2 200/-6.0/0.7/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/0.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Classic||-1.5|30/0.0/1.0/0 50/3.0/0.6/2 200/-1.0/0.6/2 240/0.0/0.7/2 600/2.0/0.7/2 1500/1.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 8000/-2.0/0.5/2 22000/0.0/0.7/2", ""),
    ),
    QcyModel(
        16759, "QCY H3 Pro", listOf("QCY H3 Pro"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Default|1|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Pop|2|-4.0|30/0.0/0.5/0 45/-8.0/0.5/2 120/-9.0/1.0/2 220/-15.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/1.0/2 7500/-12.0/3.0/2 11000/-2.0/2.5/2;Heavy Bass|3|-4.0|30/0.0/0.8/0 45/3.0/0.7/2 120/-5.0/1.0/2 220/-10.0/0.7/2 900/2.0/1.5/2 1300/-7.0/1.5/2 2800/0.0/1.8/2 6000/-2.0/0.7/2 7500/-15.0/3.0/2 11000/-6.0/1.5/2;Rock|4|-4.0|30/0.0/0.7/0 45/2.0/0.7/2 120/-5.0/1.0/2 220/-12.0/0.7/2 900/-3.0/0.5/2 1300/-7.0/1.8/2 2800/5.0/1.0/2 6000/2.0/1.0/2 7500/-10.0/3.0/2 11000/-2.0/2.5/2;Soft|5|-4.0|30/0.0/0.7/0 45/-5.0/0.5/2 120/-7.0/1.0/2 220/-15.0/0.5/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/1.0/2.0/2 7500/-15.0/2.0/2 11000/-4.0/2.0/2;Classic|6|-4.0|30/0.0/0.7/0 45/1.0/0.7/2 120/-3.0/1.0/2 220/-8.0/0.7/2 900/2.0/1.0/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2", ""),
    ),
    QcyModel(
        16760, "QCY H3", listOf("QCY H3"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|55/2.5/0.4/2 220/-11.0/0.8/2 500/1.0/0.7/2 1800/2.5/1.0/2 2800/3.0/0.8/2 4500/2.0/1.3/2 7500/2.5/1.2/2;Pop||-5.5|55/-3.0/0.4/2 220/-12.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/2.0/1.2/2 2800/3.5/0.8/2 7500/3.0/1.2/2;Heavy Bass||-5.0|55/6.0/0.4/2 220/-9.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/-3.5/0.9/2 2800/0.0/0.7/2 7500/-4.0/0.5/2;Rock||-5.5|55/5.5/0.4/2 220/-10.0/0.7/2 500/0.0/0.7/2 1000/-1.0/1.5/2 1800/1.5/0.7/2 2800/4.0/0.8/2 4500/3.0/0.7/2 7500/3.0/0.7/2;Soft||-5.5|55/-1.0/0.7/2 220/-12.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/2.0/1.2/2 2800/2.0/0.8/2 7500/2.0/1.2/2;Classic||-5.5|55/4.0/0.4/2 220/-5.0/1.5/2 500/1.0/1.5/2 1000/2.0/0.7/2 1800/2.0/1.2/2 2800/2.0/0.8/2 7500/3.0/1.2/2", ""),
    ),
    QcyModel(
        16761, "QCY Era 7", listOf("QCY Era 7"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|80/1.0/0.7/2 200/-12.0/1.0/2 300/-4.5/1.2/2 600/1.0/2.0/2 1200/-6.0/2.0/2 7500/3.0/2.0/3;Pop|2|0.0|80/-6.0/0.6/2 200/-12.0/1.0/2 300/-4.5/1.2/2 600/1.0/2.0/2 1200/-6.0/2.0/2 12000/3.0/1.0/2 20/-5.0/0.6/2;Heavy Bass|3|0.0|80/2.0/0.6/2 200/-6.0/1.0/2 300/-4.5/1.2/2 600/1.0/2.0/2 1200/-6.0/2.0/2 6000/-3.0/1.0/2;Rock|4|0.0|80/2.0/0.6/2 200/-8.0/1.0/2 300/-5.0/1.2/2 600/-2.0/1.0/2 1200/-8.0/1.5/2 12000/3.0/1.0/2;Soft|5|0.0|80/-6.0/0.6/2 200/-12.0/1.0/2 300/-4.5/1.2/2 600/1.0/2.0/2 1200/-6.0/2.0/2 6000/-3.0/1.0/2 20/-5.0/0.6/2 3000/-3.0/0.7/2;Classic|6|-4.0|80/1.0/0.6/2 200/-5.0/1.0/2 300/-3.0/1.2/2 600/2.0/1.0/2 1200/-6.0/2.0/2 4000/3.0/1.5/2", ""),
    ),
    QcyModel(
        16762, "QCY H3 Lite ANC APP", listOf("QCY H3 Lite ANC APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010000, 0x010000, 0x010000, listOf(), strength = false), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-1.5|30/0.0/0.9/0 53/0.0/0.7/2 200/-5.0/0.8/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/2.0/1.2/2 2299/0.0/0.7/2 3500/2.0/0.8/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Pop||-1.5|30/0.0/0.7/0 55/-3.0/0.6/2 200/-6.0/0.8/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/2.0/1.2/2 2299/0.0/0.7/2 3500/2.0/0.8/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Heavy Bass||-1.5|30/0.0/1.0/0 50/4.0/0.6/2 200/-3.0/0.8/2 240/0.0/0.7/2 600/1.0/0.7/2 1500/0.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 8000/-3.0/0.5/2 22000/0.0/0.7/2;Rock||-1.5|30/0.0/1.0/0 55/4.0/0.7/2 200/-7.0/0.8/2 240/0.0/0.7/2 600/-1.0/0.7/2 1500/4.0/0.8/2 2299/0.0/0.7/2 3500/4.0/0.7/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Soft||-1.5|30/0.0/0.7/0 55/-4.0/0.6/2 200/-6.0/0.7/2 240/0.0/0.7/2 600/2.0/1.0/2 1500/0.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 7992/0.0/1.2/2 22000/0.0/0.7/2;Classic||-1.5|30/0.0/1.0/0 50/3.0/0.6/2 200/-1.0/0.6/2 240/0.0/0.7/2 600/2.0/0.7/2 1500/1.0/0.7/2 2299/0.0/0.7/2 3500/0.0/0.7/2 8000/-2.0/0.5/2 22000/0.0/0.7/2", ""),
    ),
    QcyModel(
        16763, "QCY H3 PRO ANC", listOf("QCY H3 PRO ANC"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Default|1|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Pop|2|-4.0|30/0.0/0.5/0 45/-8.0/0.5/2 120/-9.0/1.0/2 220/-15.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/1.0/2 7500/-12.0/3.0/2 11000/-2.0/2.5/2;Heavy Bass|3|-4.0|30/0.0/0.8/0 45/3.0/0.7/2 120/-5.0/1.0/2 220/-10.0/0.7/2 900/2.0/1.5/2 1300/-7.0/1.5/2 2800/0.0/1.8/2 6000/-2.0/0.7/2 7500/-15.0/3.0/2 11000/-6.0/1.5/2;Rock|4|-4.0|30/0.0/0.7/0 45/2.0/0.7/2 120/-5.0/1.0/2 220/-12.0/0.7/2 900/-3.0/0.5/2 1300/-7.0/1.8/2 2800/5.0/1.0/2 6000/2.0/1.0/2 7500/-10.0/3.0/2 11000/-2.0/2.5/2;Soft|5|-4.0|30/0.0/0.7/0 45/-5.0/0.5/2 120/-7.0/1.0/2 220/-15.0/0.5/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/1.0/2.0/2 7500/-15.0/2.0/2 11000/-4.0/2.0/2;Classic|6|-4.0|30/0.0/0.7/0 45/1.0/0.7/2 120/-3.0/1.0/2 220/-8.0/0.7/2 900/2.0/1.0/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2", ""),
    ),
    QcyModel(
        16764, "QCY H3S", listOf("QCY H3S"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x2E, "music_mode", listOf(0x01 to "music", 0x03 to "gaming", 0x04 to "movie"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Default|1|-4.0|30/0.0/0.8/0 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/3.0/1.0/2 5000/-3.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3;Pop|2|-4.0|30/0.0/0.5/0 170/-17.0/0.4/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/4.0/1.0/2 5000/0.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3;Heavy Bass|3|-4.0|70/5.0/0.6/2 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/0.0/1.0/2 5000/-6.0/1.0/2 10000/-6.0/3.0/2 11000/0.0/0.7/2;Rock|4|-4.0|70/3.0/0.5/2 170/-17.0/0.6/2 300/-2.0/2.0/2 700/0.0/1.0/2 1200/-2.5/2.0/2 2800/4.0/1.0/2 5000/0.0/2.0/2 10000/-3.0/3.0/2 11000/2.0/2.0/3;Soft|5|-4.0|30/0.0/0.5/0 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/0.0/1.0/2 5000/-5.0/2.0/2 10000/-6.0/3.0/2 11000/0.0/2.0/2;Classic|6|-4.0|30/0.0/1.0/0 170/-14.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/3.0/1.0/2 5000/-3.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3", ""),
    ),
    QcyModel(
        16765, "QCY H3S EXTREME ANC", listOf("QCY H3S EXTREME ANC"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x2E, "music_mode", listOf(0x01 to "music", 0x03 to "gaming", 0x04 to "movie"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-4.0|30/0.0/0.7/0 45/-3.0/0.7/2 120/-7.0/1.0/2 220/-13.0/0.7/2 900/2.0/1.5/2 1300/-5.0/2.0/2 2800/3.0/1.8/2 6000/2.0/2.0/2 7500/-15.0/3.0/2 11000/-4.0/2.5/2;Default|1|-4.0|30/0.0/0.8/0 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/3.0/1.0/2 5000/-3.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3;Pop|2|-4.0|30/0.0/0.5/0 170/-17.0/0.4/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/4.0/1.0/2 5000/0.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3;Heavy Bass|3|-4.0|70/5.0/0.6/2 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/0.0/1.0/2 5000/-6.0/1.0/2 10000/-6.0/3.0/2 11000/0.0/0.7/2;Rock|4|-4.0|70/3.0/0.5/2 170/-17.0/0.6/2 300/-2.0/2.0/2 700/0.0/1.0/2 1200/-2.5/2.0/2 2800/4.0/1.0/2 5000/0.0/2.0/2 10000/-3.0/3.0/2 11000/2.0/2.0/3;Soft|5|-4.0|30/0.0/0.5/0 170/-17.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/0.0/1.0/2 5000/-5.0/2.0/2 10000/-6.0/3.0/2 11000/0.0/2.0/2;Classic|6|-4.0|30/0.0/1.0/0 170/-14.0/0.6/2 300/-2.0/2.0/2 700/2.0/1.0/2 1200/-2.5/2.0/2 2800/3.0/1.0/2 5000/-3.0/2.0/2 10000/-6.0/3.0/2 11000/2.0/2.0/3", ""),
    ),
    QcyModel(
        16767, "QCY H3 ANC HEADSET", listOf("QCY H3 ANC HEADSET"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|55/2.5/0.4/2 220/-11.0/0.8/2 500/1.0/0.7/2 1800/2.5/1.0/2 2800/3.0/0.8/2 4500/2.0/1.3/2 7500/2.5/1.2/2;Pop||-5.5|55/-3.0/0.4/2 220/-12.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/2.0/1.2/2 2800/3.5/0.8/2 7500/3.0/1.2/2;Heavy Bass||-5.0|55/6.0/0.4/2 220/-9.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/-3.5/0.9/2 2800/0.0/0.7/2 7500/-4.0/0.5/2;Rock||-5.5|55/5.5/0.4/2 220/-10.0/0.7/2 500/0.0/0.7/2 1000/-1.0/1.5/2 1800/1.5/0.7/2 2800/4.0/0.8/2 4500/3.0/0.7/2 7500/3.0/0.7/2;Soft||-5.5|55/-1.0/0.7/2 220/-12.0/1.2/2 500/1.0/1.5/2 1000/-1.0/1.5/2 1800/2.0/1.2/2 2800/2.0/0.8/2 7500/2.0/1.2/2;Classic||-5.5|55/4.0/0.4/2 220/-5.0/1.5/2 500/1.0/1.5/2 1000/2.0/0.7/2 1800/2.0/1.2/2 2800/2.0/0.8/2 7500/3.0/1.2/2", ""),
    ),
    QcyModel(
        16818, "QCY Heroad V200", listOf("QCY Heroad V200"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x2E, "music_mode", listOf(0x01 to "music", 0x03 to "gaming", 0x04 to "movie"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Rock", "Pop", "Classic", "Countryside", "Jazz"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=-2.0,0.0,2.0,4.0,-2.0,-2.0,0.0,0.0,4.0,4.0;Pop=3.0,1.0,0.0,-2.0,-4.0,-4.0,-2.0,0.0,1.0,2.0;Classic=0.0,8.0,8.0,4.0,0.0,0.0,0.0,0.0,2.0,2.0;Countryside=-2.0,0.0,0.0,2.0,2.0,0.0,0.0,0.0,4.0,4.0;Jazz=0.0,0.0,0.0,4.0,4.0,4.0,0.0,2.0,3.0,4.0", "", ""),
    ),
    QcyModel(
        16821, "QCY Heroad VT200", listOf("QCY Heroad VT200"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x2E, "music_mode", listOf(0x01 to "music", 0x03 to "gaming", 0x04 to "movie"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Rock", "Pop", "Classic", "Countryside", "Jazz"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=-2.0,0.0,2.0,4.0,-2.0,-2.0,0.0,0.0,4.0,4.0;Pop=3.0,1.0,0.0,-2.0,-4.0,-4.0,-2.0,0.0,1.0,2.0;Classic=0.0,8.0,8.0,4.0,0.0,0.0,0.0,0.0,2.0,2.0;Countryside=-2.0,0.0,0.0,2.0,2.0,0.0,0.0,0.0,4.0,4.0;Jazz=0.0,0.0,0.0,4.0,4.0,4.0,0.0,2.0,3.0,4.0", "", ""),
    ),
    QcyModel(
        16822, "QCY H2S Lite", listOf("QCY H2S Lite"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|40/1.5/0.7/2 65/4.0/2.0/2 120/7.0/1.2/2 141/2.0/0.7/2 180/-18.0/0.7/2 691/-3.0/0.7/2 3227/5.0/1.2/2 280/4.0/0.7/2 7854/-2.0/0.7/2 16478/-3.0/0.8/3;Pop|2|0.0|40/1.5/0.7/2 64/4.72/2.0/2 120/6.5/1.0/2 141/2.0/0.7/2 150/-16.0/0.8/2 884/-1.0/0.7/2 3227/4.0/0.7/2 359/0.12/0.7/2 7854/3.0/0.7/2 15761/-4.52/0.8/3;Heavy Bass|3|0.0|40/1.5/0.7/2 65/6.0/2.0/2 120/7.0/1.2/2 141/3.0/0.7/2 180/-18.0/0.7/2 691/-3.0/0.7/2 3227/5.0/1.2/2 280/3.0/0.7/2 7854/-2.0/0.7/2 16478/-3.0/0.8/3;Rock|4|0.0|40/1.5/0.7/2 65/5.0/2.0/2 112/7.5/1.2/2 141/2.0/0.7/2 180/-18.0/0.7/2 981/-0.86/0.7/2 3449/5.79/1.2/2 279/2.29/0.7/2 7854/-1.0/0.7/2 16478/-3.0/0.8/3;Soft|5|0.0|40/1.5/0.7/2 65/2.0/2.0/2 120/7.0/1.2/2 141/1.0/0.7/2 180/-18.0/0.7/2 691/-1.5/0.7/2 3227/4.0/1.2/2 280/4.0/0.7/2 7854/-4.5/0.7/2 16478/-4.0/0.8/3;Classic|6|0.0|40/1.5/0.7/2 65/3.0/2.0/2 120/6.0/1.2/2 141/1.5/0.7/2 180/-18.0/0.7/2 1031/-0.5/0.7/2 3227/5.0/1.2/2 280/4.0/0.7/2 7854/0.0/0.7/2 16478/-3.0/0.8/3", ""),
    ),
    QcyModel(
        16823, "QCY HEROAD GT2", listOf("HEROAD GT2", "QCY HEROAD GT2"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        16824, "QCY BARAM", listOf("QCY BARAM"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(),
        touch = null, balance = false, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|40/1.5/0.7/2 65/4.0/2.0/2 120/7.0/1.2/2 141/2.0/0.7/2 180/-18.0/0.7/2 691/-3.0/0.7/2 3227/5.0/1.2/2 280/4.0/0.7/2 7854/-2.0/0.7/2 16478/-3.0/0.8/3;Pop|2|0.0|40/1.5/0.7/2 64/4.72/2.0/2 120/6.5/1.0/2 141/2.0/0.7/2 150/-16.0/0.8/2 884/-1.0/0.7/2 3227/4.0/0.7/2 359/0.12/0.7/2 7854/3.0/0.7/2 15761/-4.52/0.8/3;Heavy Bass|3|0.0|40/1.5/0.7/2 65/6.0/2.0/2 120/7.0/1.2/2 141/3.0/0.7/2 180/-18.0/0.7/2 691/-3.0/0.7/2 3227/5.0/1.2/2 280/3.0/0.7/2 7854/-2.0/0.7/2 16478/-3.0/0.8/3;Rock|4|0.0|40/1.5/0.7/2 65/5.0/2.0/2 112/7.5/1.2/2 141/2.0/0.7/2 180/-18.0/0.7/2 981/-0.86/0.7/2 3449/5.79/1.2/2 279/2.29/0.7/2 7854/-1.0/0.7/2 16478/-3.0/0.8/3;Soft|5|0.0|40/1.5/0.7/2 65/2.0/2.0/2 120/7.0/1.2/2 141/1.0/0.7/2 180/-18.0/0.7/2 691/-1.5/0.7/2 3227/4.0/1.2/2 280/4.0/0.7/2 7854/-4.5/0.7/2 16478/-4.0/0.8/3;Classic|6|0.0|40/1.5/0.7/2 65/3.0/2.0/2 120/6.0/1.2/2 141/1.5/0.7/2 180/-18.0/0.7/2 1031/-0.5/0.7/2 3227/5.0/1.2/2 280/4.0/0.7/2 7854/0.0/0.7/2 16478/-3.0/0.8/3", ""),
    ),
    QcyModel(
        16849, "QCY H4", listOf("QCY H4"), "bes", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("indoor", 0x010300, 0x010302), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010100, 0x010102), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x040100, 0x040100, 0x040100, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-7.0|35/2.0/0.8/255 200/-12.0/1.0/255 2000/3.0/1.5/255 3000/6.0/1.5/255 5000/-10.0/1.5/255;Pop||-7.0|40/-1.0/0.6/255 200/-10.0/1.0/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/-8.0/0.8/255 16000/2.0/3.0/255;Heavy Bass||-7.0|40/6.0/0.6/255 200/-12.0/1.0/255 600/-2.0/0.5/255 2500/3.0/1.0/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Rock||-7.0|30/5.0/0.6/255 200/-8.0/1.0/255 1000/-5.0/0.5/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/1.0/0.8/255;Soft||-7.0|40/-3.0/0.6/255 150/-8.0/1.0/255 1000/-5.0/0.5/255 2500/5.0/0.8/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Classic||-7.0|40/4.0/0.6/255 200/-10.0/1.0/255 600/-5.0/0.5/255 2500/5.0/0.8/255 5000/-6.0/1.5/255 9000/-2.0/0.8/255", ""),
    ),
    QcyModel(
        16850, "QCY H4 ANC HEADSET", listOf("QCY H4 ANC HEADSET"), "bes", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("indoor", 0x010300, 0x010302), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010100, 0x010102), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x040100, 0x040100, 0x040100, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-7.0|35/2.0/0.8/255 200/-12.0/1.0/255 2000/3.0/1.5/255 3000/6.0/1.5/255 5000/-10.0/1.5/255;Pop||-7.0|40/-1.0/0.6/255 200/-10.0/1.0/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/-8.0/0.8/255 16000/2.0/3.0/255;Bass||-7.0|40/6.0/0.6/255 200/-12.0/1.0/255 600/-2.0/0.5/255 2500/3.0/1.0/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Rock||-7.0|30/5.0/0.6/255 200/-8.0/1.0/255 1000/-5.0/0.5/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/1.0/0.8/255;Soft||-7.0|40/-3.0/0.6/255 150/-8.0/1.0/255 1000/-5.0/0.5/255 2500/5.0/0.8/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Classic||-7.0|40/4.0/0.6/255 200/-10.0/1.0/255 600/-5.0/0.5/255 2500/5.0/0.8/255 5000/-6.0/1.5/255 9000/-2.0/0.8/255", ""),
    ),
    QcyModel(
        18289, "QCY DT10", listOf("QCY-DT10", "DT10", "QCY DT10"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010000, 0x010000, 0x010000, listOf(), strength = true), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = true), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(10 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = true,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18290, "QCY T13 ANC", listOf("QCY-T13 ANC", "T13 ANC", "QCY T13 ANC"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x410000, 0x410000, 0x410000, listOf(), strength = true), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = true), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(10 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = true,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
)
}

private object QcyModelGroup2 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        18293, "QCY Crossky GTR", listOf("QCY Crossky GTR"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18294, "QCY T13 ANC2", listOf("QCY T13 ANC2"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010000, 0x010000, 0x010000, listOf(), strength = false), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(10 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = true,
        eq = QcyEqSpec(10, 8, listOf(30, 60, 200, 300, 500, 1800, 2600, 6500, 12000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-4.8|30/-1.5/1.0/255 60/1.0/1.0/255 200/-5.5/1.5/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255 2600/3.7/0.7/255 6500/1.5/0.7/255 12000/2.5/0.7/255;Pop||-4.8|30/-1.5/1.0/255 60/-2.0/0.6/255 200/-8.0/1.0/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255 2600/3.7/0.7/255 6500/1.5/0.7/255 12000/2.5/0.7/255;Heavy Bass||-4.8|60/5.0/0.3/255 200/-4.5/1.5/255 300/-2.0/1.5/255 500/-1.5/1.5/255;Rock||-4.8|60/5.0/0.3/255 200/-6.0/1.0/255 300/-2.0/1.0/255 500/-3.0/0.7/255 2600/4.0/0.6/255 6500/2.4/0.7/255;Soft||-4.8|30/-1.5/1.0/255 200/-5.0/1.5/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255;Classic||-4.8|60/4.0/0.3/255 200/-3.0/1.5/255 300/-2.0/1.0/255 500/-2.0/0.7/255 2600/2.0/0.6/255 6500/1.0/0.7/255", ""),
    ),
    QcyModel(
        18295, "QCY T13 ANC2 APP", listOf("QCY T13 ANC2 APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010000, 0x010000, 0x010000, listOf(), strength = false), QcyNoiseMode("transparency", 0x030000, 0x030000, 0x030000, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(10 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = true,
        eq = QcyEqSpec(10, 8, listOf(30, 60, 200, 300, 500, 1800, 2600, 6500, 12000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-4.8|30/-1.5/1.0/255 60/1.0/1.0/255 200/-5.5/1.5/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255 2600/3.7/0.7/255 6500/1.5/0.7/255 12000/2.5/0.7/255;Pop||-4.8|30/-1.5/1.0/255 60/-2.0/0.6/255 200/-8.0/1.0/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255 2600/3.7/0.7/255 6500/1.5/0.7/255 12000/2.5/0.7/255;Heavy Bass||-4.8|60/5.0/0.3/255 200/-4.5/1.5/255 300/-2.0/1.5/255 500/-1.5/1.5/255;Rock||-4.8|60/5.0/0.3/255 200/-6.0/1.0/255 300/-2.0/1.0/255 500/-3.0/0.7/255 2600/4.0/0.6/255 6500/2.4/0.7/255;Soft||-4.8|30/-1.5/1.0/255 200/-5.0/1.5/255 300/-2.5/1.5/255 500/-1.5/1.5/255 1800/1.0/1.2/255;Classic||-4.8|60/4.0/0.3/255 200/-3.0/1.5/255 300/-2.0/1.0/255 500/-2.0/0.7/255 2600/2.0/0.6/255 6500/1.0/0.7/255", ""),
    ),
    QcyModel(
        18296, "QCY AilyBuds E10", listOf("QCY AilyBuds E10"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|-5.0|30/0.0/0.8/0 75/4.0/0.7/2 190/-8.0/0.9/2 511/-10.0/0.7/2 5500/2.0/2.0/2 3200/5.5/0.9/2 8000/4.0/2.0/3;Pop|2|0.0|50/0.0/0.6/0 100/-8.0/0.5/2 219/-10.0/0.9/2 511/-8.0/0.5/2 1085/-7.2/0.5/2 2643/2.0/0.9/2 5020/0.0/4.0/2 6695/-2.0/3.0/2;Heavy Bass|3|0.0|20/-5.0/1.0/2 115/2.0/0.6/2 219/-6.0/0.9/2 511/-12.0/0.5/2 1085/-9.0/0.5/2 2643/2.0/0.9/2 5020/-5.0/2.0/2 6695/-6.0/3.0/2 8000/-3.0/3.0/3;Rock|4|0.0|20/-6.0/1.0/2 80/2.0/0.6/2 219/-11.2/0.9/2 511/-11.0/0.5/2 1085/-12.0/0.5/2 2643/4.6/0.9/2 5020/0.0/4.0/2 6695/-2.0/3.0/2;Soft|5|0.0|60/0.0/0.5/0 80/-5.0/0.5/2 219/-8.0/0.9/2 511/-10.7/0.5/2 1085/-6.0/0.5/2 2643/0.0/0.9/2 5020/-3.0/2.0/2 6695/-4.6/3.0/2 8000/-3.0/2.0/3;Classic|6|0.0|20/-7.0/1.0/2 80/1.0/0.6/2 219/-10.0/0.9/2 511/-8.0/0.5/2 1085/-6.0/0.5/2 2643/2.0/0.9/2", ""),
    ),
    QcyModel(
        18297, "QCY AilyBuds E20", listOf("QCY AilyBuds E20"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Audio", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Audio|9|-10.0|25/0.0/0.5/0 55/2.6/0.5/2 215/-11.1/0.8/2 568/-9.6/0.5/2 1581/-0.8/1.0/2 2481/9.5/1.3/2 4560/6.4/1.0/2 6145/5.5/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2;Default|1|-10.0|26/0.0/0.5/0 55/2.5/0.5/2 215/-12.0/0.8/2 568/-10.5/0.5/2 1241/-0.7/1.0/2 2481/8.7/1.3/2 5000/9.0/1.0/2 6200/-9.0/1.8/2 8000/9.0/1.5/3;Pop|2|-10.0|20/-8.0/0.6/2 55/1.0/0.5/2 215/-8.0/0.8/2 568/-5.0/0.5/2 1581/-2.0/1.0/2 2481/9.5/1.3/2 4419/4.0/1.0/2 6145/0.0/3.3/2 8900/7.0/1.5/3 21599/0.0/0.7/2;Heavy Bass|3|-10.0|20/-3.0/0.6/2 55/6.0/0.5/2 215/-8.0/0.8/2 568/-9.6/0.5/2 1581/-2.0/1.0/2 2481/5.0/1.3/2 4560/3.0/1.0/2 6145/-5.5/3.3/2 8900/4.0/1.5/3 21599/0.0/0.7/2;Rock|4|-10.0|20/-3.0/0.6/2 55/4.0/0.5/2 215/-8.0/0.8/2 568/-14.0/0.5/2 1581/-2.0/1.0/2 2481/6.0/1.3/2 4419/7.11/1.0/2 6145/0.0/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2;Soft|5|-10.0|20/-8.0/0.6/2 55/-3.0/0.5/2 215/-8.0/0.8/2 568/-9.0/0.5/2 1581/-2.0/1.0/2 2481/8.5/1.3/2 4419/4.0/1.0/2 6145/-3.0/3.3/2 8900/6.0/1.5/3 21599/0.0/0.7/2;Classic|6|-10.0|20/-3.0/0.6/2 55/4.0/0.5/2 215/-8.0/0.8/2 568/-8.0/0.5/2 1581/-2.0/1.0/2 2481/9.5/1.3/2 4419/7.11/1.0/2 6145/0.0/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2", ""),
    ),
    QcyModel(
        18298, "QCY MeloBuds N50", listOf("QCY MeloBuds N50"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-7.5|25/0.0/0.5/0 220/-8.5/0.9/2 2000/0.5/1.5/2 2800/2.0/1.8/2 5200/-3.5/3.0/2;Pop||-7.5|20/-12.0/0.3/2 40/-2.0/0.5/2 220/-10.0/0.9/2 2800/2.5/1.0/2 5200/-3.0/2.0/2;Heavy Bass||-7.5|35/0.0/0.8/0 50/2.0/0.7/2 230/-9.5/1.0/2 5200/-3.0/2.0/2;Rock||-7.5|35/0.0/0.7/0 50/1.0/0.7/2 220/-11.5/1.0/2 2800/2.0/2.0/2;Soft||-7.5|40/0.0/0.7/0 50/-7.0/0.5/2 220/-10.0/1.0/2 5200/-3.0/2.0/2;Classic||-7.5|35/0.0/0.7/0 220/-7.0/1.0/2 2800/0.0/2.0/2 5200/-6.0/2.0/2", ""),
    ),
    QcyModel(
        18299, "QCY Crossky C10", listOf("QCY Crossky C10"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|20/-3.0/0.9/2 2700/-5.0/3.5/2 3200/-7.0/2.5/2 4500/-14.0/3.5/2 600/-3.0/2.0/2;Pop|2|-3.0|20/-14.0/0.5/2 200/-3.0/0.6/2 700/3.0/0.6/2 2700/-7.0/2.0/2 3200/-10.0/2.5/2 4500/-14.0/2.5/2 6000/-4.0/3.0/2;Heavy Bass|3|-3.0|20/-3.0/0.9/2 2700/-10.0/2.0/2 3200/-8.0/2.0/2 4500/-14.0/2.5/2 6000/-3.0/3.0/2 200/3.0/0.3/2;Rock|4|-3.0|20/-3.0/0.9/2 2700/-7.0/2.0/2 3200/-4.0/2.0/2 4600/-19.0/2.5/2 7000/3.0/2.0/2 200/3.0/0.5/2 16000/-3.0/0.7/2;Soft|5|0.0|20/-3.0/0.9/2 2700/-8.0/2.0/2 3200/-10.0/2.5/2 4600/-18.0/2.5/2 6000/-8.0/3.0/2 9100/-3.0/3.0/2;Classic|6|-4.0|20/-3.0/0.9/2 2700/-7.0/2.0/2 3200/-11.0/2.0/2 4500/-7.0/2.5/2 8000/4.0/2.5/2 200/4.0/0.3/2 16000/4.0/3.0/2", ""),
    ),
    QcyModel(
        18300, "QCY HT12 MeloBuds N50", listOf("QCY HT12 MeloBuds N50"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-7.5|25/0.0/0.5/0 220/-8.5/0.9/2 2000/0.5/1.5/2 2800/2.0/1.8/2 5200/-3.5/3.0/2;Pop||-7.5|20/-12.0/0.3/2 40/-2.0/0.5/2 220/-10.0/0.9/2 2800/2.5/1.0/2 5200/-3.0/2.0/2;Heavy Bass||-7.5|35/0.0/0.8/0 50/2.0/0.7/2 230/-9.5/1.0/2 5200/-3.0/2.0/2;Rock||-7.5|35/0.0/0.7/0 50/1.0/0.7/2 220/-11.5/1.0/2 2800/2.0/2.0/2;Soft||-7.5|40/0.0/0.7/0 50/-7.0/0.5/2 220/-10.0/1.0/2 5200/-3.0/2.0/2;Classic||-7.5|35/0.0/0.7/0 220/-7.0/1.0/2 2800/0.0/2.0/2 5200/-6.0/2.0/2", ""),
    ),
    QcyModel(
        18301, "QCY CT01 APP", listOf("QCY CT01 APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|20/-3.0/0.9/2 2700/-5.0/3.5/2 3200/-7.0/2.5/2 4500/-14.0/3.5/2 600/-3.0/2.0/2;Pop|2|-3.0|20/-14.0/0.5/2 200/-3.0/0.6/2 700/3.0/0.6/2 2700/-7.0/2.0/2 3200/-10.0/2.5/2 4500/-14.0/2.5/2 6000/-4.0/3.0/2;Heavy Bass|3|-3.0|20/-3.0/0.9/2 2700/-10.0/2.0/2 3200/-8.0/2.0/2 4500/-14.0/2.5/2 6000/-3.0/3.0/2 200/3.0/0.3/2;Rock|4|-3.0|20/-3.0/0.9/2 2700/-7.0/2.0/2 3200/-4.0/2.0/2 4600/-19.0/2.5/2 7000/3.0/2.0/2 200/3.0/0.5/2 16000/-3.0/0.7/2;Soft|5|0.0|20/-3.0/0.9/2 2700/-8.0/2.0/2 3200/-10.0/2.5/2 4600/-18.0/2.5/2 6000/-8.0/3.0/2 9100/-3.0/3.0/2;Classic|6|-4.0|20/-3.0/0.9/2 2700/-7.0/2.0/2 3200/-11.0/2.0/2 4500/-7.0/2.5/2 8000/4.0/2.5/2 200/4.0/0.3/2 16000/4.0/3.0/2", ""),
    ),
    QcyModel(
        18302, "QCY-T37 ANC AilyBuds", listOf("QCY-T37 ANC AilyBuds"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Audio", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Audio|9|-10.0|25/0.0/0.5/0 55/2.6/0.5/2 215/-11.1/0.8/2 568/-9.6/0.5/2 1581/-0.8/1.0/2 2481/9.5/1.3/2 4560/6.4/1.0/2 6145/5.5/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2;Default|1|-10.0|26/0.0/0.5/0 55/2.5/0.5/2 215/-12.0/0.8/2 568/-10.5/0.5/2 1241/-0.7/1.0/2 2481/8.7/1.3/2 5000/9.0/1.0/2 6200/-9.0/1.8/2 8000/9.0/1.5/3;Pop|2|-10.0|20/-8.0/0.6/2 55/1.0/0.5/2 215/-8.0/0.8/2 568/-5.0/0.5/2 1581/-2.0/1.0/2 2481/9.5/1.3/2 4419/4.0/1.0/2 6145/0.0/3.3/2 8900/7.0/1.5/3 21599/0.0/0.7/2;Heavy Bass|3|-10.0|20/-3.0/0.6/2 55/6.0/0.5/2 215/-8.0/0.8/2 568/-9.6/0.5/2 1581/-2.0/1.0/2 2481/5.0/1.3/2 4560/3.0/1.0/2 6145/-5.5/3.3/2 8900/4.0/1.5/3 21599/0.0/0.7/2;Rock|4|-10.0|20/-3.0/0.6/2 55/4.0/0.5/2 215/-8.0/0.8/2 568/-14.0/0.5/2 1581/-2.0/1.0/2 2481/6.0/1.3/2 4419/7.11/1.0/2 6145/0.0/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2;Soft|5|-10.0|20/-8.0/0.6/2 55/-3.0/0.5/2 215/-8.0/0.8/2 568/-9.0/0.5/2 1581/-2.0/1.0/2 2481/8.5/1.3/2 4419/4.0/1.0/2 6145/-3.0/3.3/2 8900/6.0/1.5/3 21599/0.0/0.7/2;Classic|6|-10.0|20/-3.0/0.6/2 55/4.0/0.5/2 215/-8.0/0.8/2 568/-8.0/0.5/2 1581/-2.0/1.0/2 2481/9.5/1.3/2 4419/7.11/1.0/2 6145/0.0/3.3/2 8900/9.0/1.5/3 21599/0.0/0.7/2", ""),
    ),
    QcyModel(
        18303, "QCY-T35 AilyBuds", listOf("QCY-T35 AilyBuds"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 64, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|-5.0|30/0.0/0.8/0 75/4.0/0.7/2 190/-8.0/0.9/2 511/-10.0/0.7/2 5500/2.0/2.0/2 3200/5.5/0.9/2 8000/4.0/2.0/3;Pop|2|0.0|50/0.0/0.6/0 100/-8.0/0.5/2 219/-10.0/0.9/2 511/-8.0/0.5/2 1085/-7.2/0.5/2 2643/2.0/0.9/2 5020/0.0/4.0/2 6695/-2.0/3.0/2;Heavy Bass|3|0.0|20/-5.0/1.0/2 115/2.0/0.6/2 219/-6.0/0.9/2 511/-12.0/0.5/2 1085/-9.0/0.5/2 2643/2.0/0.9/2 5020/-5.0/2.0/2 6695/-6.0/3.0/2 8000/-3.0/3.0/3;Rock|4|0.0|20/-6.0/1.0/2 80/2.0/0.6/2 219/-11.2/0.9/2 511/-11.0/0.5/2 1085/-12.0/0.5/2 2643/4.6/0.9/2 5020/0.0/4.0/2 6695/-2.0/3.0/2;Soft|5|0.0|60/0.0/0.5/0 80/-5.0/0.5/2 219/-8.0/0.9/2 511/-10.7/0.5/2 1085/-6.0/0.5/2 2643/0.0/0.9/2 5020/-3.0/2.0/2 6695/-4.6/3.0/2 8000/-3.0/2.0/3;Classic|6|0.0|20/-7.0/1.0/2 80/1.0/0.6/2 219/-10.0/0.9/2 511/-8.0/0.5/2 1085/-6.0/0.5/2 2643/2.0/0.9/2", ""),
    ),
    QcyModel(
        18801, "QCY T17", listOf("QCY-T17", "T17", "QCY T17"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18802, "QCY T17", listOf("QCY-T17", "T17", "QCY T17"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18803, "QCY T1C", listOf("QCY-T1C", "T1C", "QCY T1C"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18804, "QCY T19", listOf("QCY-T19", "T19", "QCY T19"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18805, "QCY T2C", listOf("QCY-T2C", "T2C", "QCY T2C"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18806, "QCY AilyPods", listOf("QCY AilyPods", "AilyPods"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18808, "QCY DT08", listOf("DT08", "QCY DT08"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18809, "QCY FairyBuds", listOf("QCY FairyBuds"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "take_picture"), mapOf(8 to "take_picture")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Heavy Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18810, "QCY DT08", listOf("DT08", "QCY DT08"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
)
}

private object QcyModelGroup3 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        18811, "QCY DT08", listOf("DT08", "QCY DT08"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18812, "QCY Ailypods Neo", listOf("QCY Ailypods Neo"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        18813, "QCY T1C Pro", listOf("QCY-T1C Pro", "T1C Pro", "QCY T1C Pro"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18814, "QCY Ailypods Neo", listOf("QCY Ailypods Neo"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        18815, "QCY T13X", listOf("QCY T13X"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        18863, "QCY T2C", listOf("QCY-T2C", "T2C", "QCY T2C"), "rd", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        18961, "QCY T18", listOf("QCY-T18", "T18", "QCY T18"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        19057, "QCY T5", listOf("QCY-T5", "T5", "QCY T5"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19058, "QCY QT12", listOf("QCY-QT12", "QT12", "QCY QT12"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19059, "QCY T13", listOf("QCY-T13", "T13", "QCY T13"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19060, "QCY T7", listOf("QCY-T7", "T7", "QCY T7"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19061, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19063, "QCY T5", listOf("QCY-T5 UTC", "T5", "QCY T5"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19064, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19065, "QCY M18", listOf("QCY-M18", "M18", "QCY M18"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19067, "QCY T8S", listOf("QCY-T8S", "T8S", "QCY T8S"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19068, "QCY T13 Pro", listOf("QCY-T13 Pro", "T13 Pro", "QCY T13 Pro"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19069, "QCY T13", listOf("QCY-T13", "T13", "QCY T13"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19071, "QCY Air", listOf("QCY Air"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=0.0,0.0,0.0,-2.0,-8.0,0.0,3.0,4.0,2.0,0.0;Heavy Bass=5.0,6.0,0.0,-2.0,-10.0,-2.0,4.0,2.0,0.0,0.0;Rock=5.0,4.0,0.0,-2.0,-11.0,-2.0,4.0,2.0,6.0,6.0;Soft=-2.0,-3.0,0.0,-2.0,-10.0,0.0,4.0,4.0,2.0,0.0;Classic=4.0,4.0,0.0,-2.0,-6.0,0.0,5.0,4.0,4.0,6.0", "", ""),
    ),
    QcyModel(
        19218, "QCY QT16", listOf("QCY-QT16", "QT16", "QCY QT16"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=6.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,6.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-6.0,-6.0", "", ""),
    ),
)
}

private object QcyModelGroup4 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        19219, "QCY T17S", listOf("QCY-T17S", "T17S", "QCY T17S"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19220, "QCY T18", listOf("QCY-T18", "T18", "QCY T18"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        19221, "QCY DT06", listOf("QCY-DT06", "DT06", "QCY DT06"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19313, "QCY AT02", listOf("QCY-AT02", "AT02", "QCY AT02"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19393, "QCY HT03", listOf("QCY-HT03", "HT03", "QCY HT03"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19394, "QCY HT02", listOf("QCY-HT02", "HT02", "QCY HT02"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19396, "QCY HT03", listOf("QCY-HT03", "HT03", "QCY HT03"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19397, "QCY HT02", listOf("QCY-HT02", "HT02", "QCY HT02"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19489, "QCY G1", listOf("QCY-G1", "G1", "QCY G1"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x12, "led")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19569, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19570, "QCY QT12", listOf("QCY-QT12", "QT12", "QCY QT12"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19571, "QCY T5", listOf("QCY-T5", "T5", "QCY T5"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19572, "QCY M18", listOf("QCY-M18", "M18", "QCY M18"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19573, "QCY T7", listOf("QCY-T7", "T7", "QCY T7"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19574, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19575, "QCY M18", listOf("QCY-M18", "M18", "QCY M18"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19576, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19649, "QCY HT01C", listOf("QCY-HT01C", "HT01C", "QCY HT01C"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = false, settings = listOf(QcySetting(0x06, "in_ear"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19730, "QCY T1X", listOf("QCY-T1X", "T1X", "QCY T1X"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19732, "QCY QT10S", listOf("QCY-QT10S", "QT10S", "QCY QT10S"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
)
}

private object QcyModelGroup5 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        19733, "QCY T4S", listOf("QCY-T4S", "T4S", "QCY T4S"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19735, "QCY T11S", listOf("QCY-QT11S", "T11S", "QCY T11S"), "qualcomm", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x06, "in_ear"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19745, "QCY T5", listOf("QCY-T5", "T5", "QCY T5"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19746, "QCY T5S", listOf("QCY-T5S", "T5S", "QCY T5S"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19747, "QCY T6", listOf("QCY-T6", "T6", "QCY T6"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19748, "QCY T3", listOf("QCY-T3", "T3", "QCY T3"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19749, "QCY T5 Pro", listOf("QCY-T5 Pro", "T5 Pro", "QCY T5 Pro"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19751, "QCY T4", listOf("QCY-T4", "T4", "QCY T4"), "0x20", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19761, "QCY T4", listOf("QCY-T4", "T4", "QCY T4"), "0x30", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19762, "QCY T1C", listOf("QCY-T1C", "T1C", "QCY T1C"), "0x30", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        19763, "QCY T1S", listOf("QCY-T1S", "T1S", "QCY T1S"), "0x30", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19764, "QCY T9S", listOf("QCY-T9S", "T9S", "QCY T9S"), "0x30", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        19765, "QCY T6", listOf("QCY-T6", "T6", "QCY T6"), "0x30", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19777, "QCY Melobuds ANC", listOf("QCY Melobuds ANC", "Melobuds ANC"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x41, 0x9F, 0x63, listOf(QcyScene("indoor", 0x41, 0x43), QcyScene("commuting", 0x51, 0x53), QcyScene("noisy", 0x61, 0x63)), strength = false), QcyNoiseMode("transparency", 0xA0, 0xA6, 0xA4, listOf(), strength = false), QcyNoiseMode("off", 0x02, 0x02, 0x02, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19778, "QCY TWS HT05", listOf("TWS HT05", "QCY TWS HT05"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x41, 0x9F, 0x63, listOf(QcyScene("indoor", 0x41, 0x43), QcyScene("commuting", 0x51, 0x53), QcyScene("noisy", 0x61, 0x63)), strength = false), QcyNoiseMode("transparency", 0xA0, 0xA6, 0xA4, listOf(), strength = false), QcyNoiseMode("off", 0x02, 0x02, 0x02, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Heavy Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19779, "QCY ArcBuds", listOf("QCY ArcBuds"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x41, 0x9F, 0x63, listOf(QcyScene("indoor", 0x41, 0x43), QcyScene("commuting", 0x51, 0x53), QcyScene("noisy", 0x61, 0x63), QcyScene("anti_wind", 0x71, 0x71)), strength = false), QcyNoiseMode("transparency", 0xA0, 0xA6, 0xA4, listOf(), strength = false), QcyNoiseMode("off", 0x02, 0x02, 0x02, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Heavy Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19780, "QCY Crossky Link2", listOf("QCY Crossky Link2"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = true, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-7.0|35/2.0/0.8/255 200/-12.0/1.0/255 2000/3.0/1.5/255 3000/6.0/1.5/255 5000/-10.0/1.5/255;Pop||-7.0|40/-1.0/0.6/255 200/-10.0/1.0/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/-8.0/0.8/255 16000/2.0/3.0/255;Bass||-7.0|40/6.0/0.6/255 200/-12.0/1.0/255 600/-2.0/0.5/255 2500/3.0/1.0/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Rock||-7.0|30/5.0/0.6/255 200/-8.0/1.0/255 1000/-5.0/0.5/255 2500/6.0/0.8/255 5000/-6.0/1.5/255 9000/1.0/0.8/255;Soft||-7.0|40/-3.0/0.6/255 150/-8.0/1.0/255 1000/-5.0/0.5/255 2500/5.0/0.8/255 5000/-10.0/1.5/255 9000/-8.0/0.8/255;Classic||-7.0|40/4.0/0.6/255 200/-10.0/1.0/255 600/-5.0/0.5/255 2500/5.0/0.8/255 5000/-6.0/1.5/255 9000/-2.0/0.8/255", ""),
    ),
    QcyModel(
        19782, "QCY TWS HT07", listOf("TWS HT07", "QCY TWS HT07"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        19783, "QCY HT07 ANC APP", listOf("QCY HT07 ANC APP"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x41, 0x9F, 0x63, listOf(QcyScene("indoor", 0x41, 0x43), QcyScene("commuting", 0x51, 0x53), QcyScene("noisy", 0x61, 0x63), QcyScene("anti_wind", 0x71, 0x71)), strength = false), QcyNoiseMode("transparency", 0xA0, 0xA6, 0xA4, listOf(), strength = false), QcyNoiseMode("off", 0x02, 0x02, 0x02, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,4.0,3.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=5.0,5.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19784, "QCY AilyBuds Pro", listOf("QCY AilyBuds Pro"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Audio", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Audio|9|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Default|1|-12.0|30/0.0/0.6/4 50/1.0/1.0/0 220/-12.0/0.8/0 657/-11.0/0.5/0 2472/10.5/1.0/0 5800/-4.0/3.0/0 4200/3.5/1.5/0 7500/11.0/1.0/2 7200/-6.0/4.0/0;Pop|2|-10.0|26/0.0/0.6/4 50/-2.0/0.8/0 220/-10.0/0.8/0 657/-9.0/0.5/0 2472/9.0/1.0/0 5600/-7.0/4.0/0 6000/3.0/4.0/0 7500/9.0/1.0/2 7177/-7.0/4.0/0;Heavy Bass|3|-10.0|26/0.0/0.6/0 50/6.0/0.8/0 220/-12.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.5/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Rock|4|-10.0|50/3.0/0.8/0 220/-12.0/1.0/0 657/-12.0/0.5/0 1000/-2.0/1.0/0 2472/9.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Soft|5|-10.0|40/0.0/0.6/4 50/-6.0/0.6/0 220/-10.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.0/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Classic|6|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0", ""),
    ),
)
}

private object QcyModelGroup6 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        19785, "QCY HT08", listOf("HT08", "QCY HT08"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x06, "in_ear"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-7.0|35/2.0/0.8/0 200/-12.0/1.0/0 2000/3.0/1.5/0 3000/6.0/1.5/0 5000/-10.0/1.5/0;Pop||-7.0|40/-1.0/0.6/1 200/-10.0/1.0/2 2500/6.0/0.8/1 5000/-6.0/1.5/3 9000/-8.0/0.8/0 16000/2.0/3.0/0;Bass||-7.0|40/6.0/0.6/0 200/-12.0/1.0/1 600/-2.0/0.5/2 2500/3.0/1.0/3 5000/-10.0/1.5/4 9000/-8.0/0.8/0;Rock||-7.0|30/5.0/0.6/0 200/-8.0/1.0/0 1000/-5.0/0.5/0 2500/6.0/0.8/0 5000/-6.0/1.5/0 9000/1.0/0.8/0;Soft||-7.0|40/-3.0/0.6/0 150/-8.0/1.0/0 1000/-5.0/0.5/0 2500/5.0/0.8/0 5000/-10.0/1.5/0 9000/-8.0/0.8/0;Classic||-7.0|40/4.0/0.6/0 200/-10.0/1.0/0 600/-5.0/0.5/0 2500/5.0/0.8/0 5000/-6.0/1.5/0 9000/-2.0/0.8/0", ""),
    ),
    QcyModel(
        19786, "QCY MeloBuds Pro", listOf("QCY MeloBuds Pro"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 900/-2.0/1.5/0 2800/4.0/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0;Default|1|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 900/-2.0/1.5/0 2800/4.0/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0;Pop|2|0.0|30/0.0/0.4/4 220/-8.0/1.0/0 2800/3.5/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0 60/-3.0/0.5/0;Heavy Bass|3|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 2800/1.0/1.0/0 12000/8.0/0.8/0 5300/-5.0/2.0/0 60/5.0/0.6/0;Rock|4|0.0|30/0.0/0.7/4 220/-10.0/1.0/0 2800/2.0/1.0/0 12000/3.0/0.8/0 5300/-1.0/2.0/0 60/3.0/0.6/0;Soft|5|0.0|30/0.0/0.4/4 220/-8.0/1.0/0 2800/1.0/1.0/0 12000/1.0/0.8/0 5300/-3.0/2.0/0 60/-2.0/0.5/0;Classic|6|0.0|30/0.0/0.7/4 220/-5.0/1.0/0 2800/1.0/1.0/0 12000/1.0/0.8/0 5300/-5.0/2.0/0 60/2.0/0.6/0", ""),
    ),
    QcyModel(
        19787, "QCY AilyBuds Pro+", listOf("QCY AilyBuds Pro+"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Sound Effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Sound Effects|9|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Default|1|-12.0|30/0.0/0.6/4 50/1.0/1.0/0 220/-12.0/0.8/0 657/-11.0/0.5/0 2472/10.5/1.0/0 5800/-4.0/3.0/0 4200/3.5/1.5/0 7500/11.0/1.0/2 7200/-6.0/4.0/0;Pop|2|-10.0|26/0.0/0.6/4 50/-2.0/0.8/0 220/-10.0/0.8/0 657/-9.0/0.5/0 2472/9.0/1.0/0 5600/-7.0/4.0/0 6000/3.0/4.0/0 7500/9.0/1.0/2 7177/-7.0/4.0/0;Heavy Bass|3|-10.0|26/0.0/0.6/0 50/6.0/0.8/0 220/-12.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.5/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Rock|4|-10.0|50/3.0/0.8/0 220/-12.0/1.0/0 657/-12.0/0.5/0 1000/-2.0/1.0/0 2472/9.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Soft|5|-10.0|40/0.0/0.6/4 50/-6.0/0.6/0 220/-10.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.0/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Classic|6|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0", ""),
    ),
    QcyModel(
        19788, "QCY HT10ANC APP", listOf("QCY HT10ANC APP"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Audio", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Audio|9|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Default|1|-12.0|30/0.0/0.6/4 50/1.0/1.0/0 220/-12.0/0.8/0 657/-11.0/0.5/0 2472/10.5/1.0/0 5800/-4.0/3.0/0 4200/3.5/1.5/0 7500/11.0/1.0/2 7200/-6.0/4.0/0;Pop|2|-10.0|26/0.0/0.6/4 50/-2.0/0.8/0 220/-10.0/0.8/0 657/-9.0/0.5/0 2472/9.0/1.0/0 5600/-7.0/4.0/0 6000/3.0/4.0/0 7500/9.0/1.0/2 7177/-7.0/4.0/0;Heavy Bass|3|-10.0|26/0.0/0.6/0 50/6.0/0.8/0 220/-12.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.5/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Rock|4|-10.0|50/3.0/0.8/0 220/-12.0/1.0/0 657/-12.0/0.5/0 1000/-2.0/1.0/0 2472/9.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Soft|5|-10.0|40/0.0/0.6/4 50/-6.0/0.6/0 220/-10.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.0/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Classic|6|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0", ""),
    ),
    QcyModel(
        19789, "QCY HT10 Hires ANC APP", listOf("QCY HT10 Hires ANC APP"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Adaptive Sound Effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Adaptive Sound Effects|9|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Default|1|-12.0|30/0.0/0.6/4 50/1.0/1.0/0 220/-12.0/0.8/0 657/-11.0/0.5/0 2472/10.5/1.0/0 5800/-4.0/3.0/0 4200/3.5/1.5/0 7500/11.0/1.0/2 7200/-6.0/4.0/0;Pop|2|-10.0|26/0.0/0.6/4 50/-2.0/0.8/0 220/-10.0/0.8/0 657/-9.0/0.5/0 2472/9.0/1.0/0 5600/-7.0/4.0/0 6000/3.0/4.0/0 7500/9.0/1.0/2 7177/-7.0/4.0/0;Heavy Bass|3|-10.0|26/0.0/0.6/0 50/6.0/0.8/0 220/-12.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.5/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Rock|4|-10.0|50/3.0/0.8/0 220/-12.0/1.0/0 657/-12.0/0.5/0 1000/-2.0/1.0/0 2472/9.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0;Soft|5|-10.0|40/0.0/0.6/4 50/-6.0/0.6/0 220/-10.0/0.8/0 657/-12.0/0.5/0 2472/6.0/1.0/0 5600/-8.0/4.0/0 6000/2.0/4.0/0 7500/5.0/1.0/2 7177/-8.0/4.0/0;Classic|6|-10.0|26/0.0/0.6/4 50/3.0/1.0/0 220/-6.0/0.8/0 657/-8.0/0.5/0 2472/8.0/1.0/0 5600/-5.0/4.0/0 6000/5.0/4.0/0 7500/9.0/1.0/2 7177/-5.0/4.0/0", ""),
    ),
    QcyModel(
        19790, "QCY HT08 MeloBuds Pro Plus", listOf("QCY HT08 MeloBuds Pro Plus"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 900/-2.0/1.5/0 2800/4.0/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0;Default|1|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 900/-2.0/1.5/0 2800/4.0/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0;Pop|2|0.0|30/0.0/0.4/4 220/-8.0/1.0/0 2800/3.5/1.0/0 12000/3.0/0.8/0 5300/-3.0/2.0/0 60/-3.0/0.5/0;Heavy Bass|3|0.0|30/0.0/0.7/4 220/-8.0/1.0/0 2800/1.0/1.0/0 12000/8.0/0.8/0 5300/-5.0/2.0/0 60/5.0/0.6/0;Rock|4|0.0|30/0.0/0.7/4 220/-10.0/1.0/0 2800/2.0/1.0/0 12000/3.0/0.8/0 5300/-1.0/2.0/0 60/3.0/0.6/0;Soft|5|0.0|30/0.0/0.4/4 220/-8.0/1.0/0 2800/1.0/1.0/0 12000/1.0/0.8/0 5300/-3.0/2.0/0 60/-2.0/0.5/0;Classic|6|0.0|30/0.0/0.7/4 220/-5.0/1.0/0 2800/1.0/1.0/0 12000/1.0/0.8/0 5300/-5.0/2.0/0 60/2.0/0.6/0", ""),
    ),
    QcyModel(
        19791, "QCY Crossky R70", listOf("QCY Crossky R70"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-1.0|33/0.0/0.3/4 2000/8.0/1.0/0 98/10.0/0.7/0 1600/-1.0/1.5/0 9905/-11.0/1.2/0 295/-4.0/1.1/0 13324/12.0/5.0/0 4022/-12.0/0.5/0 10072/-4.0/10.0/2 5200/4.0/3.0/0;Default|1|-1.0|33/0.0/0.3/4 2000/8.0/1.0/0 98/10.0/0.7/0 1600/-1.0/1.5/0 9905/-11.0/1.2/0 295/-4.0/1.1/0 13324/12.0/5.0/0 4022/-12.0/0.5/0 10072/-4.0/10.0/2 5200/4.0/3.0/0;Pop|2|-3.0|33/0.0/0.3/4 1550/5.0/0.8/0 98/12.0/0.7/0 1600/-1.0/1.5/0 2000/-13.0/0.6/2 295/-6.0/1.1/0 4022/-8.0/0.5/0 175/3.0/0.75/1;Heavy Bass|3|-3.0|33/0.0/0.3/4 1550/6.0/0.8/0 98/12.0/0.7/0 1600/-1.0/1.5/0 2000/-8.5/0.65/2 295/-6.0/1.1/0 4022/-8.0/0.5/0 175/3.0/0.75/1;Rock|4|-3.0|33/0.0/0.3/4 1550/5.0/0.8/0 98/12.0/0.7/0 1600/-1.0/1.5/0 2000/-1.5/0.6/2 295/-6.0/1.1/0 900/-4.0/0.7/0 4022/-8.0/0.5/0 175/3.0/0.75/1 500/-2.0/1.6/0;Soft|5|-3.0|38/0.0/0.3/4 1550/6.0/0.8/0 98/12.0/0.7/0 1600/-1.0/1.5/0 2000/-11.0/0.65/2 295/-6.0/1.1/0 900/2.0/0.7/0 4022/-8.0/0.5/0 175/1.5/0.75/1 13000/-7.0/1.5/0;Classic|6|-3.0|33/0.0/0.3/4 1550/5.0/0.8/0 98/12.0/0.7/0 1600/-1.0/1.5/0 2000/-13.0/0.6/2 295/-6.0/1.1/0 4500/-5.0/0.7/2 4022/-8.0/0.5/0 175/2.5/0.75/1 900/-1.5/0.9/0", ""),
    ),
    QcyModel(
        19794, "QCY Crossky C30", listOf("QCY Crossky C30"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x10, "sleep_mode"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x34 to "high", 0x2D to "normal"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-3.0/3.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2;Pop|2|-3.0|80/-6.0/0.6/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 5500/-5.0/5.0/2 6300/-2.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 5500/-4.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-10.0/3.0/2 6300/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/-2.0/5.0/2 6300/-1.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2", ""),
    ),
    QcyModel(
        19795, "QCY T33 APP", listOf("QCY T33 APP"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x10, "sleep_mode"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-3.0/3.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2;Pop|2|-3.0|80/-6.0/0.6/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 5500/-5.0/5.0/2 6300/-2.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 5500/-4.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-10.0/3.0/2 6300/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/-2.0/5.0/2 6300/-1.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2", ""),
    ),
    QcyModel(
        19796, "QCY Crossky C30S", listOf("QCY Crossky C30S"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x23, "ldac"), QcySetting(0x10, "sleep_mode"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x34 to "high", 0x2D to "normal"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-3.0/3.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2;Pop|2|-3.0|80/-6.0/0.6/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 5500/-5.0/5.0/2 6300/-2.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 5500/-7.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 5500/-4.0/5.0/2 6300/-3.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-10.0/3.0/2 6300/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/-2.0/5.0/2 6300/-1.0/4.0/2 200/3.0/0.75/2 8000/3.0/3.0/2", ""),
    ),
    QcyModel(
        19797, "QCY Crossky C50", listOf("QCY Crossky C50"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x27, "dynamic_eq"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Default|1|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Pop|2|-3.0|80/-6.0/0.75/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 9500/-16.0/3.5/2 11000/-5.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 9500/-12.0/4.0/2 11000/-5.0/4.0/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 9500/-15.0/4.0/2 11000/-5.0/4.0/2 200/3.0/0.75/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-3.0/3.0/2 6300/-4.0/4.0/2 9200/-16.0/3.5/2 11000/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/3.0/3.0/2 9200/-8.0/4.2/2 200/3.0/0.75/2", ""),
    ),
    QcyModel(
        19798, "QCY Crossky R50", listOf("QCY Crossky R50"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|46/0.0/0.75/0 250/0.0/1.0/2 3500/-5.0/1.2/2 1050/-2.0/1.5/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/2;Default|1|0.0|46/0.0/0.75/0 250/0.0/1.0/2 3500/-5.0/1.2/2 1050/-2.0/1.5/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/2;Pop|2|0.0|46/0.0/0.6/0 6000/-6.0/0.3/2 3500/-5.0/1.2/2 1050/0.0/1.0/2 2800/3.0/1.0/2 700/0.0/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/-3.0/0.5/4;Heavy Bass|3|0.0|46/0.0/0.75/0 700/-9.0/0.5/3 3500/-5.0/1.2/2 1050/1.0/1.0/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/4;Rock|4|0.0|46/0.0/0.75/0 250/0.0/1.0/2 4000/-3.1/1.2/2 1000/-8.0/0.7/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6700/-13.9/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/4;Soft|5|0.0|46/0.0/0.5/0 5500/-8.0/0.3/2 3500/-5.0/1.2/2 1300/0.1/1.0/2 2800/3.0/1.0/2 680/-0.6/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 200/-4.2/0.5/2;Classic|6|0.0|46/0.0/0.75/3 250/0.0/1.0/2 4850/-8.1/1.2/2 1350/-5.6/1.5/2 3550/3.5/1.0/2 650/0.0/0.9/2 5000/0.0/3.0/2 7200/-15.6/2.8/2 7177/3.0/2.5/2 195/0.0/0.9/2", ""),
    ),
    QcyModel(
        19799, "QCY Crossky C50", listOf("QCY Crossky C50"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x27, "dynamic_eq"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Default|1|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Pop|2|-3.0|80/-6.0/0.75/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 9500/-16.0/3.5/2 11000/-5.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 9500/-12.0/4.0/2 11000/-5.0/4.0/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 9500/-15.0/4.0/2 11000/-5.0/4.0/2 200/3.0/0.75/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-3.0/3.0/2 6300/-4.0/4.0/2 9200/-16.0/3.5/2 11000/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/3.0/3.0/2 9200/-8.0/4.2/2 200/3.0/0.75/2", ""),
    ),
    QcyModel(
        19801, "QCY CT06 BlueTooth 6.0", listOf("QCY CT06 BlueTooth 6.0"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x27, "dynamic_eq"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Default|1|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Pop|2|-3.0|80/-6.0/0.75/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 9500/-16.0/3.5/2 11000/-5.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 9500/-12.0/4.0/2 11000/-5.0/4.0/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 9500/-15.0/4.0/2 11000/-5.0/4.0/2 200/3.0/0.75/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-3.0/3.0/2 6300/-4.0/4.0/2 9200/-16.0/3.5/2 11000/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/3.0/3.0/2 9200/-8.0/4.2/2 200/3.0/0.75/2", ""),
    ),
    QcyModel(
        19802, "QCY RACE", listOf("QCY RACE"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|46/0.0/0.75/0 250/0.0/1.0/2 3500/-5.0/1.2/2 1050/-2.0/1.5/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/2;Default|1|0.0|46/0.0/0.75/0 250/0.0/1.0/2 3500/-5.0/1.2/2 1050/-2.0/1.5/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/2;Pop|2|0.0|46/0.0/0.6/0 6000/-6.0/0.3/2 3500/-5.0/1.2/2 1050/0.0/1.0/2 2800/3.0/1.0/2 700/0.0/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/-3.0/0.5/4;Heavy Bass|3|0.0|46/0.0/0.75/0 700/-9.0/0.5/3 3500/-5.0/1.2/2 1050/1.0/1.0/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/4;Rock|4|0.0|46/0.0/0.75/0 250/0.0/1.0/2 4000/-3.1/1.2/2 1000/-8.0/0.7/2 2800/3.0/1.0/2 700/0.5/0.9/2 5000/2.0/3.0/2 6700/-13.9/2.8/2 7177/3.0/2.5/2 180/0.0/0.9/4;Soft|5|0.0|46/0.0/0.5/0 5500/-8.0/0.3/2 3500/-5.0/1.2/2 1300/0.1/1.0/2 2800/3.0/1.0/2 680/-0.6/0.9/2 5000/2.0/3.0/2 6038/-12.0/2.8/2 7177/3.0/2.5/2 200/-4.2/0.5/2;Classic|6|0.0|46/0.0/0.75/3 250/0.0/1.0/2 4850/-8.1/1.2/2 1350/-5.6/1.5/2 3550/3.5/1.0/2 650/0.0/0.9/2 5000/0.0/3.0/2 7200/-15.6/2.8/2 7177/3.0/2.5/2 195/0.0/0.9/2", ""),
    ),
    QcyModel(
        19803, "QCY Crossky C50S", listOf("QCY Crossky C50S"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x27, "dynamic_eq"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Default|1|0.0|65/0.0/1.0/0 260/-5.0/0.8/2 3500/-9.0/3.0/2 9000/-11.0/3.5/2 12000/-10.0/3.0/2 500/-1.5/1.0/2;Pop|2|-3.0|80/-6.0/0.75/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 9500/-16.0/3.5/2 11000/-5.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 9500/-12.0/4.0/2 11000/-5.0/4.0/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 9500/-15.0/4.0/2 11000/-5.0/4.0/2 200/3.0/0.75/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-3.0/3.0/2 6300/-4.0/4.0/2 9200/-16.0/3.5/2 11000/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/3.0/3.0/2 9200/-8.0/4.2/2 200/3.0/0.75/2", ""),
    ),
    QcyModel(
        19804, "QCY Crossky C50S", listOf("QCY Crossky C50S"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x23, "ldac"), QcySetting(0x40, "adaptive_volume"), QcySetting(0x09, "game_mode"), QcySetting(0x27, "dynamic_eq"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x33, "touch_sensitivity", listOf(0x26 to "medium", 0x2D to "normal", 0x34 to "high"))), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|65/0.0/1.0/0 250/-4.0/0.7/2 3500/-7.0/3.0/2 9000/-15.0/3.5/2 11000/-7.0/4.0/2 600/-1.0/1.0/2 4000/-3.0/1.0/3;Default|1|0.0|65/0.0/1.0/0 260/-5.0/0.8/2 3500/-9.0/3.0/2 9000/-11.0/3.5/2 12000/-10.0/3.0/2 500/-1.5/1.0/2;Pop|2|-3.0|80/-6.0/0.75/0 400/2.0/1.0/2 900/3.0/0.8/2 3200/-7.0/3.0/2 3700/-4.0/2.0/2 9500/-16.0/3.5/2 11000/-5.0/4.0/2 200/-6.0/0.8/2;Heavy Bass|3|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-11.0/3.0/2 3700/-7.0/2.0/2 9500/-12.0/4.0/2 11000/-5.0/4.0/2;Rock|4|-3.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.0/2 3700/-3.0/2.0/2 9500/-15.0/4.0/2 11000/-5.0/4.0/2 200/3.0/0.75/2;Soft|5|0.0|80/0.0/0.75/0 250/-1.0/1.0/2 400/-2.5/0.6/2 3200/-7.0/3.5/2 3700/-6.0/3.0/2 5500/-3.0/3.0/2 6300/-4.0/4.0/2 9200/-16.0/3.5/2 11000/-7.0/4.0/2;Classic|6|-3.0|80/0.0/0.75/0 400/-4.0/1.0/2 900/-3.0/1.0/2 3200/-11.0/3.0/2 3700/-3.0/2.0/2 5500/3.0/3.0/2 9200/-8.0/4.2/2 200/3.0/0.75/2", ""),
    ),
    QcyModel(
        19805, "QCY MeloBuds A30", listOf("QCY MeloBuds A30"), "0x50", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        19825, "QCY T7", listOf("QCY-T7", "T7", "QCY T7"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19826, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
)
}

private object QcyModelGroup7 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        19841, "QCY T7S", listOf("QCY-T7S", "T7S", "QCY T7S"), "0x80", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19842, "QCY T8S", listOf("QCY-T8S", "T8S", "QCY T8S"), "0x80", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x06, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19846, "QCY QT12", listOf("QCY-QT12", "QT12", "QCY QT12"), "0x80", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19857, "QCY T9", listOf("QCY-T9", "T9", "QCY T9"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19858, "QCY T7", listOf("QCY-T7", "T7", "QCY T7"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19859, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19860, "QCY T1C", listOf("QCY-T1C", "T1C", "QCY T1C"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        19861, "QCY M10", listOf("QCY-M10", "M10", "QCY M10"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        19862, "QCY T1S", listOf("QCY-T1S", "T1S", "QCY T1S"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19863, "QCY T2C", listOf("QCY-T2C", "T2C", "QCY T2C"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(5, 8, listOf(62, 250, 1000, 4000, 8000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0;Pop=5.0,-2.0,-4.0,-3.0,6.0;Rock=6.0,1.0,-4.0,1.0,6.0;Soft=-5.0,-4.0,2.0,4.0,0.0;Classic=7.0,2.0,1.0,-6.0,-7.0", "Bass|||31/7.0/1.5/255 62/4.0/1.5/255 125/0.0/1.5/255 500/0.0/2.0/255 1000/0.0/3.0/255", ""),
    ),
    QcyModel(
        19865, "QCY QT12S", listOf("QCY-QT12S", "QT12S", "QCY QT12S"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19866, "QCY T13", listOf("QCY-T13", "T13", "QCY T13"), "zr", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19873, "QCY HT01", listOf("QCY-HT01", "HT01", "QCY HT01"), "rd", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = false, settings = listOf(QcySetting(0x06, "in_ear"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        19889, "QCY T8", listOf("QCY-T8", "T8", "QCY T8"), "0xB0", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(QcySetting(0x2C, "in_ear")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19905, "QCY QT10", listOf("QCY-QT10", "QT10", "QCY QT10"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19906, "QCY QT11", listOf("QCY-QT11", "QT11", "QCY QT11"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=6.0,5.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=6.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,6.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-6.0,-6.0", "", ""),
    ),
    QcyModel(
        19908, "QCY QT12S", listOf("QCY-QT12S", "QT12S", "QCY QT12S"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19909, "QCY QT10 Pro", listOf("QT10 Pro", "QCY QT10 Pro"), "realtek", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("double", "triple"), listOf("play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = false, settings = listOf(QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        19921, "QCY HT03S", listOf("QCY-HT03S", "HT03S", "QCY HT03S"), "bes", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,-3.0,6.0,4.0;Heavy Bass=8.0,7.0,5.0,4.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=7.0,6.0,2.0,1.0,-3.0,-4.0,2.0,1.0,4.0,5.0;Soft=5.0,-5.0,-4.0,-4.0,3.0,2.0,4.0,4.0,0.0,0.0;Classic=6.0,7.0,1.0,2.0,-1.0,1.0,-4.0,-6.0,-7.0,-8.0", "", ""),
    ),
    QcyModel(
        22897, "QCY T13X APP", listOf("QCY T13X APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 6, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
)
}

private object QcyModelGroup8 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        23153, "QCY T13X", listOf("QCY T13X"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 60, 100, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|450/-1.7/0.9/255 155/-9.5/0.8/255 28/-3.8/1.1/255 5950/5.0/1.7/255 8500/-7.0/2.5/255 1800/3.5/1.0/255 9600/2.0/0.9/255;Pop||-6.5|20/-7.3/1.0/255 55/-5.8/0.3/255 162/-7.3/0.9/255 500/3.5/0.6/255 1890/2.5/0.8/255 6000/7.0/1.6/255 8500/-6.5/2.0/255;Bass||-6.5|20/-1.7/0.7/255 49/7.5/0.3/255 155/-12.5/0.63/255 270/4.6/0.65/255 1890/1.5/1.8/255 6000/4.0/1.2/255 8500/-7.0/2.5/255;Rock||-6.5|20/-3.2/0.7/255 49/5.5/0.3/255 155/-12.5/0.63/255 270/3.5/0.65/255 1800/1.5/1.8/255 5850/5.5/1.2/255 15200/7.0/2.0/255;Soft||-6.5|20/-6.1/0.8/255 158/-10.7/0.6/255 270/1.0/0.65/255 1800/2.9/0.9/255 5850/5.5/1.2/255 8500/-9.0/1.5/255;Classic||-6.5|20/-3.8/0.8/255 48/3.3/0.3/255 150/-10.5/0.75/255 270/-2.8/0.65/255 1800/1.5/1.2/255 5850/5.0/1.4/255 15200/7.0/2.0/255", ""),
    ),
    QcyModel(
        23154, "QCY Crossky GTR2", listOf("QCY Crossky GTR2"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-5.0|50/0.0/0.65/0 165/4.7/0.4/2 2000/-7.0/0.6/2 1220/-9.0/1.2/2 400/3.0/1.3/2;Default|1|-5.0|50/0.0/0.65/0 165/4.7/0.4/2 2000/-7.0/0.6/2 1220/-9.0/1.2/2 400/3.0/1.3/2;Pop|2|-5.0|50/0.0/0.65/0 165/4.0/0.4/2 510/4.0/0.9/2 1245/-11.0/1.2/2 4000/-9.0/0.5/2 9850/-14.5/0.3/2 17500/-12.0/0.7/2 2510/-3.3/0.9/2;Heavy Bass|3|-5.0|50/0.0/0.65/0 165/4.5/0.4/2 520/3.5/1.0/2 1245/-10.0/1.3/2 2650/-11.0/0.7/2 9850/-11.5/0.3/2 17000/-4.0/1.0/2;Rock|4|-5.0|50/0.0/0.65/0 275/6.0/0.4/2 900/-5.5/1.0/2 1245/-13.0/1.2/2 4000/-3.5/0.5/2 9850/-5.0/0.3/2 17500/-6.0/0.7/2 2510/-7.5/0.9/2;Soft|5|-5.5|50/0.0/0.65/0 165/3.0/0.4/2 575/6.7/0.7/2 1245/-11.0/1.2/2 4000/-5.0/0.5/2 9850/-12.0/0.3/2 17500/-16.0/0.8/2 2510/-4.5/1.1/2;Classic|6|-5.0|50/0.0/0.65/0 165/4.0/0.4/2 510/4.0/0.9/2 1245/-11.0/1.2/2 4000/-13.0/0.6/2 17500/-17.0/0.7/2 9850/-19.0/0.3/2", ""),
    ),
    QcyModel(
        23155, "QCY MeloBuds Neo", listOf("QCY MeloBuds Neo"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 60, 100, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|20/-2.6/0.9/255 223/-10.0/0.36/255 53/1.5/1.2/255 958/2.2/0.9/255 2000/1.4/1.5/255 6300/4.0/1.3/255 4085/-3.5/2.1/255 11200/-12.5/1.9/255;Pop||-6.5|20/-5.7/0.7/255 202/-11.5/0.5/255 32/-2.5/0.4/255 466/2.5/0.7/255 2000/1.2/1.5/255 12800/-7.0/0.9/255 4085/-3.0/2.0/255;Heavy Bass||-6.5|223/-12.0/0.4/255 53/7.5/0.32/255 958/2.2/0.9/255 2000/1.4/1.5/255 12800/-10.0/0.8/255 4085/-2.0/2.3/255;Rock||-6.5|11297/-2.0/3.0/255 223/-11.0/0.4/255 53/3.5/0.32/255 958/2.2/0.9/255 2000/1.4/1.5/255 9000/6.0/0.8/255 4085/-4.0/1.2/255;Soft||-6.5|11297/-9.0/2.0/255 243/-9.5/0.4/255 53/-1.5/0.3/255 958/2.2/0.9/255 2000/1.4/1.5/255 9000/-2.0/1.0/255 4085/-2.5/1.0/255 20/-4.0/0.8/255;Classic||-6.5|11297/-2.0/3.0/255 275/-12.5/0.35/255 53/4.0/0.32/255 958/4.5/0.7/255 2000/1.4/1.2/255 9000/5.5/0.8/255 4085/-4.0/1.2/255", ""),
    ),
    QcyModel(
        23156, "QCY TWS QT26", listOf("TWS QT26", "QCY TWS QT26"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 60, 100, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|450/-1.7/0.9/255 155/-9.5/0.8/255 28/-3.8/1.1/255 5950/5.0/1.7/255 8500/-7.0/2.5/255 1800/3.5/1.0/255 9600/2.0/0.9/255;Pop||-6.5|20/-7.3/1.0/255 55/-5.8/0.3/255 162/-7.3/0.9/255 500/3.5/0.6/255 1890/2.5/0.8/255 6000/7.0/1.6/255 8500/-6.5/2.0/255;Bass||-6.5|20/-1.7/0.7/255 49/7.5/0.3/255 155/-12.5/0.63/255 270/4.6/0.65/255 1890/1.5/1.8/255 6000/4.0/1.2/255 8500/-7.0/2.5/255;Rock||-6.5|20/-3.2/0.7/255 49/5.5/0.3/255 155/-12.5/0.63/255 270/3.5/0.65/255 1800/1.5/1.8/255 5850/5.5/1.2/255 15200/7.0/2.0/255;Soft||-6.5|20/-6.1/0.8/255 158/-10.7/0.6/255 270/1.0/0.65/255 1800/2.9/0.9/255 5850/5.5/1.2/255 8500/-9.0/1.5/255;Classic||-6.5|20/-3.8/0.8/255 48/3.3/0.3/255 150/-10.5/0.75/255 270/-2.8/0.65/255 1800/1.5/1.2/255 5850/5.0/1.4/255 15200/7.0/2.0/255", ""),
    ),
    QcyModel(
        23157, "QCY AilyBuds Clear", listOf("QCY AilyBuds Clear"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "take_picture"), mapOf(8 to "take_picture")), balance = false, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "Default=0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0;Pop=-6.0,5.0,-3.0,-2.0,5.0,4.0,-4.0,5.0,4.0,0.0;Heavy Bass=4.0,4.0,3.0,1.0,0.0,0.0,0.0,0.0,0.0,0.0;Rock=5.0,4.0,4.0,2.0,1.0,0.0,0.0,0.0,0.0,0.0;Soft=-1.0,-3.0,-3.0,2.0,4.0,4.0,3.0,1.0,-1.0,0.0;Classic=6.0,4.0,-2.0,-1.0,-4.0,5.0,1.0,0.0,0.0,0.0", "", ""),
    ),
    QcyModel(
        23158, "QCY T13X APP", listOf("QCY T13X APP"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 60, 100, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|450/-1.7/0.9/255 155/-9.5/0.8/255 28/-3.8/1.1/255 5950/5.0/1.7/255 8500/-7.0/2.5/255 1800/3.5/1.0/255 9600/2.0/0.9/255;Pop||-6.5|20/-7.3/1.0/255 55/-5.8/0.3/255 162/-7.3/0.9/255 500/3.5/0.6/255 1890/2.5/0.8/255 6000/7.0/1.6/255 8500/-6.5/2.0/255;Bass||-6.5|20/-1.7/0.7/255 49/7.5/0.3/255 155/-12.5/0.63/255 270/4.6/0.65/255 1890/1.5/1.8/255 6000/4.0/1.2/255 8500/-7.0/2.5/255;Rock||-6.5|20/-3.2/0.7/255 49/5.5/0.3/255 155/-12.5/0.63/255 270/3.5/0.65/255 1800/1.5/1.8/255 5850/5.5/1.2/255 15200/7.0/2.0/255;Soft||-6.5|20/-6.1/0.8/255 158/-10.7/0.6/255 270/1.0/0.65/255 1800/2.9/0.9/255 5850/5.5/1.2/255 8500/-9.0/1.5/255;Classic||-6.5|20/-3.8/0.8/255 48/3.3/0.3/255 150/-10.5/0.75/255 270/-2.8/0.65/255 1800/1.5/1.2/255 5850/5.0/1.4/255 15200/7.0/2.0/255", ""),
    ),
    QcyModel(
        23159, "QCY T30 AIR", listOf("QCY T30 AIR"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x10, "sleep_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(55, 220, 500, 1000, 1800, 2800, 4500, 7500, 10000, 22000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-5.0|50/0.0/0.65/0 165/4.7/0.4/2 2000/-7.0/0.6/2 1220/-9.0/1.2/2 400/3.0/1.3/2;Default|1|-5.0|50/0.0/0.65/0 165/4.7/0.4/2 2000/-7.0/0.6/2 1220/-9.0/1.2/2 400/3.0/1.3/2;Pop|2|-5.0|50/0.0/0.65/0 165/4.0/0.4/2 510/4.0/0.9/2 1245/-11.0/1.2/2 4000/-9.0/0.5/2 9850/-14.5/0.3/2 17500/-12.0/0.7/2 2510/-3.3/0.9/2;Heavy Bass|3|-5.0|50/0.0/0.65/0 165/4.5/0.4/2 520/3.5/1.0/2 1245/-10.0/1.3/2 2650/-11.0/0.7/2 9850/-11.5/0.3/2 17000/-4.0/1.0/2;Rock|4|-5.0|50/0.0/0.65/0 275/6.0/0.4/2 900/-5.5/1.0/2 1245/-13.0/1.2/2 4000/-3.5/0.5/2 9850/-5.0/0.3/2 17500/-6.0/0.7/2 2510/-7.5/0.9/2;Soft|5|-5.5|50/0.0/0.65/0 165/3.0/0.4/2 575/6.7/0.7/2 1245/-11.0/1.2/2 4000/-5.0/0.5/2 9850/-12.0/0.3/2 17500/-16.0/0.8/2 2510/-4.5/1.1/2;Classic|6|-5.0|50/0.0/0.65/0 165/4.0/0.4/2 510/4.0/0.9/2 1245/-11.0/1.2/2 4000/-13.0/0.6/2 17500/-17.0/0.7/2 9850/-19.0/0.3/2", ""),
    ),
    QcyModel(
        23160, "QCY T31 MeloBuds Neo", listOf("QCY T31 MeloBuds Neo"), "jieli", QcyProtocol.JIELI,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(32, 60, 100, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default||-5.5|20/-2.6/0.9/255 223/-10.0/0.36/255 53/1.5/1.2/255 958/2.2/0.9/255 2000/1.4/1.5/255 6300/4.0/1.3/255 4085/-3.5/2.1/255 11200/-12.5/1.9/255;Pop||-6.5|20/-5.7/0.7/255 202/-11.5/0.5/255 32/-2.5/0.4/255 466/2.5/0.7/255 2000/1.2/1.5/255 12800/-7.0/0.9/255 4085/-3.0/2.0/255;Heavy Bass||-6.5|223/-12.0/0.4/255 53/7.5/0.32/255 958/2.2/0.9/255 2000/1.4/1.5/255 12800/-10.0/0.8/255 4085/-2.0/2.3/255;Rock||-6.5|11297/-2.0/3.0/255 223/-11.0/0.4/255 53/3.5/0.32/255 958/2.2/0.9/255 2000/1.4/1.5/255 9000/6.0/0.8/255 4085/-4.0/1.2/255;Soft||-6.5|11297/-9.0/2.0/255 243/-9.5/0.4/255 53/-1.5/0.3/255 958/2.2/0.9/255 2000/1.4/1.5/255 9000/-2.0/1.0/255 4085/-2.5/1.0/255 20/-4.0/0.8/255;Classic||-6.5|11297/-2.0/3.0/255 275/-12.5/0.35/255 53/4.0/0.32/255 958/4.5/0.7/255 2000/1.4/1.2/255 9000/5.5/0.8/255 4085/-4.0/1.2/255", ""),
    ),
    QcyModel(
        23872, "QCY MeloBuds N70", listOf("QCY MeloBuds N70"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Soft Soundstage", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Default|1|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Soft Soundstage|14|-12.0|50/2.0/0.5/2 200/-8.5/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-10.5/3.8/2 7000/-1.0/1.2/3 15000/-2.5/4.0/2;Pop|2|-12.0|60/-3.0/0.5/2 200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2;Heavy Bass|3|-12.0|60/5.0/0.5/2 200/-7.0/0.7/2 900/-1.0/0.7/2 2800/1.0/1.2/2 8000/-7.0/0.8/2;Rock|4|-12.0|60/5.0/0.5/2 200/-12.0/0.7/2 900/-2.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2;Soft|5|-12.0|50/-2.0/0.5/2 200/-9.0/0.7/2 900/-1.0/0.7/2 2800/1.0/1.2/2 8000/-8.0/1.0/2;Classic|6|-12.0|60/3.0/0.5/2 200/-5.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-65.3,-68.0,-72.6,-80.7,-86.9,-90.3,-90.4,-81.6|4.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2"),
    ),
    QcyModel(
        23873, "QCY AilyBuds E50", listOf("QCY AilyBuds E50"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("AEQ", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "AEQ|9|0.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/9.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Default|1|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/9.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Pop|2|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/5.0/0.4/2 225/-13.0/0.7/2 680/-10.0/0.7/2 2750/12.0/0.5/2 4800/-9.0/3.5/2 6000/-9.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Heavy Bass|3|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/14.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/1.0/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Rock|4|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/11.0/0.4/2 225/-11.0/0.7/2 680/-15.0/0.6/2 2750/14.0/0.5/2 4800/-5.0/3.5/2 6000/-6.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Soft|5|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/2.0/0.4/2 225/-13.0/0.7/2 680/-12.0/0.7/2 2750/13.0/0.5/2 4800/-11.0/3.5/2 6000/-11.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Classic|6|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/11.0/0.4/2 225/-13.0/0.7/2 680/-10.0/0.7/2 2750/12.0/0.5/2 4800/-5.0/3.5/2 6000/-5.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2", ""),
    ),
    QcyModel(
        23874, "QCY MeloBuds N60", listOf("QCY MeloBuds N60"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Master Quality", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Default|1|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Master Quality|13|-10.0|23/0.0/0.52/0 153/-10.4/0.65/2 46/-1.0/0.55/2 4350/-1.5/5.0/2 8300/9.0/1.2/2 5035/-8.0/1.4/2 300/-0.9/0.8/2 1785/1.7/1.4/2 7500/-3.5/7.0/2 12000/-5.0/3.0/3;Pop|2|-10.0|27/0.0/0.65/0 157/-10.0/0.66/2 46/-1.0/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-6.5/1.5/2 800/1.2/1.0/2 1785/2.0/1.3/2 10800/-9.0/9.0/2 14000/3.0/3.0/2;Heavy Bass|3|-10.0|20/0.0/0.85/0 157/-11.0/0.66/2 50/6.0/0.5/2 1850/-3.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/2.0/2.0/2 1785/2.5/1.3/2 10800/-7.0/9.0/2 14000/4.0/3.0/2;Rock|4|-10.0|22/0.0/0.85/0 157/-11.0/0.66/2 50/3.5/0.5/2 1850/0.0/0.6/2 8300/12.5/1.2/2 5100/-6.0/1.5/2 7500/0.0/2.0/2 1785/1.9/1.4/2 10800/-3.0/9.0/2 14000/4.0/2.0/2;Soft|5|-10.0|28/0.0/0.6/0 157/-9.5/0.6/2 47/-2.5/0.55/2 1850/-2.9/0.6/3 8300/13.0/1.2/2 5100/-8.0/1.8/2 375/-2.0/0.8/2 1850/2.3/1.3/2 10800/-10.0/9.0/2 14000/2.0/3.0/2;Classic|6|-10.0|20/0.0/0.77/0 157/-10.6/0.6/2 50/4.8/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-2.0/1.5/2 350/1.3/0.8/2 1850/2.3/1.3/2 10800/-8.0/9.0/2 14000/3.0/3.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.2,-73.2,-79.0,-85.0,-89.3,-92.0,-92.2,-87.8|4.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2"),
    ),
    QcyModel(
        23875, "QCY CT03", listOf("CT03", "QCY CT03"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
    QcyModel(
        23877, "QCY MeloBuds N70", listOf("QCY MeloBuds N70"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Soft Soundstage", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Default|1|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Soft Soundstage|14|-12.0|50/2.0/0.5/2 200/-8.5/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-10.5/3.8/2 7000/-1.0/1.2/3 15000/-2.5/4.0/2;Pop|2|-12.0|60/-3.0/0.5/2 200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2;Heavy Bass|3|-12.0|60/5.0/0.5/2 200/-7.0/0.7/2 900/-1.0/0.7/2 2800/1.0/1.2/2 8000/-7.0/0.8/2;Rock|4|-12.0|60/5.0/0.5/2 200/-12.0/0.7/2 900/-2.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2;Soft|5|-12.0|50/-2.0/0.5/2 200/-9.0/0.7/2 900/-1.0/0.7/2 2800/1.0/1.2/2 8000/-8.0/1.0/2;Classic|6|-12.0|60/3.0/0.5/2 200/-5.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8000/-7.0/3.5/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-65.3,-68.0,-72.6,-80.7,-86.9,-90.3,-90.4,-81.6|4.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2"),
    ),
    QcyModel(
        23878, "QCY AilyBuds E50", listOf("QCY AilyBuds E50"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010500, 0x010500, 0x010500, listOf(), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x2D, "spatial_audio"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("AEQ", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "AEQ|9|0.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/9.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Default|1|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/9.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Pop|2|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/5.0/0.4/2 225/-13.0/0.7/2 680/-10.0/0.7/2 2750/12.0/0.5/2 4800/-9.0/3.5/2 6000/-9.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/0;Heavy Bass|3|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/14.0/0.4/2 225/-13.0/0.7/2 680/-13.0/0.7/2 2750/14.0/0.5/2 4800/-8.0/3.5/2 6000/-7.0/1.0/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Rock|4|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/11.0/0.4/2 225/-11.0/0.7/2 680/-15.0/0.6/2 2750/14.0/0.5/2 4800/-5.0/3.5/2 6000/-6.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Soft|5|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/2.0/0.4/2 225/-13.0/0.7/2 680/-12.0/0.7/2 2750/13.0/0.5/2 4800/-11.0/3.5/2 6000/-11.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2;Classic|6|-10.0|840/-8.0/0.4/4 9000/7.5/1.3/3 70/11.0/0.4/2 225/-13.0/0.7/2 680/-10.0/0.7/2 2750/12.0/0.5/2 4800/-5.0/3.5/2 6000/-5.0/3.5/2 8590/-10.0/3.0/2 25/0.0/0.7/2", ""),
    ),
    QcyModel(
        23879, "QCY MeloBuds N60", listOf("QCY MeloBuds N60"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Master Quality", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Default|1|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Master Quality|13|-10.0|23/0.0/0.52/0 153/-10.4/0.65/2 46/-1.0/0.55/2 4350/-1.5/5.0/2 8300/9.0/1.2/2 5035/-8.0/1.4/2 300/-0.9/0.8/2 1785/1.7/1.4/2 7500/-3.5/7.0/2 12000/-5.0/3.0/3;Pop|2|-10.0|27/0.0/0.65/0 157/-10.0/0.66/2 46/-1.0/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-6.5/1.5/2 800/1.2/1.0/2 1785/2.0/1.3/2 10800/-9.0/9.0/2 14000/3.0/3.0/2;Heavy Bass|3|-10.0|20/0.0/0.85/0 157/-11.0/0.66/2 50/6.0/0.5/2 1850/-3.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/2.0/2.0/2 1785/2.5/1.3/2 10800/-7.0/9.0/2 14000/4.0/3.0/2;Rock|4|-10.0|22/0.0/0.85/0 157/-11.0/0.66/2 50/3.5/0.5/2 1850/0.0/0.6/2 8300/12.5/1.2/2 5100/-6.0/1.5/2 7500/0.0/2.0/2 1785/1.9/1.4/2 10800/-3.0/9.0/2 14000/4.0/2.0/2;Soft|5|-10.0|28/0.0/0.6/0 157/-9.5/0.6/2 47/-2.5/0.55/2 1850/-2.9/0.6/3 8300/13.0/1.2/2 5100/-8.0/1.8/2 375/-2.0/0.8/2 1850/2.3/1.3/2 10800/-10.0/9.0/2 14000/2.0/3.0/2;Classic|6|-10.0|20/0.0/0.77/0 157/-10.6/0.6/2 50/4.8/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-2.0/1.5/2 350/1.3/0.8/2 1850/2.3/1.3/2 10800/-8.0/9.0/2 14000/3.0/3.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.2,-73.2,-79.0,-85.0,-89.3,-92.0,-92.2,-87.8|4.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2"),
    ),
    QcyModel(
        23880, "QCY MeloBuds N70i", listOf("QCY MeloBuds N70i"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Default|1|-10.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2;Pop|2|-10.0|20/-7.5/0.8/2 160/-12.0/0.5/2 400/0.5/0.7/2 1800/1.0/1.5/2 3500/-3.5/1.2/2 5600/-7.0/2.0/2 8500/6.0/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Heavy Bass|3|-10.0|20/-2.5/2.0/2 40/3.5/0.5/2 160/-11.5/0.8/2 400/-2.5/0.8/2 3500/-3.0/1.5/2 5600/-7.0/2.0/2 8500/7.5/2.0/2 12000/-9.0/3.0/2 14000/4.0/5.0/2 17000/-7.0/5.0/2;Rock|4|-10.0|20/-2.5/2.0/2 40/1.5/0.7/2 160/-11.5/0.7/2 400/-2.0/0.8/2 1800/1.0/3.0/2 5600/-5.5/2.0/2 8500/8.0/2.0/2 12000/-8.0/3.0/2 14000/3.0/3.0/2 17000/-5.0/5.0/2;Soft|5|-10.0|20/-9.5/0.7/2 160/-12.0/0.4/2 400/-1.0/0.7/2 1800/1.5/1.5/2 3500/-3.0/1.2/2 5600/-8.0/2.0/2 8500/7.5/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Classic|6|-10.0|20/-3.0/1.0/2 40/3.0/0.7/2 160/-11.0/0.7/2 750/-1.5/0.8/2 3500/-3.0/2.5/2 5600/-3.0/4.0/2 8500/6.0/3.0/2 12000/-12.0/2.5/2 14000/3.0/5.0/2 17000/-6.0/5.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.3,-70.7,-73.5,-83.7,-91.2,-93.0,-81.2,-81.3|4.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2"),
    ),
    QcyModel(
        23881, "QCY MeloBuds N70i", listOf("QCY MeloBuds N70i"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Default|1|-10.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2;Pop|2|-10.0|20/-7.5/0.8/2 160/-12.0/0.5/2 400/0.5/0.7/2 1800/1.0/1.5/2 3500/-3.5/1.2/2 5600/-7.0/2.0/2 8500/6.0/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Heavy Bass|3|-10.0|20/-2.5/2.0/2 40/3.5/0.5/2 160/-11.5/0.8/2 400/-2.5/0.8/2 3500/-3.0/1.5/2 5600/-7.0/2.0/2 8500/7.5/2.0/2 12000/-9.0/3.0/2 14000/4.0/5.0/2 17000/-7.0/5.0/2;Rock|4|-10.0|20/-2.5/2.0/2 40/1.5/0.7/2 160/-11.5/0.7/2 400/-2.0/0.8/2 1800/1.0/3.0/2 5600/-5.5/2.0/2 8500/8.0/2.0/2 12000/-8.0/3.0/2 14000/3.0/3.0/2 17000/-5.0/5.0/2;Soft|5|-10.0|20/-9.5/0.7/2 160/-12.0/0.4/2 400/-1.0/0.7/2 1800/1.5/1.5/2 3500/-3.0/1.2/2 5600/-8.0/2.0/2 8500/7.5/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Classic|6|-10.0|20/-3.0/1.0/2 40/3.0/0.7/2 160/-11.0/0.7/2 750/-1.5/0.8/2 3500/-3.0/2.5/2 5600/-3.0/4.0/2 8500/6.0/3.0/2 12000/-12.0/2.5/2 14000/3.0/5.0/2 17000/-6.0/5.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.3,-70.7,-73.5,-83.7,-91.2,-93.0,-81.2,-81.3|4.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2"),
    ),
    QcyModel(
        23883, "QCY HT19 MeloBuds DUAL BT6", listOf("QCY HT19 MeloBuds DUAL BT6"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Master Quality", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Default|1|-10.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2;Master Quality|13|-10.0|23/0.0/0.52/0 153/-10.4/0.65/2 46/-1.0/0.55/2 4350/-1.5/5.0/2 8300/9.0/1.2/2 5035/-8.0/1.4/2 300/-0.9/0.8/2 1785/1.7/1.4/2 7500/-3.5/7.0/2 12000/-5.0/3.0/3;Pop|2|-10.0|27/0.0/0.65/0 157/-10.0/0.66/2 46/-1.0/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-6.5/1.5/2 800/1.2/1.0/2 1785/2.0/1.3/2 10800/-9.0/9.0/2 14000/3.0/3.0/2;Heavy Bass|3|-10.0|20/0.0/0.85/0 157/-11.0/0.66/2 50/6.0/0.5/2 1850/-3.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/2.0/2.0/2 1785/2.5/1.3/2 10800/-7.0/9.0/2 14000/4.0/3.0/2;Rock|4|-10.0|22/0.0/0.85/0 157/-11.0/0.66/2 50/3.5/0.5/2 1850/0.0/0.6/2 8300/12.5/1.2/2 5100/-6.0/1.5/2 7500/0.0/2.0/2 1785/1.9/1.4/2 10800/-3.0/9.0/2 14000/4.0/2.0/2;Soft|5|-10.0|28/0.0/0.6/0 157/-9.5/0.6/2 47/-2.5/0.55/2 1850/-2.9/0.6/3 8300/13.0/1.2/2 5100/-8.0/1.8/2 375/-2.0/0.8/2 1850/2.3/1.3/2 10800/-10.0/9.0/2 14000/2.0/3.0/2;Classic|6|-10.0|20/0.0/0.77/0 157/-10.6/0.6/2 50/4.8/0.55/2 1850/-3.5/0.6/3 8300/13.0/1.2/2 5100/-2.0/1.5/2 350/1.3/0.8/2 1850/2.3/1.3/2 10800/-8.0/9.0/2 14000/3.0/3.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.2,-73.2,-79.0,-85.0,-89.3,-92.0,-92.2,-87.8|4.0|23/0.0/0.72/0 157/-10.6/0.66/2 50/2.0/0.55/2 1850/-1.0/0.6/3 8300/12.5/1.2/2 5100/-7.0/1.5/2 7500/0.0/1.0/2 1785/1.6/1.3/2 10800/-7.0/9.0/2 14000/5.0/3.0/2"),
    ),
    QcyModel(
        23884, "QCY MeloBuds HT18 Lite", listOf("QCY MeloBuds HT18 Lite"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010500, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("indoor", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("noisy", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control")), balance = true, settings = listOf(QcySetting(0x09, "game_mode"), QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-12.0|200/-9.0/0.7/2 900/-1.0/0.7/2 2800/2.0/1.2/2 8500/-7.0/3.5/2 7000/-1.0/1.2/3 15000/-2.0/4.0/2;Default|1|-10.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2;Pop|2|-10.0|20/-7.5/0.8/2 160/-12.0/0.5/2 400/0.5/0.7/2 1800/1.0/1.5/2 3500/-3.5/1.2/2 5600/-7.0/2.0/2 8500/6.0/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Heavy Bass|3|-10.0|20/-2.5/2.0/2 40/3.5/0.5/2 160/-11.5/0.8/2 400/-2.5/0.8/2 3500/-3.0/1.5/2 5600/-7.0/2.0/2 8500/7.5/2.0/2 12000/-9.0/3.0/2 14000/4.0/5.0/2 17000/-7.0/5.0/2;Rock|4|-10.0|20/-2.5/2.0/2 40/1.5/0.7/2 160/-11.5/0.7/2 400/-2.0/0.8/2 1800/1.0/3.0/2 5600/-5.5/2.0/2 8500/8.0/2.0/2 12000/-8.0/3.0/2 14000/3.0/3.0/2 17000/-5.0/5.0/2;Soft|5|-10.0|20/-9.5/0.7/2 160/-12.0/0.4/2 400/-1.0/0.7/2 1800/1.5/1.5/2 3500/-3.0/1.2/2 5600/-8.0/2.0/2 8500/7.5/2.0/2 12000/-12.0/3.0/2 14000/1.0/5.0/2 17000/-7.0/5.0/2;Classic|6|-10.0|20/-3.0/1.0/2 40/3.0/0.7/2 160/-11.0/0.7/2 750/-1.5/0.8/2 3500/-3.0/2.5/2 5600/-3.0/4.0/2 8500/6.0/3.0/2 12000/-12.0/2.5/2 14000/3.0/5.0/2 17000/-6.0/5.0/2", "63/2.0/0.7/2 125/2.0/0.7/2 250/2.0/0.7/2 500/2.0/0.7/2 1000/2.0/0.7/2 2000/2.0/0.7/2 4000/2.0/0.7/2 8000/2.0/0.7/2|-69.3,-70.7,-73.5,-83.7,-91.2,-93.0,-81.2,-81.3|4.0|20/-5.0/1.5/2 160/-10.5/0.75/2 400/-3.0/0.7/2 1800/1.0/1.0/2 3200/-1.5/1.5/2 5600/-7.0/2.0/2 8000/6.0/2.0/2 12000/-7.0/4.0/2 14000/7.0/5.0/2 18000/5.0/6.0/2"),
    ),
    QcyModel(
        23885, "QCY HT27", listOf("HT27", "QCY HT27"), "wuqi", QcyProtocol.QCY,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = null, balance = false, settings = listOf(), sleepTimer = false, fitTest = false, jieliNoise = false,
        eq = null,
    ),
)
}

private object QcyModelGroup9 {
val MODELS: List<QcyModel> = listOf(
    QcyModel(
        32881, "QCY MeloBuds N30", listOf("QCY MeloBuds N30"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-3.0|25/-8.0/1.0/4 50/0.0/0.7/2 140/-5.0/1.0/2 220/-7.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/3.0/2.0/2 8000/-8.0/2.0/2 21599/0.0/0.7/2;Default|1|-3.0|25/-8.0/1.0/4 50/0.0/0.7/2 140/-5.0/1.0/2 220/-7.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/3.0/2.0/2 8000/-8.0/2.0/2 21599/0.0/0.7/2;Pop|2|-3.0|25/-11.0/1.0/4 50/-3.0/0.5/2 140/-5.0/1.0/2 220/-7.0/1.2/2 405/-3.83/1.0/2 946/0.34/1.0/2 3068/-0.04/1.5/2 5000/3.0/2.0/2 7779/-5.28/2.0/2 15863/-0.98/0.7/2;Heavy Bass|3|-3.0|25/-4.0/1.0/4 50/4.0/0.7/2 140/-5.0/1.0/2 220/-4.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/1.0/2.0/2 8000/-10.0/2.0/2 21599/0.0/0.7/2;Rock|4|-3.0|25/-6.79/1.0/4 49/2.5/0.7/2 140/-5.0/1.0/2 214/-5.79/1.2/2 453/-3.68/1.0/2 926/-5.77/1.0/2 3068/0.79/1.5/2 4972/3.53/2.0/2 8136/-5.81/2.0/2 21599/0.0/0.7/2;Soft|5|-3.0|31/-12.0/1.0/4 59/-3.33/0.7/2 140/-5.0/1.0/2 225/-4.8/1.2/2 400/-3.0/1.0/2 787/-2.23/1.0/2 2397/-0.49/1.5/2 4834/-0.1/2.0/2 8045/-8.98/2.0/2 13256/-1.82/0.7/2;Classic|6|-3.0|24/-6.87/1.0/4 49/2.8/0.7/2 140/-5.0/1.0/2 220/-6.55/1.2/2 698/-7.09/1.0/2 846/0.87/1.0/2 2142/0.56/1.5/2 5028/3.53/2.0/2 7955/-4.29/2.0/2 21599/0.0/0.7/2", ""),
    ),
    QcyModel(
        32882, "QCY Buds ANC", listOf("QCY Buds ANC"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Default|1|-6.0|20/-3.5/1.2/2 210/-7.5/0.7/2 2360/4.0/1.0/2 5300/2.5/3.5/2 6300/-3.0/3.0/2 8000/6.0/4.0/2 50/1.0/0.5/2;Pop|2|-6.0|20/-4.0/0.5/2 50/-3.5/0.6/2 200/-8.5/0.7/2 400/-2.0/0.7/2 2360/4.5/1.0/2 5300/1.5/3.0/2 6300/-3.0/4.0/2 8000/6.0/4.0/2;Heavy Bass|3|-6.0|35/3.5/0.6/2 70/1.0/0.7/2 220/-4.5/0.7/2 800/-0.5/1.0/2 4000/-1.5/1.5/2 6300/-7.0/2.5/2 8000/6.0/4.0/2;Rock|4|-6.0|35/3.5/0.6/2 70/1.0/0.7/2 210/-9.5/1.2/2 2360/5.5/1.0/2 4000/-1.0/1.5/2 5000/5.0/1.5/2 6300/-2.0/3.0/2 8000/4.5/4.0/2;Soft|5|-6.0|20/-3.5/0.4/2 40/-3.5/0.6/2 220/-6.5/0.6/2 2360/2.0/1.0/2 4000/-1.0/1.5/2 5000/-1.0/1.5/2 6300/-4.5/3.0/2 8000/5.0/4.0/2;Classic|6|-6.0|35/4.0/0.5/2 220/-2.5/1.2/2 2360/4.0/1.0/2 5300/3.0/3.0/2 6300/-3.5/2.0/2 8000/6.0/4.0/2", ""),
    ),
    QcyModel(
        32883, "QCY HT16 MeloBuds", listOf("QCY HT16 MeloBuds"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-3.0|25/-8.0/1.0/4 50/0.0/0.7/2 140/-5.0/1.0/2 220/-7.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/3.0/2.0/2 8000/-8.0/2.0/2 21599/0.0/0.7/2;Default|1|-3.0|25/-8.0/1.0/4 50/0.0/0.7/2 140/-5.0/1.0/2 220/-7.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/3.0/2.0/2 8000/-8.0/2.0/2 21599/0.0/0.7/2;Pop|2|-3.0|25/-11.0/1.0/4 50/-3.0/0.5/2 140/-5.0/1.0/2 220/-7.0/1.2/2 405/-3.83/1.0/2 946/0.34/1.0/2 3068/-0.04/1.5/2 5000/3.0/2.0/2 7779/-5.28/2.0/2 15863/-0.98/0.7/2;Heavy Bass|3|-3.0|25/-4.0/1.0/4 50/4.0/0.7/2 140/-5.0/1.0/2 220/-4.0/1.2/2 400/-3.0/1.0/2 800/-2.0/1.0/2 3000/2.0/1.5/2 5000/1.0/2.0/2 8000/-10.0/2.0/2 21599/0.0/0.7/2;Rock|4|-3.0|25/-6.79/1.0/4 49/2.5/0.7/2 140/-5.0/1.0/2 214/-5.79/1.2/2 453/-3.68/1.0/2 926/-5.77/1.0/2 3068/0.79/1.5/2 4972/3.53/2.0/2 8136/-5.81/2.0/2 21599/0.0/0.7/2;Soft|5|-3.0|31/-12.0/1.0/4 59/-3.33/0.7/2 140/-5.0/1.0/2 225/-4.8/1.2/2 400/-3.0/1.0/2 787/-2.23/1.0/2 2397/-0.49/1.5/2 4834/-0.1/2.0/2 8045/-8.98/2.0/2 13256/-1.82/0.7/2;Classic|6|-3.0|24/-6.87/1.0/4 49/2.8/0.7/2 140/-5.0/1.0/2 220/-6.55/1.2/2 698/-7.09/1.0/2 846/0.87/1.0/2 2142/0.56/1.5/2 5028/3.53/2.0/2 7955/-4.29/2.0/2 21599/0.0/0.7/2", ""),
    ),
    QcyModel(
        32884, "QCY MeloBuds N20", listOf("QCY MeloBuds N20"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Default|1|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Pop|2|-8.5|24/-9.5/1.2/4 43/-1.5/0.6/2 150/-10.8/0.79/2 385/1.0/0.8/2 3000/4.0/1.0/2 5600/-5.0/1.5/2 8800/6.0/1.5/2 13500/5.0/1.5/3 1700/-1.6/1.1/2;Heavy Bass|3|-8.5|24/-2.5/1.5/4 43/9.0/0.5/2 150/-11.5/0.77/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Rock|4|-8.5|24/-3.6/1.5/4 43/5.0/0.5/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/2.0/1.0/2 5600/-3.0/1.5/2 8800/5.0/1.5/2 1450/4.0/1.0/3 1600/-2.0/1.3/2;Soft|5|-7.0|24/-10.5/1.3/4 43/-3.0/0.6/2 150/-9.5/0.72/2 350/-6.0/0.6/2 3000/2.0/1.0/2 5600/-6.0/1.5/2 8700/5.5/2.0/2 1600/-1.5/1.5/2;Classic|6|-8.5|24/-4.8/1.5/4 43/4.0/0.5/2 150/-10.8/0.79/2 335/-1.0/0.8/2 3000/4.5/1.3/2 5600/2.0/1.5/2 8800/8.0/1.5/2 10600/-6.0/1.0/2", ""),
    ),
    QcyModel(
        32885, "QCY T13 Plus", listOf("QCY T13 Plus"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x09, "game_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Default|1|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Pop|2|-8.5|24/-9.5/1.2/4 43/-1.5/0.6/2 150/-10.8/0.79/2 385/1.0/0.8/2 3000/4.0/1.0/2 5600/-5.0/1.5/2 8800/6.0/1.5/2 13500/5.0/1.5/3 1700/-1.6/1.1/2;Heavy Bass|3|-8.5|24/-2.5/1.5/4 43/9.0/0.5/2 150/-11.5/0.77/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Rock|4|-8.5|24/-3.6/1.5/4 43/5.0/0.5/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/2.0/1.0/2 5600/-3.0/1.5/2 8800/5.0/1.5/2 1450/4.0/1.0/3 1600/-2.0/1.3/2;Soft|5|-7.0|24/-10.5/1.3/4 43/-3.0/0.6/2 150/-9.5/0.72/2 350/-6.0/0.6/2 3000/2.0/1.0/2 5600/-6.0/1.5/2 8700/5.5/2.0/2 1600/-1.5/1.5/2;Classic|6|-8.5|24/-4.8/1.5/4 43/4.0/0.5/2 150/-10.8/0.79/2 335/-1.0/0.8/2 3000/4.5/1.3/2 5600/2.0/1.5/2 8800/8.0/1.5/2 10600/-6.0/1.0/2", ""),
    ),
    QcyModel(
        32886, "QCY MeloBuds A30", listOf("QCY MeloBuds A30"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x23, "ldac"), QcySetting(0x27, "dynamic_eq")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|20/-11.0/0.8/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Default|1|-15.0|20/-11.0/0.8/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Pop|2|-15.0|20/-11.0/0.8/2 160/-15.0/0.45/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5 55/-4.0/0.5/2;Heavy Bass|3|-15.0|20/-6.0/0.8/2 160/-12.0/0.6/2 750/-2.0/1.0/2 350/-1.0/1.0/2 2900/9.5/0.8/2 8000/1.5/3.0/2 10000/3.5/1.5/5;Rock|4|-15.0|20/-4.0/0.8/2 160/-17.0/0.9/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/6.0/1.5/2 10000/6.0/1.5/5;Soft|5|-15.0|20/-14.0/0.45/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/9.0/0.8/2 8000/2.0/3.0/2 10000/6.0/1.5/5;Classic|6|-15.0|20/-1.0/0.6/2 160/-9.0/0.5/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Game|13|-15.0|20/-14.0/0.45/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/2.5/3.0/2 10000/2.0/1.5/5 12275/4.0/2.0/2 1750/2.0/1.0/2", ""),
    ),
    QcyModel(
        32887, "QCY T13 Pro", listOf("QCY T13 Pro"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|25/-6.6/1.5/4 43/1.2/0.75/2 145/-11.0/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.0/1.5/2 10500/5.5/0.8/3;Default|1|-8.5|25/-6.6/1.5/4 43/1.2/0.75/2 145/-11.0/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.0/1.5/2 10500/5.5/0.8/3;Pop|2|-8.5|25/-7.5/1.5/4 40/-1.1/0.85/2 146/-10.6/0.76/2 695/3.5/0.5/2 2300/4.8/0.9/2 5600/-2.8/1.5/2 11500/4.5/1.0/3 8000/-3.0/2.5/2;Heavy Bass|3|-8.5|25/-5.0/1.5/4 43/7.8/0.43/2 142/-13.5/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.5/1.2/2 10500/2.0/0.9/3;Rock|4|-8.5|25/-4.3/1.3/4 43/4.0/0.6/2 145/-10.0/0.7/2 455/1.5/0.7/2 2250/5.2/1.0/2 5200/-3.0/2.0/2 9500/8.5/0.5/3 1000/-1.1/0.8/2;Soft|5|-7.0|25/-9.0/1.3/4 43/-2.0/0.6/2 142/-9.5/0.7/2 335/-3.8/0.53/2 2170/5.5/0.9/2 5600/-6.0/1.5/2 8700/-1.0/1.7/2 1300/-1.3/1.2/2;Classic|6|-8.5|24/-5.2/1.5/4 43/3.0/0.55/2 149/-10.5/0.73/2 485/3.3/0.52/2 2300/4.5/1.2/2 4500/-0.5/1.0/2 13000/8.2/0.65/2;Game|13|-8.5|22/-5.5/1.5/4 43/3.5/0.52/2 145/-10.5/0.79/2 315/-1.5/0.7/2 2200/4.5/1.0/2 5600/-2.0/1.7/2 8800/6.0/1.0/2 12500/6.0/1.1/3 1750/-0.8/1.3/2", ""),
    ),
    QcyModel(
        32889, "QCY MeloBuds N20 Pro", listOf("QCY MeloBuds N20 Pro"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x23, "ldac"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Default|1|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Pop|2|-8.5|24/-9.5/1.2/4 43/-1.5/0.6/2 150/-10.8/0.79/2 385/1.0/0.8/2 3000/4.0/1.0/2 5600/-5.0/1.5/2 8800/6.0/1.5/2 13500/5.0/1.5/3 1700/-1.6/1.1/2;Heavy Bass|3|-8.5|24/-2.5/1.5/4 43/9.0/0.5/2 150/-11.5/0.77/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Rock|4|-8.5|24/-3.6/1.5/4 43/5.0/0.5/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/2.0/1.0/2 5600/-3.0/1.5/2 8800/5.0/1.5/2 1450/4.0/1.0/3 1600/-2.0/1.3/2;Soft|5|-7.0|24/-10.5/1.3/4 43/-3.0/0.6/2 150/-9.5/0.72/2 350/-6.0/0.6/2 3000/2.0/1.0/2 5600/-6.0/1.5/2 8700/5.5/2.0/2 1600/-1.5/1.5/2;Classic|6|-8.5|24/-4.8/1.5/4 43/4.0/0.5/2 150/-10.8/0.79/2 335/-1.0/0.8/2 3000/4.5/1.3/2 5600/2.0/1.5/2 8800/8.0/1.5/2 10600/-6.0/1.0/2;Game|13|-8.5|22/-6.8/1.5/4 43/3.5/0.52/2 150/-10.7/0.79/2 265/-1.0/0.8/2 3000/4.0/1.0/2 5600/-2.0/1.7/2 8800/8.0/1.0/2 13500/5.0/1.1/3 1750/-0.8/1.3/2", ""),
    ),
    QcyModel(
        32890, "QCY Crossky C50i", listOf("QCY Crossky C50i"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(),
        touch = QcyTouch(listOf("single", "double", "triple"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "game_mode")), balance = true, settings = listOf(QcySetting(0x24, "multipoint"), QcySetting(0x40, "adaptive_volume"), QcySetting(0x23, "ldac"), QcySetting(0x09, "game_mode")), sleepTimer = true, fitTest = false, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic"), "", "Spatial sound effects|10|0.0|600/-1.0/0.7/2 260/-2.0/2.0/2 85/2.0/0.7/2 4500/-2.0/2.0/2 10000/-6.0/1.5/2 3000/-2.0/1.0/2 5000/-3.0/4.0/2 3000/-4.0/4.0/2 1500/-4.0/2.0/2 50/2.0/0.0/7;Default|1|0.0|600/-1.0/0.7/2 260/-2.0/2.0/2 85/2.0/0.7/2 4500/-2.0/2.0/2 10000/-6.0/1.5/2 3000/-2.0/1.0/2 5000/-3.0/4.0/2 3000/-4.0/4.0/2 1500/-4.0/2.0/2 50/2.0/0.0/7;Pop|2|-2.0|4800/-4.5/3.5/2 3800/-5.0/0.7/2 1050/2.0/0.9/2 8000/-3.0/0.9/2 12000/-5.0/3.0/2 50/0.0/0.7/0 180/-3.0/2.0/2 3000/-8.0/0.7/2;Heavy Bass|3|0.0|55/2.0/1.0/2 260/-3.0/2.0/2 85/4.0/0.7/2 4500/-2.0/2.0/2 10000/-6.0/1.5/2 3000/-2.0/1.0/2 5000/-3.0/4.0/2 3000/-4.0/4.0/2 1500/-4.0/2.0/2 40/2.0/0.0/7;Rock|4|0.0|50/0.0/0.75/0 400/-2.0/1.0/2 5109/-2.0/3.0/2 2800/-12.0/1.6/2 1100/-4.0/0.6/2 4800/-6.0/3.5/2 8000/-3.0/4.0/2 4507/-3.0/3.0/2 11760/-12.0/3.0/2 80/2.0/1.0/2;Soft|5|0.0|5000/-5.5/3.0/2 3800/-9.0/0.7/2 400/-3.0/0.6/2 1050/-2.0/0.9/2 8000/-3.0/0.9/2 12000/-4.0/3.0/2 50/0.0/0.7/0 3000/-2.0/2.0/2 250/1.0/0.7/2;Classic|6|0.0|5000/-3.5/3.0/2 3800/-3.0/0.9/2 400/-3.0/0.6/2 1050/-5.0/0.6/2 8000/-3.0/0.9/2 12000/-4.0/3.0/2 50/0.0/0.7/0 3000/-8.0/3.0/2 250/2.0/1.0/2", ""),
    ),
    QcyModel(
        32891, "QCY MeloBuds N65", listOf("QCY MeloBuds N65"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x23, "ldac"), QcySetting(0x27, "dynamic_eq")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Default|1|-12.0|20/-11.0/0.8/2 150/-12.5/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2;Pop|2|-12.0|20/-14.0/0.8/2 150/-15.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/-2.5/0.7/2;Heavy Bass|3|-12.0|20/-8.0/0.8/2 150/-11.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/7.0/0.8/2 8000/4.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Rock|4|-12.0|20/-8.0/0.8/2 150/-15.0/0.6/2 750/-2.0/1.5/2 320/-3.0/1.0/2 2900/9.5/0.8/2 8000/4.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Soft|5|-12.0|20/-13.0/0.8/2 150/-15.0/0.4/2 750/0.0/1.5/2 320/-2.0/1.0/2 2900/6.5/0.8/2 2000/2.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/-1.5/0.7/2;Classic|6|-12.0|20/-8.0/0.8/2 150/-11.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Game|13|-12.0|20/-11.0/0.8/2 150/-14.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/11.0/0.8/2 2000/2.0/1.0/2 10000/6.0/1.5/5 6000/-1.0/3.0/2 50/-1.5/1.0/2", ""),
    ),
    QcyModel(
        32892, "QCY HT20 MeloBuds NEO BT6", listOf("QCY HT20 MeloBuds NEO BT6"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Default|1|-8.5|24/-6.6/1.5/4 43/2.0/0.72/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Pop|2|-8.5|24/-9.5/1.2/4 43/-1.5/0.6/2 150/-10.8/0.79/2 385/1.0/0.8/2 3000/4.0/1.0/2 5600/-5.0/1.5/2 8800/6.0/1.5/2 13500/5.0/1.5/3 1700/-1.6/1.1/2;Heavy Bass|3|-8.5|24/-2.5/1.5/4 43/9.0/0.5/2 150/-11.5/0.77/2 455/1.5/0.8/2 3000/5.0/1.0/2 5600/-3.0/1.5/2 8800/6.0/1.5/2 13500/4.0/1.1/3;Rock|4|-8.5|24/-3.6/1.5/4 43/5.0/0.5/2 150/-10.8/0.79/2 455/1.5/0.8/2 3000/2.0/1.0/2 5600/-3.0/1.5/2 8800/5.0/1.5/2 1450/4.0/1.0/3 1600/-2.0/1.3/2;Soft|5|-7.0|24/-10.5/1.3/4 43/-3.0/0.6/2 150/-9.5/0.72/2 350/-6.0/0.6/2 3000/2.0/1.0/2 5600/-6.0/1.5/2 8700/5.5/2.0/2 1600/-1.5/1.5/2;Classic|6|-8.5|24/-4.8/1.5/4 43/4.0/0.5/2 150/-10.8/0.79/2 335/-1.0/0.8/2 3000/4.5/1.3/2 5600/2.0/1.5/2 8800/8.0/1.5/2 10600/-6.0/1.0/2;Game|13|-8.5|22/-6.8/1.5/4 43/3.5/0.52/2 150/-10.7/0.79/2 265/-1.0/0.8/2 3000/4.0/1.0/2 5600/-2.0/1.7/2 8800/8.0/1.0/2 13500/5.0/1.1/3 1750/-0.8/1.3/2", ""),
    ),
    QcyModel(
        32893, "QCY MeloBuds A30", listOf("QCY MeloBuds A30"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x2A, "wind_detection"), QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x23, "ldac"), QcySetting(0x27, "dynamic_eq")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|20/-11.0/0.8/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Default|1|-15.0|20/-11.0/0.8/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Pop|2|-15.0|20/-11.0/0.8/2 160/-15.0/0.45/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5 55/-4.0/0.5/2;Heavy Bass|3|-15.0|20/-6.0/0.8/2 160/-12.0/0.6/2 750/-2.0/1.0/2 350/-1.0/1.0/2 2900/9.5/0.8/2 8000/1.5/3.0/2 10000/3.5/1.5/5;Rock|4|-15.0|20/-4.0/0.8/2 160/-17.0/0.9/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/6.0/1.5/2 10000/6.0/1.5/5;Soft|5|-15.0|20/-14.0/0.45/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/9.0/0.8/2 8000/2.0/3.0/2 10000/6.0/1.5/5;Classic|6|-15.0|20/-1.0/0.6/2 160/-9.0/0.5/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/3.0/3.0/2 10000/6.0/1.5/5;Game|13|-15.0|20/-14.0/0.45/2 160/-15.0/0.6/2 750/-3.0/1.0/2 350/-2.0/1.0/2 2900/12.5/0.8/2 8000/2.5/3.0/2 10000/2.0/1.5/5 12275/4.0/2.0/2 1750/2.0/1.0/2", ""),
    ),
    QcyModel(
        32894, "QCY MeloBuds N65", listOf("QCY MeloBuds N65"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030100, 0x030106, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint"), QcySetting(0x23, "ldac"), QcySetting(0x27, "dynamic_eq")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Default|1|-12.0|20/-11.0/0.8/2 150/-12.5/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2;Pop|2|-12.0|20/-14.0/0.8/2 150/-15.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/-2.5/0.7/2;Heavy Bass|3|-12.0|20/-8.0/0.8/2 150/-11.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/7.0/0.8/2 8000/4.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Rock|4|-12.0|20/-8.0/0.8/2 150/-15.0/0.6/2 750/-2.0/1.5/2 320/-3.0/1.0/2 2900/9.5/0.8/2 8000/4.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Soft|5|-12.0|20/-13.0/0.8/2 150/-15.0/0.4/2 750/0.0/1.5/2 320/-2.0/1.0/2 2900/6.5/0.8/2 2000/2.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/-1.5/0.7/2;Classic|6|-12.0|20/-8.0/0.8/2 150/-11.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/9.5/0.8/2 2000/1.0/2.0/2 10000/6.0/1.5/5 6000/-3.0/3.0/2 50/3.0/0.7/2;Game|13|-12.0|20/-11.0/0.8/2 150/-14.0/0.4/2 750/-1.0/1.5/2 320/-2.0/1.0/2 2900/11.0/0.8/2 2000/2.0/1.0/2 10000/6.0/1.5/5 6000/-1.0/3.0/2 50/-1.5/1.0/2", ""),
    ),
    QcyModel(
        36977, "QCY T13 PRO ANC BT6", listOf("QCY T13 PRO ANC BT6"), "jieli", QcyProtocol.JIELI_CUSTOM,
        io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, anc = listOf(QcyNoiseMode("cancelling", 0x010100, 0x01FFFF, 0x010102, listOf(QcyScene("adaptive", 0x010500, 0x010500), QcyScene("noisy", 0x010100, 0x010102), QcyScene("commuting", 0x010200, 0x010202), QcyScene("indoor", 0x010300, 0x010302), QcyScene("anti_wind", 0x010400, 0x010400)), strength = false), QcyNoiseMode("transparency", 0x030104, 0x030104, 0x030104, listOf(), strength = false), QcyNoiseMode("off", 0x020000, 0x020000, 0x020000, listOf(), strength = false)),
        touch = QcyTouch(listOf("single", "double", "triple", "hold"), listOf("none", "play_pause", "previous", "next", "voice_assistant", "volume_up", "volume_down", "noise_control"), mapOf(11 to "noise_control")), balance = true, settings = listOf(QcySetting(0x10, "sleep_mode"), QcySetting(0x24, "multipoint")), sleepTimer = true, fitTest = true, jieliNoise = false,
        eq = QcyEqSpec(10, 8, listOf(31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000), listOf("Spatial sound effects", "Default", "Pop", "Heavy Bass", "Rock", "Soft", "Classic", "Game"), "", "Spatial sound effects|10|-8.5|25/-6.6/1.5/4 43/1.2/0.75/2 145/-11.0/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.0/1.5/2 10500/5.5/0.8/3;Default|1|-8.5|25/-6.6/1.5/4 43/1.2/0.75/2 145/-11.0/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.0/1.5/2 10500/5.5/0.8/3;Pop|2|-8.5|25/-7.5/1.5/4 40/-1.1/0.85/2 146/-10.6/0.76/2 695/3.5/0.5/2 2300/4.8/0.9/2 5600/-2.8/1.5/2 11500/4.5/1.0/3 8000/-3.0/2.5/2;Heavy Bass|3|-8.5|25/-5.0/1.5/4 43/7.8/0.43/2 142/-13.5/0.7/2 455/2.0/0.7/2 2300/5.7/0.9/2 5600/-3.5/1.2/2 10500/2.0/0.9/3;Rock|4|-8.5|25/-4.3/1.3/4 43/4.0/0.6/2 145/-10.0/0.7/2 455/1.5/0.7/2 2250/5.2/1.0/2 5200/-3.0/2.0/2 9500/8.5/0.5/3 1000/-1.1/0.8/2;Soft|5|-7.0|25/-9.0/1.3/4 43/-2.0/0.6/2 142/-9.5/0.7/2 335/-3.8/0.53/2 2170/5.5/0.9/2 5600/-6.0/1.5/2 8700/-1.0/1.7/2 1300/-1.3/1.2/2;Classic|6|-8.5|24/-5.2/1.5/4 43/3.0/0.55/2 149/-10.5/0.73/2 485/3.3/0.52/2 2300/4.5/1.2/2 4500/-0.5/1.0/2 13000/8.2/0.65/2;Game|13|-8.5|22/-5.5/1.5/4 43/3.5/0.52/2 145/-10.5/0.79/2 315/-1.5/0.7/2 2200/4.5/1.0/2 5600/-2.0/1.7/2 8800/6.0/1.0/2 12500/6.0/1.1/3 1750/-0.8/1.3/2", ""),
    ),
)
}

/** Every model in data/qcy/devices.json. */
internal val QCY_MODELS: List<QcyModel> = QcyModelGroup0.MODELS + QcyModelGroup1.MODELS + QcyModelGroup2.MODELS + QcyModelGroup3.MODELS + QcyModelGroup4.MODELS + QcyModelGroup5.MODELS + QcyModelGroup6.MODELS + QcyModelGroup7.MODELS + QcyModelGroup8.MODELS + QcyModelGroup9.MODELS
