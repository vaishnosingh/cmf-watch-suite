package io.github.omegadestroyer.pairfree.watch

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.BluetoothStatusCodes
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import java.util.UUID
import java.util.concurrent.CopyOnWriteArrayList
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull

class WatchBleError(message: String) : Exception(message) {
    companion object {
        val off = WatchBleError("Bluetooth is off")
        val noWatch = WatchBleError("CMF Watch not found")
        val missing = WatchBleError("Watch bridge service missing (needs stub/loader firmware)")
        val dropped = WatchBleError("Watch BLE link dropped")
    }
}

/**
 * Second GATT client over the shared LE link Nothing X already holds (`abi-1.4.md`):
 * no pairing popup and does not disturb the stock Nothing X session.
 */
@SuppressLint("MissingPermission")
class WatchBleLink(private val context: Context) : WatchGattLink {
    private val manager = context.getSystemService(BluetoothManager::class.java)
    private var gatt: BluetoothGatt? = null
    private val chars = mutableMapOf<String, BluetoothGattCharacteristic>()
    private val handlers = CopyOnWriteArrayList<(String, ByteArray) -> Unit>()
    private val ops = Mutex()

    private class Step(val op: Op, val done: CompletableDeferred<Unit> = CompletableDeferred())
    private enum class Op { CONNECT, MTU, SERVICES, DESCRIPTOR, WRITE }

    @Volatile private var step: Step? = null
    @Volatile private var dropped = false
    @Volatile private var mtu = 23

    var watchId: String? = null
        private set

    var watchName: String? = null
        private set

    suspend fun connect(allowScan: Boolean = true) {
        val adapter = manager?.adapter ?: throw WatchBleError.off
        if (!adapter.isEnabled) throw WatchBleError.off
        val canScan = allowScan && ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.BLUETOOTH_SCAN,
        ) == PackageManager.PERMISSION_GRANTED

        fun isWatch(d: BluetoothDevice): Boolean {
            val name = d.name ?: return false
            return name.startsWith(WATCH_NAME, ignoreCase = true)
        }

        val device = manager.getConnectedDevices(BluetoothProfile.GATT).firstOrNull(::isWatch)
            ?: adapter.bondedDevices.firstOrNull {
                isWatch(it) && it.type != BluetoothDevice.DEVICE_TYPE_CLASSIC
            }
            ?: (if (canScan) scan() else null)
            ?: adapter.bondedDevices.firstOrNull(::isWatch)
            ?: throw WatchBleError.noWatch

        watchId = WatchBytes.sha256Hex(device.address).take(16)
        watchName = device.name ?: WATCH_NAME
        dropped = false
        chars.clear()

