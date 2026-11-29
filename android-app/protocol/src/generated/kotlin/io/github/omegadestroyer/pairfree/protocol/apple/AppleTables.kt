// Generated from data/apple by the generateAppleTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.apple

/** The channel and the fixed packets of Apple's accessory protocol (data/apple/commands.json). */
public object AppleWire {
    /** The L2CAP channel (PSM) the AirPods listen on. */
    public const val PSM: Int = 4097
    /** The service AirPods and Apple-chip Beats list, by which a paired device is known as one. */
    public const val SERVICE_UUID: String = "74ec2172-0bad-4d01-8f77-997b2be0722a"
    public val HEADER: ByteArray get() = byteArrayOf(0x04.toByte(), 0x00.toByte(), 0x04.toByte(), 0x00.toByte())
    /** Sent first, whole; the AirPods answer nothing before it. */
    public val HANDSHAKE: ByteArray get() = byteArrayOf(0x00.toByte(), 0x00.toByte(), 0x04.toByte(), 0x00.toByte(), 0x01.toByte(), 0x00.toByte(), 0x02.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte())
    /** The opcode and data that switch on features Apple keeps to its own devices. */
    public val FEATURE_FLAGS: ByteArray get() = byteArrayOf(0x4D.toByte(), 0x00.toByte(), 0xD7.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte(), 0x00.toByte())
    /** The opcode and data that ask for notifications: battery, ear detection, settings. */
    public val NOTIFICATIONS: ByteArray get() = byteArrayOf(0x0F.toByte(), 0x00.toByte(), 0xFF.toByte(), 0xFF.toByte(), 0xFF.toByte(), 0xFF.toByte())
    public const val ON: Int = 1
    public const val OFF: Int = 2
}

/** The opcodes PairFree reads (data/apple/commands.json). */
public object AppleOpcode {
    public const val BATTERY: Int = 0x04
    public const val EAR_DETECTION: Int = 0x06
    public const val CONTROL: Int = 0x09
    public const val INFORMATION: Int = 0x1D
    public const val CONVERSATION_AWARENESS: Int = 0x4B
    public const val CUSTOM_EQ: Int = 0x63
    /** Opcodes PairFree never sends: smart routing, which takes the AirPods over from other devices; sends a device's address; head tracking; renames the AirPods; asks for the AirPods' keys. */
    public val NEVER_SEND: Set<Int> = setOf(0x10, 0x14, 0x17, 0x1A, 0x30)
}

/** Control command ids (opcode 09) and the values of those with named ones (data/apple/commands.json). */
public object AppleControl {
    public const val LISTENING_MODE: Int = 0x0D
    public const val EAR_DETECTION: Int = 0x0A
    public const val PRESS_SPEED: Int = 0x17
    public const val HOLD_DURATION: Int = 0x18
    public const val ONE_BUD_ANC: Int = 0x1B
    public const val VOLUME_SWIPE_LENGTH: Int = 0x23
    public const val VOLUME_SWIPE: Int = 0x25
    public const val PERSONALIZED_VOLUME: Int = 0x26
    public const val CONVERSATION_AWARENESS: Int = 0x28
    public const val ADAPTIVE_LEVEL: Int = 0x2E
    public const val ALLOW_OFF: Int = 0x34
    public const val MIC_MODE: Int = 0x01
    public const val LISTENING_MODE_CONFIGS: Int = 0x1A
    public const val CHIME_VOLUME: Int = 0x1F
    public const val CALL_MANAGEMENT: Int = 0x24
    public const val SLEEP_DETECTION: Int = 0x35
    public const val CROWN_REVERSED: Int = 0x1C
    public const val IN_CASE_TONE: Int = 0x31
    /** Control commands PairFree never sends: owns the connection; connect automatically; allow auto connect; temporary pairing. */
    public val NEVER_SEND: Set<Int> = setOf(0x06, 0x20, 0x36, 0x3A)
    public val VALUES: Map<Int, Map<Int, String>> = mapOf(
        0x0D to mapOf(1 to "off", 2 to "anc", 3 to "transparency", 4 to "adaptive"),
        0x17 to mapOf(0 to "default", 1 to "slower", 2 to "slowest"),
        0x18 to mapOf(0 to "default", 1 to "shorter", 2 to "shortest"),
        0x23 to mapOf(0 to "default", 1 to "longer", 2 to "longest"),
        0x01 to mapOf(0 to "automatic", 1 to "right", 2 to "left"),
    )
    public val SWITCHES: Set<Int> = setOf(0x0A, 0x1B, 0x25, 0x26, 0x28, 0x34, 0x35, 0x1C, 0x31)
}

