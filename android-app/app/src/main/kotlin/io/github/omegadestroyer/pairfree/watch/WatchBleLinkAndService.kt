package io.github.omegadestroyer.pairfree.watch

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.bluetooth.BluetoothDevice
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.ServiceInfo
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import androidx.core.content.edit
import io.github.omegadestroyer.pairfree.Hub
import io.github.omegadestroyer.pairfree.MainActivity
import io.github.omegadestroyer.pairfree.R
import io.github.omegadestroyer.pairfree.bluetooth.Brand
import io.github.omegadestroyer.pairfree.bluetooth.LinkStatus
import io.github.omegadestroyer.pairfree.bluetooth.Paired
import io.github.omegadestroyer.pairfree.hub
import io.github.omegadestroyer.pairfree.protocol.Command
import io.github.omegadestroyer.pairfree.protocol.EarbudState
import io.github.omegadestroyer.pairfree.protocol.SettingChange
import io.github.omegadestroyer.pairfree.status.CompanionLink
import io.github.omegadestroyer.pairfree.status.canNotify
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

data class WatchBridgeUiState(
    val enabled: Boolean = true,
    val running: Boolean = false,
    val watchConnected: Boolean = false,
    val watchName: String? = null,
    val appOpenOnWatch: Boolean = false,
    val mediaAccessGranted: Boolean = false,
    val contactsAccessGranted: Boolean = false,
    val lastError: String? = null,
    val lastCommand: String? = null,
    val rxCount: Int = 0,
    val txCount: Int = 0,
)

class WatchBridgeController(
    private val context: Context,
    private val hub: Hub,
) {
    private val mediaCheck = WatchMediaBridge(context)
    private val _state = MutableStateFlow(
        WatchBridgeUiState(
            enabled = isEnabled(hub.prefs),
            mediaAccessGranted = mediaCheck.hasNotificationAccess(),
            contactsAccessGranted = WatchCallerBridge.hasContactCallerPermissions(context),
        ),
    )
    val state: StateFlow<WatchBridgeUiState> = _state.asStateFlow()

    val reconnectRequests = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    fun refreshPermissions() {
        _state.value = _state.value.copy(
            mediaAccessGranted = mediaCheck.hasNotificationAccess(),
            contactsAccessGranted = WatchCallerBridge.hasContactCallerPermissions(context),
        )
    }

    fun setEnabled(enabled: Boolean) {
        hub.prefs.edit { putBoolean(KEY_ENABLED, enabled) }
        _state.value = _state.value.copy(
            enabled = enabled,
            mediaAccessGranted = mediaCheck.hasNotificationAccess(),
            contactsAccessGranted = WatchCallerBridge.hasContactCallerPermissions(context),
            lastError = if (enabled) null else _state.value.lastError,
        )
        if (enabled) {
            WatchBridgeService.start(context)
        } else {
            WatchBridgeService.stop(context)
        }
    }

    fun syncIfEnabled(fromBackground: Boolean, device: BluetoothDevice? = null) {
        refreshPermissions()
        if (!isEnabled(hub.prefs) || !hub.hasPermission()) return
        if (fromBackground && device != null) {
            val paired = hub.pairedEarbuds().any { it.address == device.address }
            val associated = paired && CompanionLink.isAssociated(context, device.address)
            val isWatch = runCatching { device.name?.startsWith("CMF Watch", ignoreCase = true) == true }.getOrDefault(false)
            if (!associated && !isWatch) return
        }
        WatchBridgeService.start(context)
    }

    fun reconnectWatch() {
        refreshPermissions()
        if (!_state.value.enabled) {
            setEnabled(true)
        } else if (!_state.value.running) {
            WatchBridgeService.start(context)
        } else {
            reconnectRequests.tryEmit(Unit)
        }
    }

    internal fun update(transform: (WatchBridgeUiState) -> WatchBridgeUiState) {
        _state.value = transform(_state.value)
    }

    companion object {
        private const val KEY_ENABLED = "watch_bridge_enabled"
        fun isEnabled(prefs: SharedPreferences): Boolean = prefs.getBoolean(KEY_ENABLED, true)
    }
}