        gattStep(Op.CONNECT) {
            gatt = device.connectGatt(context, false, callback, BluetoothDevice.TRANSPORT_LE)
            gatt != null
        }
        val g = gatt ?: throw WatchBleError.noWatch
        runCatching { gattStep(Op.MTU, timeoutMs = 2500L) { g.requestMtu(247) } }
        gattStep(Op.SERVICES) { g.discoverServices() }
        for (s in g.services) {
            for (c in s.characteristics) {
                val uuid = c.uuid.toString().uppercase()
                if (uuid in KNOWN) chars[uuid] = c
            }
        }
        if (REQUIRED.any { it !in chars }) throw WatchBleError.missing
        for (uuid in NOTIFIES) {
            val c = chars[uuid] ?: continue
            g.setCharacteristicNotification(c, true)
            val d = c.getDescriptor(CCCD) ?: continue
            runCatching { gattStep(Op.DESCRIPTOR, timeoutMs = 4000L) { writeDescriptor(g, d) } }
        }
        // Watch firmware treats the 3rd subscription as "phone ready"; pause briefly before AT GETSECRET.
        delay(600L)
    }

    fun disconnect() {
        dropped = true
        runCatching {
            gatt?.disconnect()
            gatt?.close()
        }
        gatt = null
        step?.done?.completeExceptionally(WatchBleError.dropped)
    }

    override fun onNotify(handler: (String, ByteArray) -> Unit) {
        handlers += handler
    }

    override suspend fun write(uuid: String, data: ByteArray) = ops.withLock {
        val g = gatt?.takeUnless { dropped } ?: throw WatchBleError.dropped
        val c = chars[uuid] ?: throw WatchBleError.missing
        val noResponse = c.properties and BluetoothGattCharacteristic.PROPERTY_WRITE_NO_RESPONSE != 0
        val type = if (data.size > mtu - 3 || !noResponse) {
            BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT
        } else {
            BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE
        }
        stepLocked(Op.WRITE) {
            if (Build.VERSION.SDK_INT >= 33) {
                g.writeCharacteristic(c, data, type) == BluetoothStatusCodes.SUCCESS
            } else {
                @Suppress("DEPRECATION")
                c.writeType = type
                @Suppress("DEPRECATION")
                c.value = data
                @Suppress("DEPRECATION")
                g.writeCharacteristic(c)
            }
        }
    }

    private fun writeDescriptor(g: BluetoothGatt, d: BluetoothGattDescriptor): Boolean {
        val enable = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
        return if (Build.VERSION.SDK_INT >= 33) {
            g.writeDescriptor(d, enable) == BluetoothStatusCodes.SUCCESS
        } else {
            @Suppress("DEPRECATION")
            d.value = enable
            @Suppress("DEPRECATION")
            g.writeDescriptor(d)
        }
    }

    private suspend fun gattStep(op: Op, timeoutMs: Long = STEP_MS, start: () -> Boolean) =
        ops.withLock { stepLocked(op, timeoutMs, start) }

    private suspend fun stepLocked(op: Op, timeoutMs: Long = STEP_MS, start: () -> Boolean) {
        val s = Step(op)
        step = s
        try {
            if (!start()) throw WatchBleError("GATT request rejected ($op)")
            withTimeout(timeoutMs) { s.done.await() }
        } finally {
            if (step === s) step = null
        }
    }

    private suspend fun scan(): BluetoothDevice? {
        val scanner = manager?.adapter?.bluetoothLeScanner ?: return null
        val found = CompletableDeferred<BluetoothDevice>()
        val cb = object : ScanCallback() {
            override fun onScanResult(type: Int, result: ScanResult) {
                val n = result.scanRecord?.deviceName ?: result.device.name ?: return
                if (n.startsWith(WATCH_NAME, ignoreCase = true)) found.complete(result.device)
            }
        }
        scanner.startScan(cb)
        return try {
            withTimeoutOrNull(SCAN_MS) { found.await() }
        } finally {
            runCatching { scanner.stopScan(cb) }
        }
    }

    private fun finish(op: Op, status: Int) {
        val s = step?.takeIf { it.op == op } ?: return
        if (status == BluetoothGatt.GATT_SUCCESS) {
            s.done.complete(Unit)
        } else {
            s.done.completeExceptionally(WatchBleError("GATT $op status $status"))
        }
    }

    private fun dispatch(c: BluetoothGattCharacteristic, value: ByteArray) {
        val uuid = c.uuid.toString().uppercase()
        handlers.forEach { it(uuid, value) }
    }

    private val callback = object : BluetoothGattCallback() {
        override fun onConnectionStateChange(g: BluetoothGatt, status: Int, newState: Int) {
            when (newState) {
                BluetoothProfile.STATE_CONNECTED -> finish(Op.CONNECT, status)
                BluetoothProfile.STATE_DISCONNECTED -> {
                    dropped = true
                    step?.done?.completeExceptionally(WatchBleError.dropped)
                }
            }
        }

        override fun onMtuChanged(g: BluetoothGatt, mtu: Int, status: Int) {
            if (status == BluetoothGatt.GATT_SUCCESS) this@WatchBleLink.mtu = mtu
            finish(Op.MTU, BluetoothGatt.GATT_SUCCESS)
        }

        override fun onServicesDiscovered(g: BluetoothGatt, status: Int) = finish(Op.SERVICES, status)

        override fun onDescriptorWrite(g: BluetoothGatt, descriptor: BluetoothGattDescriptor, status: Int) =
            finish(Op.DESCRIPTOR, status)

        override fun onCharacteristicWrite(g: BluetoothGatt, characteristic: BluetoothGattCharacteristic, status: Int) =
            finish(Op.WRITE, status)

        override fun onCharacteristicChanged(g: BluetoothGatt, characteristic: BluetoothGattCharacteristic, value: ByteArray) =
            dispatch(characteristic, value)

        @Deprecated("Android 12 and older")
        override fun onCharacteristicChanged(g: BluetoothGatt, characteristic: BluetoothGattCharacteristic) {
            @Suppress("DEPRECATION")
            if (Build.VERSION.SDK_INT < 33) dispatch(characteristic, characteristic.value.copyOf())
        }
    }

    companion object {
        private const val WATCH_NAME = "CMF Watch"
        private const val STEP_MS = 15_000L
        private const val SCAN_MS = 8_000L
        private val CCCD: UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")
        private val REQUIRED = listOf(WatchUuid.CMD_WRITE, WatchUuid.CMD_NOTIFY, WatchUuid.SHELL_WRITE, WatchUuid.SHELL_NOTIFY)
        private val KNOWN = REQUIRED + listOf(WatchUuid.DATA_NOTIFY)
        private val NOTIFIES = listOf(WatchUuid.CMD_NOTIFY, WatchUuid.SHELL_NOTIFY, WatchUuid.DATA_NOTIFY)
    }
}