/** Every model in data/apple/devices.json. */
internal val APPLE_MODELS: List<AppleModel> = listOf(
    AppleModel("AirPods (1st generation)", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A1523", "A1722"), 0x2002, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods (2nd generation)", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A2032", "A2031"), 0x200F, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods (3rd generation)", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A2565", "A2564"), 0x2013, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods 4", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3053", "A3050", "A3054"), 0x2019, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods 4 with Active Noise Cancellation", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3056", "A3055", "A3057"), 0x201B, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods 5", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3531", "A3532", "A3533"), 0x2036, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods 5 with Wireless Charging Case", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3439", "A3440", "A3441"), 0x2030, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Pro", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A2084", "A2083"), 0x200E, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Pro 2 (Lightning)", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A2931", "A2699", "A2698"), 0x2014, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Pro 2 (USB-C)", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3047", "A3048", "A3049"), 0x2024, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Pro 3", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf("A3063", "A3064", "A3065"), 0x2027, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Max", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x200A, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Max (USB-C)", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x201F, adaptive = false, b2p = false, bcd = false, features = listOf()),
    AppleModel("AirPods Max 2", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf("A3454"), 0x202D, adaptive = true, b2p = false, bcd = false, features = listOf()),
    AppleModel("Powerbeats3", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2003, adaptive = false, b2p = false, bcd = true, features = listOf("ExploreFeatures")),
    AppleModel("Powerbeats4", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x200D, adaptive = false, b2p = true, bcd = false, features = listOf("BatteryPolling", "ActionToStartUpdate", "Personalization", "ExploreFeatures")),
    AppleModel("Powerbeats Pro", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x200B, adaptive = false, b2p = true, bcd = false, features = listOf("ShowGuideOnFirstRun", "InEarDetection", "Untethered", "ActionToStartUpdate", "ExploreFeatures", "Microphone", "ToneVolume", "EndCallControl", "FullSetSerialNumbers", "EndCallControlV2")),
    AppleModel("Powerbeats Pro 2", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x201D, adaptive = false, b2p = true, bcd = false, features = listOf("ActionToStartUpdate", "Untethered", "ANC", "Transparency", "SealTest", "InvertedUARPService", "FirmwareTransferOverGatt", "FullSetSerialNumbers", "HeartRateSensor", "CustomNotificationImage", "ExploreFeatures", "GAPARequired", "MtuExtraSize", "ShowGuideOnFirstRun", "ShowGuideOnFirstRunAnimated", "ButtonModeAssistantANC", "InCaseTones", "ToneVolume", "EndCallControlV2", "Microphone", "OneBudAnc", "InEarDetection", "EarTips")),
    AppleModel("Powerbeats Fit", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x202F, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "InEarDetection", "Microphone", "Untethered", "Transparency", "ActionToStartUpdate", "Location", "BudsInEarAnc", "OneBudAnc", "SerialNumberFallback", "ButtonModeAdvanced", "ShowGuideOnFirstRun", "CustomNotificationImage", "ExploreFeatures", "EarTips")),
    AppleModel("BeatsX", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2005, adaptive = false, b2p = false, bcd = true, features = listOf("ExploreFeatures")),
    AppleModel("Beats Flex", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2010, adaptive = false, b2p = false, bcd = true, features = listOf("AutoPlay", "AutoAnswer", "ExploreFeatures", "MagneticBuds")),
    AppleModel("Beats Fit Pro", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2012, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "InEarDetection", "Microphone", "Untethered", "Transparency", "ActionToStartUpdate", "SealTest", "Location", "BudsInEarAnc", "OneBudAnc", "SerialNumberFallback", "ButtonModeAdvanced", "ShowGuideOnFirstRun", "CustomNotificationImage", "ExploreFeatures", "EarTips", "CachedButtonModeAdvanced", "ToneVolume", "EndCallControl", "FullSetSerialNumbers", "EndCallControlV2")),
    AppleModel("Beats Studio Buds", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2011, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "ButtonMode", "Untethered", "FirmwareTransferOverGatt", "Transparency", "ActionToStartUpdate", "FastPair", "Mediatek", "ShowGuideOnFirstRun", "CustomNotificationImage", "ExploreFeatures", "ButtonModeAdvanced", "FullSetSerialNumbers")),
    AppleModel("Beats Studio Buds +", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2016, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "ButtonModeAdvanced", "Untethered", "FirmwareTransferOverGatt", "Transparency", "ActionToStartUpdate", "FastPair", "Mediatek", "ShowGuideOnFirstRun", "CustomNotificationImage", "ExploreFeatures", "Battery", "Details", "Firmware", "Register", "Rename", "EndCallControl", "Microphone")),
    AppleModel("Beats Solo Buds", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS, listOf(), 0x2026, adaptive = false, b2p = true, bcd = false, features = listOf("ActionToStartUpdate", "FastPair", "FirmwareTransferOverGatt", "Mediatek", "Untethered", "ExploreFeatures", "CustomNotificationImage", "PassiveCase", "ButtonModeBasic", "ShowGuideOnFirstRun", "InCaseTones")),
    AppleModel("Beats Solo3", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x2006, adaptive = false, b2p = false, bcd = true, features = listOf("ExploreFeatures")),
    AppleModel("Beats Solo Pro", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x200C, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "Transparency", "RetrieveBatteryOnShow", "ActionToStartUpdate", "Personalization", "ExploreFeatures")),
    AppleModel("Beats Solo 4", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x2025, adaptive = false, b2p = true, bcd = false, features = listOf("ActionToStartUpdate", "FastPair", "FirmwareTransferOverGatt", "Mediatek", "ExploreFeatures")),
    AppleModel("Beats Studio3", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x2009, adaptive = false, b2p = false, bcd = true, features = listOf("ANC", "ExploreFeatures")),
    AppleModel("Beats Studio Pro", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES, listOf(), 0x2017, adaptive = false, b2p = true, bcd = false, features = listOf("ANC", "FirmwareTransferOverGatt", "Transparency", "FastPair", "SerialNumberFallback", "Mediatek", "ExploreFeatures", "EndCallControl", "ListeningModeRotation")),
)