/**
 * Background BLE bridge connecting PairFree's earbuds RFCOMM channel (`Hub.connection`) and phone media/volume
 * (`WatchMediaBridge`) with the `cmf-buds` watch app on CMF Watch Pro 2 using channel key K (`WatchKSession`).
 */
class WatchBridgeService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var worker: Job? = null
    private lateinit var mediaBridge: WatchMediaBridge
    private var phoneReceiver: android.content.BroadcastReceiver? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        mediaBridge = WatchMediaBridge(this)
        phoneReceiver = WatchCallerBridge.registerPhoneReceiver(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            stopServiceCleanly()
            return START_NOT_STICKY
        }
        createChannel(this)
        val first = buildNotification(hub.watchBridge.state.value, hub.connection.status.value)
        try {
            ServiceCompat.startForeground(this, NOTIFICATION_ID, first, ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE)
        } catch (e: Exception) {
            Log.w(TAG, "WatchBridge startForeground refused", e)
            stopSelf()
            return START_NOT_STICKY
        }
        hub.bridge(holds = true)
        hub.watchBridge.update {
            it.copy(running = true, mediaAccessGranted = mediaBridge.hasNotificationAccess())
        }
        if (worker == null) {
            worker = scope.launch { runBridgeLoop() }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        phoneReceiver?.let { runCatching { unregisterReceiver(it) } }
        phoneReceiver = null
        scope.cancel()
        hub.bridge(holds = false)
        hub.watchBridge.update {
            it.copy(running = false, watchConnected = false, appOpenOnWatch = false)
        }
        super.onDestroy()
    }

    private fun stopServiceCleanly() {
        worker?.cancel()
        worker = null
        hub.bridge(holds = false)
        hub.watchBridge.update {
            it.copy(running = false, watchConnected = false, appOpenOnWatch = false)
        }
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private suspend fun runBridgeLoop() {
        while (hub.watchBridge.state.value.enabled) {
            if (phoneReceiver == null) {
                phoneReceiver = WatchCallerBridge.registerPhoneReceiver(this)
            }
            if (!hub.hasPermission()) {
                hub.watchBridge.update { it.copy(watchConnected = false, lastError = "Bluetooth permission required") }
                delay(5_000)
                continue
            }
            ensureEarbudsIfAudioConnected()
            val link = WatchBleLink(this)
            try {
                hub.watchBridge.update {
                    it.copy(lastError = null, mediaAccessGranted = mediaBridge.hasNotificationAccess())
                }
                link.connect(allowScan = true)
                val prefKey = KEY_SECRET_PREFIX + (link.watchId ?: "default")
                val cachedSecret = hub.prefs.getString(prefKey, null)
                val (session, _) = try {
                    WatchKSession.open(link, cachedSecret ?: throw WatchWireError.Timeout("no cached key"))
                } catch (_: WatchWireError) {
                    WatchKSession.open(link, null).also { (_, s) ->
                        hub.prefs.edit { putString(prefKey, s) }
                    }
                }
                hub.watchBridge.update {
                    it.copy(
                        watchConnected = true,
                        watchName = link.watchName,
                        lastError = null,
                        mediaAccessGranted = mediaBridge.hasNotificationAccess(),
                    )
                }
                refreshNotification()
                runSession(session)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Watch link error: ${e.message}")
                hub.watchBridge.update {
                    it.copy(
                        watchConnected = false,
                        appOpenOnWatch = false,
                        lastError = e.message ?: "Watch connection failed",
                    )
                }
                refreshNotification()
            } finally {
                link.disconnect()
            }
            withTimeoutOrNull(RECONNECT_WAIT_MS) {
                hub.watchBridge.reconnectRequests.first()
            }
        }
    }

    private suspend fun runSession(session: WatchKSession) {
        var txSeq = 0
        var lastSentStatusSig: String? = null
        var lastSentTrackKey: String? = null
        val mediaFlow = MutableStateFlow(mediaBridge.snapshot())
        val forcePush = MutableSharedFlow<Unit>(extraBufferCapacity = 8)

        val mediaPollJob = scope.launch {
            while (true) {
                delay(1_000L)
                try {
                    mediaFlow.value = mediaBridge.snapshot()
                    hub.watchBridge.refreshPermissions()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(TAG, "Media poll error: ${e.message}")
                }
            }
        }

        val pushJob = scope.launch {
            combine(
                hub.connection.status,
                hub.connection.state,
                hub.connection.settings,
                hub.equalizer.state,
                mediaFlow,
                forcePush,
            ) { arr ->
                @Suppress("UNCHECKED_CAST")
                val status = arr[0] as LinkStatus
                val state = arr[1] as EarbudState
                @Suppress("UNCHECKED_CAST")
                val groups = arr[2] as List<io.github.omegadestroyer.pairfree.protocol.SettingGroup>
                val eq = arr[3] as io.github.omegadestroyer.pairfree.eq.EqState?
                val media = arr[4] as MediaSnapshot
                SnapshotInput(status, state, groups, eq, media)
            }.collect { (status, state, groups, eq, media) ->
                val connected = status is LinkStatus.Connected
                val payload = BudsWatchProtocol.encodeStatus(txSeq, connected, state, groups, eq, media)
                // Omit seq byte at index 4 for change detection.
                val sig = payload.copyOfRange(5, payload.size).joinToString(",")
                if (sig != lastSentStatusSig) {
                    if (tryPushStatus(session, payload)) {
                        txSeq = (txSeq + 1) and 0xFF
                        lastSentStatusSig = sig
                        val trackKey = "${media.title}|${media.artist}"
                        if (trackKey != lastSentTrackKey && (media.title.isNotEmpty() || media.artist.isNotEmpty())) {
                            if (tryPushStatus(session, BudsWatchProtocol.encodeTrack(media.title, media.artist))) {
                                lastSentTrackKey = trackKey
                            }
                        }
                    }
                }
                refreshNotification()
            }
        }
        forcePush.tryEmit(Unit)

        val callerJob = scope.launch {
            var pushedOnce = false
            WatchCallerBridge.overrideFlow.collect { over ->
                try {
                    if (over != null) {
                        session.pushCallerName(over.number, over.name)
                        pushedOnce = true
                        hub.watchBridge.update {
                            it.copy(lastCommand = "Caller -> ${over.name}", txCount = it.txCount + 1)
                        }
                    } else if (pushedOnce) {
                        pushedOnce = false
                        session.clearCallerName()
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(TAG, "Caller push failed: ${e.message}")
                }
            }
        }

        val waCallJob = scope.launch {
            var pushedWa = false
            WatchCallerBridge.waCallFlow.collect { wa ->
                try {
                    if (wa != null && System.currentTimeMillis() - wa.atMs < 45_000L) {
                        session.pushWhatsAppCall(wa.caller)
                        pushedWa = true
                        hub.watchBridge.update {
                            it.copy(lastCommand = "WA Call -> ${wa.caller}", txCount = it.txCount + 1)
                        }
                    } else if (pushedWa) {
                        pushedWa = false
                        session.clearWhatsAppCall()
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    Log.w(TAG, "WhatsApp call push failed: ${e.message}")
                }
            }
        }

        val reconnectJob = scope.launch {
            hub.watchBridge.reconnectRequests.first()
            throw CancellationException("Reconnect requested")
        }

        var artJob: Job? = null
        var activeArtGen = 0L
        try {
            while (true) {
                val (slot, raw) = session.recvFrom(15_000L)
                if (slot == WatchCallerBridge.WA_EVENT_SLOT && raw.isNotEmpty()) {
                    val act = raw[0].toInt() and 0xFF
                    WatchCallerBridge.onWatchWhatsAppAction(act)
                    hub.watchBridge.update {
                        it.copy(
                            rxCount = it.rxCount + 1,
                            lastCommand = if (act == WatchCallerBridge.WA_ACTION_ACCEPT) "WA Answer" else "WA Decline",
                        )
                    }
                    refreshNotification()
                    continue
                }
                val cmd = BudsWatchProtocol.parseWatchMessage(raw) ?: continue
                hub.watchBridge.update {
                    it.copy(
                        appOpenOnWatch = true,
                        rxCount = it.rxCount + 1,
                        lastCommand = BudsWatchProtocol.describeCommand(cmd),
                    )
                }
                when (cmd) {
                    BudsWatchProtocol.WatchCommand.Sync -> {
                        ensureEarbudsIfAudioConnected()
                        val media = mediaBridge.snapshot().also { mediaFlow.value = it }
                        txSeq = (txSeq + 1) and 0xFF
                        val connected = hub.connection.status.value is LinkStatus.Connected
                        val payload = BudsWatchProtocol.encodeStatus(
                            txSeq,
                            connected,
                            hub.connection.state.value,
                            hub.connection.settings.value,
                            hub.equalizer.state.value,
                            media,
                        )
                        tryPushStatus(session, payload)
                        if (media.title.isNotEmpty() || media.artist.isNotEmpty()) {
                            tryPushStatus(session, BudsWatchProtocol.encodeTrack(media.title, media.artist))
                        }
                    }
                    is BudsWatchProtocol.WatchCommand.RequestArt -> {
                        val pixels = mediaBridge.artworkFor(cmd.artGen)
                        if (pixels != null) {
                            if (artJob?.isActive == true && activeArtGen == cmd.artGen) {
                                // Already streaming chunks for this generation; avoid cancelling at 3s retry.
                            } else {
                                artJob?.cancel()
                                activeArtGen = cmd.artGen
                                artJob = scope.launch {
                                    try {
                                        val chunks = BudsWatchProtocol.encodeArtworkChunks(cmd.artGen, pixels)
                                        for (chunk in chunks) {
                                            if (!tryPushStatus(session, chunk)) break
                                            delay(25L)
                                        }
                                    } finally {
                                        if (activeArtGen == cmd.artGen) activeArtGen = 0L
                                    }
                                }
                            }
                        }
                    }
                    is BudsWatchProtocol.WatchCommand.MediaKey -> {
                        mediaBridge.handleCommand(cmd.op)
                        delay(120L)
                        mediaFlow.value = mediaBridge.snapshot()
                        lastSentStatusSig = null
                        forcePush.tryEmit(Unit)
                    }
                    is BudsWatchProtocol.WatchCommand.SetVolume -> {
                        mediaBridge.setVolume(cmd.volume)
                        mediaFlow.value = mediaBridge.snapshot()
                        lastSentStatusSig = null
                        forcePush.tryEmit(Unit)
                    }
                    is BudsWatchProtocol.WatchCommand.Seek -> {
                        mediaBridge.seekToSec(cmd.posSec)
                        delay(120L)
                        mediaFlow.value = mediaBridge.snapshot()
                        lastSentStatusSig = null
                        forcePush.tryEmit(Unit)
                    }
                    else -> {
                        applyBudsCommand(cmd)
                        lastSentStatusSig = null
                        forcePush.tryEmit(Unit)
                    }
                }
                refreshNotification()
            }
        } finally {
            artJob?.cancel()
            callerJob.cancel()
            waCallJob.cancel()
            mediaPollJob.cancel()
            pushJob.cancel()
            reconnectJob.cancel()
        }
    }

    private suspend fun tryPushStatus(session: WatchKSession, payload: ByteArray): Boolean {
        return try {
            session.send(payload)
            hub.watchBridge.update {
                it.copy(appOpenOnWatch = true, txCount = it.txCount + 1)
            }
            true
        } catch (_: WatchWireError.NoApp) {
            hub.watchBridge.update { it.copy(appOpenOnWatch = false) }
            false
        } catch (_: WatchWireError.Refused) {
            false
        } catch (_: WatchWireError.Timeout) {
            false
        }
    }

    private suspend fun applyBudsCommand(cmd: BudsWatchProtocol.WatchCommand) {
        if (hub.connection.status.value !is LinkStatus.Connected) {
            ensureEarbudsIfAudioConnected(waitForOpen = true)
        }
        val conn = hub.connection
        if (conn.status.value !is LinkStatus.Connected) return

        when (cmd) {
            is BudsWatchProtocol.WatchCommand.SetAnc -> {
                val ancTarget = BudsWatchProtocol.ancCommandValue(cmd.mode)
                withContext(Dispatchers.Main.immediate) {
                    if (conn.state.value.number(Command.ANC_MODE) != ancTarget) {
                        conn.set(Command.ANC_MODE, ancTarget)
                    }
                }
                delay(180)
                val strength = BudsWatchProtocol.ancStrengthName(cmd.mode)
                if (strength != null) {
                    val hasStrength = withTimeoutOrNull(800L) {
                        conn.settings.first { BudsWatchProtocol.hasSetting(it, "noise_strength") }
                    } != null || BudsWatchProtocol.hasSetting(conn.settings.value, "noise_strength")
                    if (hasStrength) {
                        withContext(Dispatchers.Main.immediate) {
                            conn.changeSetting(SettingChange.Choice("noise_strength", strength))
                        }
                    }
                }
            }
            is BudsWatchProtocol.WatchCommand.SetBass -> {
                if (cmd.level <= 0) {
                    withContext(Dispatchers.Main.immediate) {
                        conn.changeSetting(SettingChange.Toggle("bass_boost", false))
                    }
                } else {
                    val isOn = BudsWatchProtocol.findToggle(conn.settings.value, "bass_boost") == true
                    if (!isOn) {
                        withContext(Dispatchers.Main.immediate) {
                            conn.changeSetting(SettingChange.Toggle("bass_boost", true))
                        }
                        withTimeoutOrNull(800L) {
                            conn.settings.first { BudsWatchProtocol.hasSetting(it, "bass_level") }
                        }
                    }
                    withContext(Dispatchers.Main.immediate) {
                        conn.changeSetting(SettingChange.Level("bass_level", cmd.level.coerceIn(1, 5)))
                    }
                }
            }
            is BudsWatchProtocol.WatchCommand.SetEq -> {
                val groups = conn.settings.value
                withContext(Dispatchers.Main.immediate) {
                    when {
                        BudsWatchProtocol.hasSetting(groups, "dirac_eq") -> {
                            conn.changeSetting(
                                SettingChange.Choice("dirac_eq", BudsWatchProtocol.diracOptionForWatchEq(cmd.preset)),
                            )
                        }
                        BudsWatchProtocol.hasSetting(groups, "eq_preset") -> {
                            conn.changeSetting(
                                SettingChange.Choice("eq_preset", BudsWatchProtocol.eqPresetOptionForWatchEq(cmd.preset)),
                            )
                        }
                        else -> {
                            val target = (cmd.preset - 1).coerceAtLeast(0)
                            val list = hub.equalizer.state.value?.profiles.orEmpty()
                            if (list.isNotEmpty()) hub.equalizer.select(list[target % list.size])
                        }
                    }
                }
            }
            is BudsWatchProtocol.WatchCommand.SetLowLatency -> {
                withContext(Dispatchers.Main.immediate) {
                    conn.set(Command.GAME_MODE, if (cmd.on) 1 else 0)
                }
            }
            is BudsWatchProtocol.WatchCommand.SetSpatial -> {
                withContext(Dispatchers.Main.immediate) {
                    conn.changeSetting(SettingChange.Toggle("spatial_audio", cmd.on))
                }
            }
            is BudsWatchProtocol.WatchCommand.SetInEar -> {
                withContext(Dispatchers.Main.immediate) {
                    conn.set(Command.IN_EAR_DETECTION, if (cmd.on) 1 else 0)
                }
            }
            is BudsWatchProtocol.WatchCommand.SetFindMask -> {
                val wantL = (cmd.mask and 1) != 0
                val wantR = (cmd.mask and 2) != 0
                withContext(Dispatchers.Main.immediate) {
                    val curL = conn.state.value.switch(Command.FIND_LEFT) == true
                    val curR = conn.state.value.switch(Command.FIND_RIGHT) == true
                    if (cmd.mask == 0 || wantL != curL) conn.set(Command.FIND_LEFT, if (wantL) 1 else 0)
                    if (cmd.mask == 0 || wantR != curR) conn.set(Command.FIND_RIGHT, if (wantR) 1 else 0)
                }
            }
            else -> Unit
        }
    }

    @SuppressLint("MissingPermission")
    private suspend fun ensureEarbudsIfAudioConnected(waitForOpen: Boolean = false) {
        if (!hub.hasPermission()) return
        val status = hub.connection.status.value
        if (status is LinkStatus.Connected || status is LinkStatus.Connecting || status is LinkStatus.Reconnecting) return
        val target = pickTargetEarbuds() ?: return
        if (hub.audio.connected(target.address) == false) return
        withContext(Dispatchers.Main.immediate) {
            hub.connection.connect(target)
        }
        if (waitForOpen) {
            withTimeoutOrNull(4_000L) {
                hub.connection.status.first { it is LinkStatus.Connected }
            }
        }
    }

    private fun pickTargetEarbuds(): Paired? {
        val paired = hub.pairedEarbuds()
        if (paired.isEmpty()) return null
        val last = hub.prefs.getString("last", null)
        if (last != null) {
            paired.firstOrNull { it.address == last }?.let { return it }
        }
        return paired.firstOrNull { it.brand == Brand.NOTHING } ?: paired.firstOrNull()
    }

    private data class SnapshotInput(
        val status: LinkStatus,
        val state: EarbudState,
        val groups: List<io.github.omegadestroyer.pairfree.protocol.SettingGroup>,
        val eq: io.github.omegadestroyer.pairfree.eq.EqState?,
        val media: MediaSnapshot,
    )

    @SuppressLint("MissingPermission")
    private fun refreshNotification() {
        if (!canNotify(this)) return
        val n = buildNotification(hub.watchBridge.state.value, hub.connection.status.value)
        getSystemService(NotificationManager::class.java)?.notify(NOTIFICATION_ID, n)
    }

    private fun buildNotification(bridge: WatchBridgeUiState, link: LinkStatus): Notification {
        val watchPart = if (bridge.watchConnected) {
            bridge.watchName ?: "Watch connected"
        } else {
            "Waiting for watch"
        }
        val budsPart = when (link) {
            is LinkStatus.Connected -> "${link.device.name} ready"
            is LinkStatus.Connecting, is LinkStatus.Reconnecting -> "Buds connecting…"
            else -> "Buds idle"
        }
        val open = PendingIntent.getActivity(
            this,
            0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE,
        )
        return NotificationCompat.Builder(this, CHANNEL)
            .setSmallIcon(R.drawable.ic_status)
            .setContentTitle(getString(R.string.watch_bridge_title))
            .setContentText("$watchPart · $budsPart")
            .setContentIntent(open)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .build()
    }

    companion object {
        private const val TAG = "WatchBridge"
        private const val CHANNEL = "watch_bridge"
        private const val NOTIFICATION_ID = 2
        private const val RECONNECT_WAIT_MS = 10_000L
        private const val KEY_SECRET_PREFIX = "watch_secret_"
        private const val ACTION_START = "io.github.omegadestroyer.pairfree.watch.START"
        private const val ACTION_STOP = "io.github.omegadestroyer.pairfree.watch.STOP"

        fun createChannel(context: Context) {
            val channel = NotificationChannel(
                CHANNEL,
                context.getString(R.string.watch_bridge_title),
                NotificationManager.IMPORTANCE_LOW,
            ).apply {
                description = context.getString(R.string.watch_bridge_subtitle)
                setShowBadge(false)
            }
            context.getSystemService(NotificationManager::class.java)?.createNotificationChannel(channel)
        }

        fun start(context: Context) {
            val intent = Intent(context, WatchBridgeService::class.java).setAction(ACTION_START)
            try {
                ContextCompat.startForegroundService(context, intent)
            } catch (_: IllegalStateException) {
            }
        }

        fun stop(context: Context) {
            val intent = Intent(context, WatchBridgeService::class.java).setAction(ACTION_STOP)
            try {
                context.startService(intent)
            } catch (_: IllegalStateException) {
            }
        }
    }
}
