// Generated from data/bose by the generateBoseTables task. Do not edit.
package io.github.omegadestroyer.pairfree.protocol.bose

/** BMAP operators (data/bose/commands.json), the low four bits of a packet's third byte. */
public object BoseOperator {
    public const val SET: Int = 0
    public const val GET: Int = 1
    public const val SETGET: Int = 2
    public const val STATUS: Int = 3
    public const val ERROR: Int = 4
    public const val START: Int = 5
    public const val RESULT: Int = 6
    public const val PROCESSING: Int = 7
}

/**
 * Bose's BMAP functions (data/bose/commands.json), each as its function block shifted left by 8 and its
 * function: [block] and [function] take them apart.
 */
public object BoseFunction {
    public const val PRODUCT_INFO_FBLOCK_INFO: Int = 0x0000
    public const val PRODUCT_INFO_BMAP_VERSION: Int = 0x0001
    public const val PRODUCT_INFO_ALL_FBLOCKS: Int = 0x0002
    public const val PRODUCT_INFO_PRODUCT_ID_VARIANTS: Int = 0x0003
    public const val PRODUCT_INFO_GET_ALL_FUNCTIONS: Int = 0x0004
    public const val PRODUCT_INFO_FIRMWARE_VERSION: Int = 0x0005
    public const val PRODUCT_INFO_MAC_ADDRESS: Int = 0x0006
    public const val PRODUCT_INFO_SERIAL_NUMBER: Int = 0x0007
    public const val PRODUCT_INFO_DATE_OF_MANUFACTURE: Int = 0x0008
    public const val PRODUCT_INFO_BOARD_SERIAL_NUMBER: Int = 0x0009
    public const val PRODUCT_INFO_HARDWARE_REVISION: Int = 0x000A
    public const val PRODUCT_INFO_COMPONENT_DEVICES: Int = 0x000B
    public const val PRODUCT_INFO_GUID: Int = 0x000C
    public const val PRODUCT_INFO_PRODUCT_SALES_REGION: Int = 0x000D
    public const val PRODUCT_INFO_PRODUCT_MARKING: Int = 0x000E
    public const val PRODUCT_INFO_ORIGINAL_PRODUCT_NAME: Int = 0x000F
    public const val PRODUCT_INFO_UNIFIED_COMMUNICATIONS_CONFIG: Int = 0x0010
    public const val PRODUCT_INFO_COMPONENT_ID: Int = 0x0011
    public const val PRODUCT_INFO_EARBUD_MODE: Int = 0x0012
    public const val PRODUCT_INFO_PEER_ID: Int = 0x0013
    public const val PRODUCT_INFO_MAC_ADDRESS_FOR_ROLE: Int = 0x0014
    public const val PRODUCT_INFO_MAC_ADDRESS_FOR_COMPONENT: Int = 0x0015
    public const val PRODUCT_INFO_BONDED_GROUP_SUPPORT: Int = 0x0016
    public const val PRODUCT_INFO_LE_AUDIO_SUPPORTED: Int = 0x0017
    public const val SETTINGS_FBLOCK_INFO: Int = 0x0100
    public const val SETTINGS_GET_ALL: Int = 0x0101
    public const val SETTINGS_PRODUCT_NAME: Int = 0x0102
    public const val SETTINGS_VOICE_PROMPTS: Int = 0x0103
    public const val SETTINGS_STANDBY_TIMER: Int = 0x0104
    public const val SETTINGS_CNC: Int = 0x0105
    public const val SETTINGS_ANR: Int = 0x0106
    public const val SETTINGS_RANGE_CONTROL: Int = 0x0107
    public const val SETTINGS_ALERTS: Int = 0x0108
    public const val SETTINGS_BUTTONS: Int = 0x0109
    public const val SETTINGS_MULTIPOINT: Int = 0x010A
    public const val SETTINGS_SIDETONE: Int = 0x010B
    public const val SETTINGS_SETUP_COMPLETE: Int = 0x010C
    public const val SETTINGS_CONVERSATION_MODE: Int = 0x010D
    public const val SETTINGS_CNC_PERSISTENCE: Int = 0x010E
    public const val SETTINGS_CNC_PRESETS: Int = 0x010F
    public const val SETTINGS_ON_HEAD_DETECTION: Int = 0x0110
    public const val SETTINGS_LED_BRIGHTNESS: Int = 0x0113
    public const val SETTINGS_MOTION_INACTIVITY_AUTO_OFF: Int = 0x0114
    public const val SETTINGS_FLIP_TO_OFF: Int = 0x0116
    public const val SETTINGS_AUTO_PLAY_PAUSE: Int = 0x0118
    public const val SETTINGS_TEAMS_BUTTON_MODE: Int = 0x011A
    public const val SETTINGS_AUTO_ANSWER: Int = 0x011B
    public const val SETTINGS_VOLUME_CONTROL: Int = 0x011C
    public const val SETTINGS_AUTO_AWARE_MODE: Int = 0x011D
    public const val SETTINGS_SOURCE_BARGE_IN: Int = 0x011E
    public const val SETTINGS_AUTO_VOLUME_LEVEL: Int = 0x0120
    public const val SETTINGS_GROUPING: Int = 0x0121
    public const val SETTINGS_DISABLE_CAPTOUCH: Int = 0x0122
    public const val SETTINGS_LE_AUDIO_CONTROL: Int = 0x0125
    public const val SETTINGS_LE_AUDIO_BROADCAST_CONFIG: Int = 0x0126
    public const val SETTINGS_HEAD_GESTURE: Int = 0x0127
    public const val SETTINGS_LEA_GROUPING: Int = 0x0129
    public const val SETTINGS_LEA_GROUP_MEMBER: Int = 0x012F
    public const val STATUS_FBLOCK_INFO: Int = 0x0200
    public const val STATUS_GET_ALL: Int = 0x0201
    public const val STATUS_BATTERY_LEVEL: Int = 0x0202
    public const val STATUS_AUX_CABLE_DETECTION: Int = 0x0203
    public const val STATUS_MICROPHONE_LEVEL: Int = 0x0204
    public const val STATUS_CHARGER_DETECT: Int = 0x0205
    public const val STATUS_PRESET: Int = 0x0206
    public const val STATUS_NETWORK_UP: Int = 0x0207
    public const val STATUS_CRASH_DATA: Int = 0x0208
    public const val STATUS_IN_EAR: Int = 0x0209
    public const val STATUS_CHARGING_CASE_LID: Int = 0x020A
    public const val STATUS_UNIFIED_COMMUNICATIONS_LINK: Int = 0x020B
    public const val STATUS_BUTTON: Int = 0x020C
    public const val STATUS_BATTERY_LOG: Int = 0x020D
    public const val STATUS_BATTERY_LOG_RAW: Int = 0x020E
    public const val STATUS_BATTERY_CONDITION: Int = 0x020F
    public const val STATUS_OPERATION_MODE: Int = 0x0210
    public const val STATUS_BATTERY_CAPACITY: Int = 0x0211
    public const val STATUS_PROCESSOR_TEMPERATURE: Int = 0x0212
    public const val STATUS_MOISTURE_DETECTION: Int = 0x0213
    public const val STATUS_MONOTIME: Int = 0x0214
    public const val STATUS_MIC_MUTE: Int = 0x0215
    public const val FIRMWARE_UPDATE_FUNCTION_BLOCK_INFO: Int = 0x0300
    public const val FIRMWARE_UPDATE_STATE: Int = 0x0301
    public const val FIRMWARE_UPDATE_INIT: Int = 0x0302
    public const val FIRMWARE_UPDATE_DATA_TRANSFER: Int = 0x0303
    public const val FIRMWARE_UPDATE_SYNCHRONIZE: Int = 0x0304
    public const val FIRMWARE_UPDATE_VALIDATE: Int = 0x0305
    public const val FIRMWARE_UPDATE_RUN: Int = 0x0306
    public const val FIRMWARE_UPDATE_RESET: Int = 0x0307
    public const val FIRMWARE_UPDATE_DATA_TRANSFER_WITH_SEQUENCE_NUMBER: Int = 0x0308
    public const val FIRMWARE_UPDATE_DATA_TRANSFER_CRC: Int = 0x0309
    public const val FIRMWARE_UPDATE_SUB_COMPONENT_PROGRESS: Int = 0x030A
    public const val FIRMWARE_UPDATE_COMMIT: Int = 0x030B
    public const val FIRMWARE_UPDATE_ABORT: Int = 0x030C
    public const val FIRMWARE_UPDATE_COUNT: Int = 0x030D
    public const val FIRMWARE_UPDATE_LOG: Int = 0x030E
    public const val FIRMWARE_UPDATE_UPDATE_MODE: Int = 0x030F
    public const val FIRMWARE_UPDATE_DATA_TRANSFER_PROGRESS: Int = 0x0310
    public const val DEVICE_MANAGEMENT_FBLOCK_INFO: Int = 0x0400
    public const val DEVICE_MANAGEMENT_CONNECT: Int = 0x0401
    public const val DEVICE_MANAGEMENT_DISCONNECT: Int = 0x0402
    public const val DEVICE_MANAGEMENT_REMOVE_DEVICE: Int = 0x0403
    public const val DEVICE_MANAGEMENT_LIST_DEVICES: Int = 0x0404
    public const val DEVICE_MANAGEMENT_INFO: Int = 0x0405
    public const val DEVICE_MANAGEMENT_EXTENDED_INFO: Int = 0x0406
    public const val DEVICE_MANAGEMENT_CLEAR_DEVICE_LIST: Int = 0x0407
    public const val DEVICE_MANAGEMENT_PAIRING_MODE: Int = 0x0408
    public const val DEVICE_MANAGEMENT_APP_ADDRESS: Int = 0x0409
    public const val DEVICE_MANAGEMENT_PREPARE_P2P: Int = 0x040A
    public const val DEVICE_MANAGEMENT_P2P_MODE: Int = 0x040B
    public const val DEVICE_MANAGEMENT_ROUTING: Int = 0x040C
    public const val DEVICE_MANAGEMENT_P2P_FEATURES: Int = 0x040D
    public const val DEVICE_MANAGEMENT_FEATURES: Int = 0x040E
    public const val DEVICE_MANAGEMENT_BOSE_PRODUCT: Int = 0x040F
    public const val DEVICE_MANAGEMENT_CONNECTION_PRIORITY: Int = 0x0410
    public const val DEVICE_MANAGEMENT_USER_CAROUSEL_SELECT: Int = 0x0411
    public const val DEVICE_MANAGEMENT_AVAILABLE_TO_CONNECT: Int = 0x0412
    public const val DEVICE_MANAGEMENT_LE_AUDIO_CHECK: Int = 0x0413
    public const val AUDIO_MANAGEMENT_FBLOCK_INFO: Int = 0x0500
    public const val AUDIO_MANAGEMENT_SOURCE: Int = 0x0501
    public const val AUDIO_MANAGEMENT_GET_ALL: Int = 0x0502
    public const val AUDIO_MANAGEMENT_CONTROL: Int = 0x0503
    public const val AUDIO_MANAGEMENT_STATUS: Int = 0x0504
    public const val AUDIO_MANAGEMENT_VOLUME: Int = 0x0505
    public const val AUDIO_MANAGEMENT_NOW_PLAYING: Int = 0x0506
    public const val AUDIO_MANAGEMENT_LATENCY: Int = 0x0507
    public const val AUDIO_MANAGEMENT_CHANNEL_PARAMETER: Int = 0x0508
    public const val AUDIO_MANAGEMENT_SIGNAL_CLIP: Int = 0x0509
    public const val AUDIO_MANAGEMENT_CHANNEL_COUNT: Int = 0x050A
    public const val AUDIO_MANAGEMENT_TONE_MATCH_PRESET: Int = 0x050B
    public const val AUDIO_MANAGEMENT_CHANNEL_PARAMETER_CAPABILITIES: Int = 0x050E
    public const val AUDIO_MANAGEMENT_SPATIAL_AUDIO_MODE: Int = 0x050F
    public const val AUDIO_MANAGEMENT_SPATIAL_AUDIO_STATUS: Int = 0x0510
    public const val AUDIO_MANAGEMENT_SPATIAL_AUDIO_CALIBRATION: Int = 0x0511
    public const val CONTROL_FBLOCK_INFO: Int = 0x0700
    public const val CONTROL_GET_ALL: Int = 0x0701
    public const val CONTROL_CHIRP: Int = 0x0702
    public const val CONTROL_BMAP_ROLE: Int = 0x0703
    public const val CONTROL_POWER: Int = 0x0704
    public const val CONTROL_FACTORY_DEFAULT: Int = 0x0705
    public const val CONTROL_SHIP_MODE: Int = 0x0706
    public const val CONTROL_ANR_ONLY: Int = 0x0707
    public const val CONTROL_MAX_SOURCE_CURRENT: Int = 0x0708
    public const val CONTROL_CHARGING_CASE_LID_STATUS: Int = 0x0709
    public const val CONTROL_CLIENT_INTERACTION: Int = 0x070A
    public const val CONTROL_RESET: Int = 0x070B
    public const val CONTROL_BATTERY_RECOVERY_PENDING: Int = 0x070C
    public const val CONTROL_PREPARE_TO_POWER_OFF: Int = 0x070D
    public const val CONTROL_SECONDARY_PROCESSOR_TEST: Int = 0x070E
    public const val CONTROL_FIT_QUALITY: Int = 0x070F
    public const val NOTIFICATION_FBLOCK_INFO: Int = 0x0900
    public const val NOTIFICATION_RESET: Int = 0x0901
    public const val NOTIFICATION_BY_FBLOCK: Int = 0x0902
    public const val NOTIFICATION_BY_FUNCTION: Int = 0x0903
    public const val HEARING_ASSISTANCE_FBLOCK_INFO: Int = 0x0C00
    public const val HEARING_ASSISTANCE_DIRECTIONALITY: Int = 0x0C03
    public const val HEARING_ASSISTANCE_DIRECTIONALITY_SETTINGS: Int = 0x0C04
    public const val HEARING_ASSISTANCE_NOISE_REDUCTION_CONTROL: Int = 0x0C05
    public const val HEARING_ASSISTANCE_NOISE_REDUCTION_SETTINGS: Int = 0x0C06
    public const val HEARING_ASSISTANCE_WDRC_BAND_DEFINITIONS: Int = 0x0C08
    public const val HEARING_ASSISTANCE_EQ_BAND_DEFINITIONS: Int = 0x0C09
    public const val HEARING_ASSISTANCE_SUBPROCESSOR_VERSION: Int = 0x0C0A
    public const val HEARING_ASSISTANCE_MUTING: Int = 0x0C0B
    public const val HEARING_ASSISTANCE_BOOST_EQ: Int = 0x0C0C
    public const val HEARING_ASSISTANCE_LIMITS: Int = 0x0C0D
    public const val HEARING_ASSISTANCE_SUBPROCESSOR_STATUS: Int = 0x0C0E
    public const val HEARING_ASSISTANCE_MAPPED_SETTINGS_MODE: Int = 0x0C0F
    public const val HEARING_ASSISTANCE_MAPPED_SETTINGS_OFFSET_MODE: Int = 0x0C10
    public const val HEARING_ASSISTANCE_GLOBAL_MUTE: Int = 0x0C11
    public const val HEARING_ASSISTANCE_ALGORITHM_CONTROL: Int = 0x0C12
    public const val HEARING_ASSISTANCE_LIVE_METRICS: Int = 0x0C13
    public const val HEARING_ASSISTANCE_DOFF_AUTO_OFF_TIME: Int = 0x0C14
    public const val HEARING_ASSISTANCE_PRESET_MANAGEMENT: Int = 0x0C15
    public const val DATA_COLLECTION_FBLOCK_INFO: Int = 0x0D00
    public const val DATA_COLLECTION_RECORDS: Int = 0x0D02
    public const val DATA_COLLECTION_UID: Int = 0x0D05
    public const val DATA_COLLECTION_ENABLE: Int = 0x0D06
    public const val DATA_COLLECTION_ONE_RECORD: Int = 0x0D07
    public const val DATA_COLLECTION_CONFIRMATION: Int = 0x0D08
    public const val DATA_COLLECTION_CRASH_LOG: Int = 0x0D09
    public const val DATA_COLLECTION_DELETE_CRASH_LOG: Int = 0x0D0A
    public const val DATA_COLLECTION_CRASH_LOG_WITH_DELAY: Int = 0x0D0C
    public const val HEART_RATE_FBLOCK_INFO: Int = 0x0E00
    public const val HEART_RATE_GET_ALL: Int = 0x0E01
    public const val HEART_RATE_HEART_RATE: Int = 0x0E02
    public const val HEART_RATE_HEART_RATE_STATS: Int = 0x0E03
    public const val HEART_RATE_SPEED_AND_DISTANCE: Int = 0x0E04
    public const val HEART_RATE_STEP_RATE_STATS: Int = 0x0E05
    public const val HEART_RATE_VO2: Int = 0x0E07
    public const val HEART_RATE_USER_INFO: Int = 0x0E08
    public const val HEART_RATE_WORKOUT_INFO: Int = 0x0E09
    public const val HEART_RATE_HEART_RATE_READING_RELIABILITY: Int = 0x0E0A
    public const val HEART_RATE_OPTICAL_SENSOR_STATUS: Int = 0x0E0B
    public const val HEART_RATE_POST_STATUS: Int = 0x0E0C
    public const val HEART_RATE_CALIBRATION_INFO: Int = 0x0E0D
    public const val HEART_RATE_HARDWARE_INFO: Int = 0x0E0F
    public const val VPA_FBLOCK_INFO: Int = 0x1000
    public const val VPA_GET_ALL: Int = 0x1001
    public const val VPA_SUPPORTED_VPAS: Int = 0x1002
    public const val VPA_WUW: Int = 0x1003
    public const val VPA_TRIGGER: Int = 0x1005
    public const val WIFI_FBLOCK_INFO: Int = 0x1100
    public const val WIFI_GET_ALL: Int = 0x1101
    public const val WIFI_AVAILABLE_NETWORKS: Int = 0x1102
    public const val WIFI_CONFIGURE_NETWORK: Int = 0x1103
    public const val WIFI_GET_SECURITY_TYPE: Int = 0x1104
    public const val WIFI_REMOVE_NETWORK: Int = 0x1105
    public const val WIFI_ENCRYPTED_CONFIGURE_NETWORK: Int = 0x1106
    public const val WIFI_SUPPORTED_SECURITY_TYPES: Int = 0x1107
    public const val WIFI_SOFT_AP_CONNECTION: Int = 0x1108
    public const val WIFI_SUPPORTED_FREQUENCIES: Int = 0x1109
    public const val AUTHENTICATION_FBLOCK_INFO: Int = 0x1200
    public const val AUTHENTICATION_GET_ALL: Int = 0x1201
    public const val AUTHENTICATION_ROTATING_PUBLIC_KEY: Int = 0x1202
    public const val AUTHENTICATION_CHALLENGE: Int = 0x1203
    public const val AUTHENTICATION_ECDHE_PUBLIC_KEY: Int = 0x1204
    public const val AUTHENTICATION_GENERATE_CHALLENGE: Int = 0x1205
    public const val AUTHENTICATION_VERIFY_CHALLENGE_RESPONSE: Int = 0x1206
    public const val AUTHENTICATION_PRODUCT_IRK: Int = 0x1207
    public const val AUTHENTICATION_CONDENSED_CHALLENGE: Int = 0x1208
    public const val AUTHENTICATION_DEVICE_IDENTITY_PUBLIC_KEY: Int = 0x1209
    public const val AUTHENTICATION_FEATURE_LOCK: Int = 0x120A
    public const val AUTHENTICATION_OTP_KEY_TYPE: Int = 0x120B
    public const val AUTHENTICATION_PRODUCT_NAME: Int = 0x120C
    public const val AUTHENTICATION_PLATFORM_NAME: Int = 0x120D
    public const val AUTHENTICATION_APP_IRK: Int = 0x120E
    public const val AUTHENTICATION_GENERATE_ACTIVATION_CHALLENGE: Int = 0x120F
    public const val AUTHENTICATION_VERIFY_ACTIVATION_CHALLENGE: Int = 0x1210
    public const val AUTHENTICATION_ACTIVATION: Int = 0x1211
    public const val AUTHENTICATION_CONDENSED_CLOUD_CHALLENGE: Int = 0x1212
    public const val AUTHENTICATION_VALIDATED_DEVICE_IDENTITY_KEYPAIR: Int = 0x1213
    public const val AUTHENTICATION_RESET: Int = 0x1214
    public const val AUTHENTICATION_EXTENDED_CHALLENGE: Int = 0x1215
    public const val AUTHENTICATION_GENERATE_FAST_ACTIVATION_CHALLENGE: Int = 0x1216
    public const val AUTHENTICATION_VERIFY_FAST_ACTIVATION_CHALLENGE_RESPONSE: Int = 0x1217
    public const val AUTHENTICATION_UNENCRYPTED_PRODUCT_IRK: Int = 0x1218
    public const val AUTHENTICATION_PROPAGATE_PRODUCT_IRK: Int = 0x1219
    public const val AUTHENTICATION_NO_TOKEN_CHALLENGE: Int = 0x121A
    public const val AUTHENTICATION_PRODUCT_TO_CLOUD_CHALLENGE: Int = 0x121B
    public const val AUTHENTICATION_PRODUCT_TO_CLOUD_CHALLENGE_VERIFY_REPONSE: Int = 0x121C
    public const val AUTHENTICATION_CLOUD_TO_PRODUCT_CHALLENGE: Int = 0x121D
    public const val AUTHENTICATION_CIPHERS: Int = 0x121E
    public const val AUTHENTICATION_PUBLIC_KEY_WITH_CIPHER: Int = 0x121F
    public const val AUTHENTICATION_GOOGLE_FEATURE_KEYS: Int = 0x1220
    public const val AUTHENTICATION_GOOGLE_FEATURE_KEY_DATA: Int = 0x1221
    public const val CLOUD_FBLOCK_INFO: Int = 0x1400
    public const val CLOUD_GET_ALL: Int = 0x1401
    public const val CLOUD_ACTIVATE: Int = 0x1402
    public const val CLOUD_SYNCHRONIZE: Int = 0x1403
    public const val CLOUD_UPDATE_STATE: Int = 0x1404
    public const val CLOUD_INSTALL_UPDATE: Int = 0x1405
    public const val CLOUD_UPDATE_PROGRESS: Int = 0x1406
    public const val AUGMENTED_REALITY_GET_ALL: Int = 0x1501
    public const val AUGMENTED_REALITY_STATUS: Int = 0x1502
    public const val PRINT_F_BLOCK_INFO: Int = 0x1600
    public const val PRINT_GET_ALL: Int = 0x1601
    public const val PRINT_OUTPUT: Int = 0x1602
    public const val AUDIO_MODES_FBLOCK_INFO: Int = 0x1F00
    public const val AUDIO_MODES_GET_ALL: Int = 0x1F01
    public const val AUDIO_MODES_CAPABILITIES: Int = 0x1F02
    public const val AUDIO_MODES_CURRENT_MODE: Int = 0x1F03
    public const val AUDIO_MODES_DEFAULT_MODE: Int = 0x1F04
    public const val AUDIO_MODES_PERSISTENCE: Int = 0x1F05
    public const val AUDIO_MODES_MODE_CONFIG: Int = 0x1F06
    public const val AUDIO_MODES_USER_INDICES: Int = 0x1F07
    public const val AUDIO_MODES_FAVORITES: Int = 0x1F08
    public const val AUDIO_MODES_RESET: Int = 0x1F09
    public const val AUDIO_MODES_SETTINGS_CONFIG: Int = 0x1F0A
    public const val AUDIO_MODES_NAMES_SUPPORTED: Int = 0x1F0B
    /** Functions PairFree never sends: firmware update, factory default, ship mode, reset, power and authentication. */
    public val NEVER_SEND: Set<Int> = setOf(0x0300, 0x0301, 0x0302, 0x0303, 0x0304, 0x0305, 0x0306, 0x0307, 0x0308, 0x0309, 0x030A, 0x030B, 0x030C, 0x030D, 0x030E, 0x030F, 0x0310, 0x0705, 0x0706, 0x070B, 0x1200, 0x1201, 0x1202, 0x1203, 0x1204, 0x1205, 0x1206, 0x1207, 0x1208, 0x1209, 0x120A, 0x120B, 0x120C, 0x120D, 0x120E, 0x120F, 0x1210, 0x1211, 0x1212, 0x1213, 0x1214, 0x1215, 0x1216, 0x1217, 0x1218, 0x1219, 0x121A, 0x121B, 0x121C, 0x121D, 0x121E, 0x121F, 0x1220, 0x1221)
    public val NAMES: Map<Int, String> = mapOf(0x0000 to "ProductInfoFblockInfo", 0x0001 to "ProductInfoBmapVersion", 0x0002 to "ProductInfoAllFblocks", 0x0003 to "ProductInfoProductIdVariants", 0x0004 to "ProductInfoGetAllFunctions", 0x0005 to "ProductInfoFirmwareVersion", 0x0006 to "ProductInfoMacAddress", 0x0007 to "ProductInfoSerialNumber", 0x0008 to "ProductInfoDateOfManufacture", 0x0009 to "ProductInfoBoardSerialNumber", 0x000A to "ProductInfoHardwareRevision", 0x000B to "ProductInfoComponentDevices", 0x000C to "ProductInfoGuid", 0x000D to "ProductInfoProductSalesRegion", 0x000E to "ProductInfoProductMarking", 0x000F to "ProductInfoOriginalProductName", 0x0010 to "ProductInfoUnifiedCommunicationsConfig", 0x0011 to "ProductInfoComponentId", 0x0012 to "ProductInfoEarbudMode", 0x0013 to "ProductInfoPeerId", 0x0014 to "ProductInfoMacAddressForRole", 0x0015 to "ProductInfoMacAddressForComponent", 0x0016 to "ProductInfoBondedGroupSupport", 0x0017 to "ProductInfoLeAudioSupported", 0x0100 to "SettingsFblockInfo", 0x0101 to "SettingsGetAll", 0x0102 to "SettingsProductName", 0x0103 to "SettingsVoicePrompts", 0x0104 to "SettingsStandbyTimer", 0x0105 to "SettingsCnc", 0x0106 to "SettingsAnr", 0x0107 to "SettingsRangeControl", 0x0108 to "SettingsAlerts", 0x0109 to "SettingsButtons", 0x010A to "SettingsMultipoint", 0x010B to "SettingsSidetone", 0x010C to "SettingsSetupComplete", 0x010D to "SettingsConversationMode", 0x010E to "SettingsCncPersistence", 0x010F to "SettingsCncPresets", 0x0110 to "SettingsOnHeadDetection", 0x0113 to "SettingsLedBrightness", 0x0114 to "SettingsMotionInactivityAutoOff", 0x0116 to "SettingsFlipToOff", 0x0118 to "SettingsAutoPlayPause", 0x011A to "SettingsTeamsButtonMode", 0x011B to "SettingsAutoAnswer", 0x011C to "SettingsVolumeControl", 0x011D to "SettingsAutoAwareMode", 0x011E to "SettingsSourceBargeIn", 0x0120 to "SettingsAutoVolumeLevel", 0x0121 to "SettingsGrouping", 0x0122 to "SettingsDisableCaptouch", 0x0125 to "SettingsLeAudioControl", 0x0126 to "SettingsLeAudioBroadcastConfig", 0x0127 to "SettingsHeadGesture", 0x0129 to "SettingsLeaGrouping", 0x012F to "SettingsLeaGroupMember", 0x0200 to "StatusFblockInfo", 0x0201 to "StatusGetAll", 0x0202 to "StatusBatteryLevel", 0x0203 to "StatusAuxCableDetection", 0x0204 to "StatusMicrophoneLevel", 0x0205 to "StatusChargerDetect", 0x0206 to "StatusPreset", 0x0207 to "StatusNetworkUp", 0x0208 to "StatusCrashData", 0x0209 to "StatusInEar", 0x020A to "StatusChargingCaseLid", 0x020B to "StatusUnifiedCommunicationsLink", 0x020C to "StatusButton", 0x020D to "StatusBatteryLog", 0x020E to "StatusBatteryLogRaw", 0x020F to "StatusBatteryCondition", 0x0210 to "StatusOperationMode", 0x0211 to "StatusBatteryCapacity", 0x0212 to "StatusProcessorTemperature", 0x0213 to "StatusMoistureDetection", 0x0214 to "StatusMonotime", 0x0215 to "StatusMicMute", 0x0300 to "FirmwareUpdateFunctionBlockInfo", 0x0301 to "FirmwareUpdateState", 0x0302 to "FirmwareUpdateInit", 0x0303 to "FirmwareUpdateDataTransfer", 0x0304 to "FirmwareUpdateSynchronize", 0x0305 to "FirmwareUpdateValidate", 0x0306 to "FirmwareUpdateRun", 0x0307 to "FirmwareUpdateReset", 0x0308 to "FirmwareUpdateDataTransferWithSequenceNumber", 0x0309 to "FirmwareUpdateDataTransferCrc", 0x030A to "FirmwareUpdateSubComponentProgress", 0x030B to "FirmwareUpdateCommit", 0x030C to "FirmwareUpdateAbort", 0x030D to "FirmwareUpdateCount", 0x030E to "FirmwareUpdateLog", 0x030F to "FirmwareUpdateUpdateMode", 0x0310 to "FirmwareUpdateDataTransferProgress", 0x0400 to "DeviceManagementFblockInfo", 0x0401 to "DeviceManagementConnect", 0x0402 to "DeviceManagementDisconnect", 0x0403 to "DeviceManagementRemoveDevice", 0x0404 to "DeviceManagementListDevices", 0x0405 to "DeviceManagementInfo", 0x0406 to "DeviceManagementExtendedInfo", 0x0407 to "DeviceManagementClearDeviceList", 0x0408 to "DeviceManagementPairingMode", 0x0409 to "DeviceManagementAppAddress", 0x040A to "DeviceManagementPrepareP2p", 0x040B to "DeviceManagementP2pMode", 0x040C to "DeviceManagementRouting", 0x040D to "DeviceManagementP2pFeatures", 0x040E to "DeviceManagementFeatures", 0x040F to "DeviceManagementBoseProduct", 0x0410 to "DeviceManagementConnectionPriority", 0x0411 to "DeviceManagementUserCarouselSelect", 0x0412 to "DeviceManagementAvailableToConnect", 0x0413 to "DeviceManagementLeAudioCheck", 0x0500 to "AudioManagementFblockInfo", 0x0501 to "AudioManagementSource", 0x0502 to "AudioManagementGetAll", 0x0503 to "AudioManagementControl", 0x0504 to "AudioManagementStatus", 0x0505 to "AudioManagementVolume", 0x0506 to "AudioManagementNowPlaying", 0x0507 to "AudioManagementLatency", 0x0508 to "AudioManagementChannelParameter", 0x0509 to "AudioManagementSignalClip", 0x050A to "AudioManagementChannelCount", 0x050B to "AudioManagementToneMatchPreset", 0x050E to "AudioManagementChannelParameterCapabilities", 0x050F to "AudioManagementSpatialAudioMode", 0x0510 to "AudioManagementSpatialAudioStatus", 0x0511 to "AudioManagementSpatialAudioCalibration", 0x0700 to "ControlFblockInfo", 0x0701 to "ControlGetAll", 0x0702 to "ControlChirp", 0x0703 to "ControlBmapRole", 0x0704 to "ControlPower", 0x0705 to "ControlFactoryDefault", 0x0706 to "ControlShipMode", 0x0707 to "ControlANROnly", 0x0708 to "ControlMaxSourceCurrent", 0x0709 to "ControlChargingCaseLidStatus", 0x070A to "ControlClientInteraction", 0x070B to "ControlReset", 0x070C to "ControlBatteryRecoveryPending", 0x070D to "ControlPrepareToPowerOff", 0x070E to "ControlSecondaryProcessorTest", 0x070F to "ControlFitQuality", 0x0900 to "NotificationFblockInfo", 0x0901 to "NotificationReset", 0x0902 to "NotificationByFblock", 0x0903 to "NotificationByFunction", 0x0C00 to "HearingAssistanceFblockInfo", 0x0C03 to "HearingAssistanceDirectionality", 0x0C04 to "HearingAssistanceDirectionalitySettings", 0x0C05 to "HearingAssistanceNoiseReductionControl", 0x0C06 to "HearingAssistanceNoiseReductionSettings", 0x0C08 to "HearingAssistanceWdrcBandDefinitions", 0x0C09 to "HearingAssistanceEqBandDefinitions", 0x0C0A to "HearingAssistanceSubprocessorVersion", 0x0C0B to "HearingAssistanceMuting", 0x0C0C to "HearingAssistanceBoostEq", 0x0C0D to "HearingAssistanceLimits", 0x0C0E to "HearingAssistanceSubprocessorStatus", 0x0C0F to "HearingAssistanceMappedSettingsMode", 0x0C10 to "HearingAssistanceMappedSettingsOffsetMode", 0x0C11 to "HearingAssistanceGlobalMute", 0x0C12 to "HearingAssistanceAlgorithmControl", 0x0C13 to "HearingAssistanceLiveMetrics", 0x0C14 to "HearingAssistanceDoffAutoOffTime", 0x0C15 to "HearingAssistancePresetManagement", 0x0D00 to "DataCollectionFblockInfo", 0x0D02 to "DataCollectionRecords", 0x0D05 to "DataCollectionUid", 0x0D06 to "DataCollectionEnable", 0x0D07 to "DataCollectionOneRecord", 0x0D08 to "DataCollectionConfirmation", 0x0D09 to "DataCollectionCrashLog", 0x0D0A to "DataCollectionDeleteCrashLog", 0x0D0C to "DataCollectionCrashLogWithDelay", 0x0E00 to "HeartRateFblockInfo", 0x0E01 to "HeartRateGetAll", 0x0E02 to "HeartRateHeartRate", 0x0E03 to "HeartRateHeartRateStats", 0x0E04 to "HeartRateSpeedAndDistance", 0x0E05 to "HeartRateStepRateStats", 0x0E07 to "HeartRateVo2", 0x0E08 to "HeartRateUserInfo", 0x0E09 to "HeartRateWorkoutInfo", 0x0E0A to "HeartRateHeartRateReadingReliability", 0x0E0B to "HeartRateOpticalSensorStatus", 0x0E0C to "HeartRatePostStatus", 0x0E0D to "HeartRateCalibrationInfo", 0x0E0F to "HeartRateHardwareInfo", 0x1000 to "VpaFblockInfo", 0x1001 to "VpaGetAll", 0x1002 to "VpaSupportedVpas", 0x1003 to "VpaWuw", 0x1005 to "VpaTrigger", 0x1100 to "WifiFblockInfo", 0x1101 to "WifiGetAll", 0x1102 to "WifiAvailableNetworks", 0x1103 to "WifiConfigureNetwork", 0x1104 to "WifiGetSecurityType", 0x1105 to "WifiRemoveNetwork", 0x1106 to "WifiEncryptedConfigureNetwork", 0x1107 to "WifiSupportedSecurityTypes", 0x1108 to "WifiSoftAPConnection", 0x1109 to "WifiSupportedFrequencies", 0x1200 to "AuthenticationFblockInfo", 0x1201 to "AuthenticationGetAll", 0x1202 to "AuthenticationRotatingPublicKey", 0x1203 to "AuthenticationChallenge", 0x1204 to "AuthenticationEcdhePublicKey", 0x1205 to "AuthenticationGenerateChallenge", 0x1206 to "AuthenticationVerifyChallengeResponse", 0x1207 to "AuthenticationProductIrk", 0x1208 to "AuthenticationCondensedChallenge", 0x1209 to "AuthenticationDeviceIdentityPublicKey", 0x120A to "AuthenticationFeatureLock", 0x120B to "AuthenticationOtpKeyType", 0x120C to "AuthenticationProductName", 0x120D to "AuthenticationPlatformName", 0x120E to "AuthenticationAppIrk", 0x120F to "AuthenticationGenerateActivationChallenge", 0x1210 to "AuthenticationVerifyActivationChallenge", 0x1211 to "AuthenticationActivation", 0x1212 to "AuthenticationCondensedCloudChallenge", 0x1213 to "AuthenticationValidatedDeviceIdentityKeypair", 0x1214 to "AuthenticationReset", 0x1215 to "AuthenticationExtendedChallenge", 0x1216 to "AuthenticationGenerateFastActivationChallenge", 0x1217 to "AuthenticationVerifyFastActivationChallengeResponse", 0x1218 to "AuthenticationUnencryptedProductIrk", 0x1219 to "AuthenticationPropagateProductIrk", 0x121A to "AuthenticationNoTokenChallenge", 0x121B to "AuthenticationProductToCloudChallenge", 0x121C to "AuthenticationProductToCloudChallengeVerifyReponse", 0x121D to "AuthenticationCloudToProductChallenge", 0x121E to "AuthenticationCiphers", 0x121F to "AuthenticationPublicKeyWithCipher", 0x1220 to "AuthenticationGoogleFeatureKeys", 0x1221 to "AuthenticationGoogleFeatureKeyData", 0x1400 to "CloudFblockInfo", 0x1401 to "CloudGetAll", 0x1402 to "CloudActivate", 0x1403 to "CloudSynchronize", 0x1404 to "CloudUpdateState", 0x1405 to "CloudInstallUpdate", 0x1406 to "CloudUpdateProgress", 0x1501 to "AugmentedRealityGetAll", 0x1502 to "AugmentedRealityStatus", 0x1600 to "PrintFBlockInfo", 0x1601 to "PrintGetAll", 0x1602 to "PrintOutput", 0x1F00 to "AudioModesFblockInfo", 0x1F01 to "AudioModesGetAll", 0x1F02 to "AudioModesCapabilities", 0x1F03 to "AudioModesCurrentMode", 0x1F04 to "AudioModesDefaultMode", 0x1F05 to "AudioModesPersistence", 0x1F06 to "AudioModesModeConfig", 0x1F07 to "AudioModesUserIndices", 0x1F08 to "AudioModesFavorites", 0x1F09 to "AudioModesReset", 0x1F0A to "AudioModesSettingsConfig", 0x1F0B to "AudioModesNamesSupported")
    public fun block(id: Int): Int = id shr 8
    public fun function(id: Int): Int = id and 0xFF
    public fun of(block: Int, function: Int): Int = (block shl 8) or function
}

