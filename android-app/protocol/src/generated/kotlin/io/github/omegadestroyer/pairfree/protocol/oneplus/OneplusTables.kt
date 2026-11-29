// Generated from data/oneplus/commands.json; do not edit.
package io.github.omegadestroyer.pairfree.protocol.oneplus

public object OneplusWire {
    public const val START: Int = 170
    public const val RESPONSE_BIT: Int = 32768
    public const val FRAGMENT_MASK: Int = 3
    public const val SINGLE: Int = 0
    public const val FIRST: Int = 1
    public const val MIDDLE: Int = 2
    public const val LAST: Int = 3
    public const val SPP_UUID: String = "0000079A-D102-11E1-9B23-00025B00A5A5"
    public const val MAX_CAPABILITY_BITS: Int = 69
}
public object OneplusCommand {
    public const val CAPABILITIES: Int = 256
    public const val PRODUCT: Int = 259
    public const val PROTOCOL_VERSION: Int = 260
    public const val BATTERY: Int = 262
    public const val MTU: Int = 257
    public const val VENDOR: Int = 258
    public const val KEYS: Int = 264
    public const val COLOR: Int = 267
    public const val TYPED_NOISE: Int = 268
    public const val SWITCHES: Int = 269
    public const val EQ_PRESET: Int = 271
    public const val SET_SWITCH: Int = 1027
    public const val SET_NOISE: Int = 1028
    public const val SET_EQ_PRESET: Int = 1030
    public const val SET_KEYS: Int = 1025
    public const val CUSTOM_EQ: Int = 290
    public const val SET_CUSTOM_EQ: Int = 1048
    public const val CUSTOM_EQ_NOTIFY: Int = 1286
    public const val SPATIAL: Int = 298
    public const val SET_SPATIAL: Int = 1058
    public const val FIND: Int = 1024
    public const val MULTI_CONNECT: Int = 274
    public const val VOLUME: Int = 304
    public const val TAP_LEVEL: Int = 307
    public const val HEAD_MOTION: Int = 308
    public const val SET_MULTI_CONNECT: Int = 1065
    public const val SET_VOLUME: Int = 1063
    public const val SET_TAP_LEVEL: Int = 1069
    public const val SET_HEAD_MOTION: Int = 1073
    public const val EVENT: Int = 516
    public const val SET_EVENT: Int = 513
    public const val SET_EVENTS: Int = 517
    public const val SET_FIT: Int = 1029
    public const val SET_HEARING_STATUS: Int = 1037
    public const val SET_HEARING_DETECT: Int = 1038
}
