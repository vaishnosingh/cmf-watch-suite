// Generated from data/skullcandy/commands.json; do not edit.
package io.github.omegadestroyer.pairfree.protocol.skullcandy

public object SkullcandyWire {
    public const val START: Int = 126
    public const val ADDRESS: Int = 255
    public const val FCS_FLAG: Int = 128
    public const val RPC: Int = 148
    public const val SECURE_RPC: Int = 149
    public const val CRC8_POLYNOMIAL: Int = 224
    public const val CRC8_INITIAL: Int = 255
    public const val CRC16_POLYNOMIAL: Int = 33800
    public const val CRC16_INITIAL: Int = 65535
}
public object SkullcandyRpc {
    public const val FINAL: Int = 16
    public const val TYPE_SHIFT: Int = 2
    public const val TYPE_MASK: Int = 3
    public const val REQUEST: Int = 0
    public const val RESPONSE: Int = 1
    public const val STATUS: Int = 2
    public const val ABORT: Int = 3
    public const val SUCCESS: Int = 0
}
public object SkullcandyCommand {
    public const val DEVICE_SERVICE: Int = 2
    public const val DEVICE_INFO: Int = 1
    public const val BATTERY_INFO: Int = 3
    public const val GENDER_FIELD: Int = 1
    public const val AUTH_REQUIRED_FIELD: Int = 12
}
public object SkullcandyServices {
    public const val AT: String = "ed0e95a6-8ab5-4642-8654-6c744a37c99b"
    public const val AT_SECOND: String = "351178d6-76dd-4ec3-b939-43f9a11e3617"
    public const val RPC: String = "54C5BF4C-C52F-4635-98DC-EEBF97C6726F"
    public const val RPC_SECOND: String = "EA4F0F8F-89AF-4914-9DFF-AA14E4185810"
    public const val RACE: String = "A4602B24-F9F1-4AC3-988C-228D764B97A6"
}