/** Every model in data/bose/devices.json. */
internal val BOSE_MODELS: List<BoseModel> = listOf(
    BoseModel(0x400C, "Bose QuietComfort 35", "wolfcastle", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4020, "Bose QuietComfort 35 Series 2", "baywolf", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4024, "Bose NC 700 Headphones", "goodyear", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4039, "Bose QC 45", "duran", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4075, "Bose QuietComfort Headphones", "prince", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4066, "Bose QC Ultra Headphones", "lonestarr", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4082, "Bose QC Ultra 2 HP", "wolverine", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4083, "Bose QC 2 HP", "mariah", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4012, "Bose SoundSport", "ice", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4013, "Bose SoundSport Pulse", "flurry", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4014, "Bose QuietControl 30", "powder", io.github.omegadestroyer.pairfree.protocol.Form.HEADPHONES),
    BoseModel(0x4018, "Bose SoundSport Free", "levi", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x402D, "Bose Sport Earbuds", "revel", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x402F, "Bose QuietComfort Earbuds", "lando", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x403A, "Bose Sport Open Earbuds", "gwen", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4064, "Bose QC Earbuds II", "smalls", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4068, "Bose Ultra Open Earbuds", "serena", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4072, "Bose QC Ultra Earbuds", "scotty", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4062, "Bose QC Ultra 2 Earbuds", "edith", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4089, "Bose Ultra Open 2 Earbuds", "aubrey", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x4097, "Bose Sport Open Earbuds", "spice", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
    BoseModel(0x0023, "Bose QuietComfort Earbuds", "brussels", io.github.omegadestroyer.pairfree.protocol.Form.EARBUDS),
)
