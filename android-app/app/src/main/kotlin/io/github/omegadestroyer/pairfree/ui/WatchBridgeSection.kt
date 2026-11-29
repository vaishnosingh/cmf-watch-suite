package io.github.omegadestroyer.pairfree.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import io.github.omegadestroyer.pairfree.R
import io.github.omegadestroyer.pairfree.ui.theme.Look
import io.github.omegadestroyer.pairfree.watch.WatchBridgeUiState

@Composable
internal fun WatchBridgeSection(
    bridge: WatchBridgeUiState,
    onToggle: (Boolean) -> Unit,
    onReconnect: () -> Unit,
    compact: Boolean = false,
) {
    val context = LocalContext.current
    val c = Look.colors
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) {
        onToggle(true)
    }
    val callerPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) {
        onReconnect()
    }

    fun enableWithPermissions() {
        val needed = buildList {
            if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS,
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                add(Manifest.permission.POST_NOTIFICATIONS)
            }
            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.BLUETOOTH_SCAN,
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                add(Manifest.permission.BLUETOOTH_SCAN)
            }
        }
        if (needed.isNotEmpty()) {
            permissionLauncher.launch(needed.toTypedArray())
        } else {
            onToggle(true)
        }
    }

    Panel {
        Label(stringResource(R.string.watch_bridge_title))
        if (!compact) {
            Text(
                stringResource(R.string.watch_bridge_subtitle),
                style = Look.type.small,
                color = c.secondaryText,
            )
        }
        SwitchRow(
            stringResource(R.string.watch_bridge_toggle),
            on = bridge.enabled,
            onChange = { want ->
                if (want) enableWithPermissions() else onToggle(false)
            },
        )
        if (bridge.enabled) {
            Divider()
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val statusText = when {
                    bridge.watchConnected -> stringResource(
                        R.string.watch_bridge_connected,
                        bridge.watchName ?: "CMF Watch",
                    )
                    bridge.running -> stringResource(R.string.watch_bridge_waiting)
                    else -> stringResource(R.string.watch_bridge_starting)
                }
                Text(
                    statusText,
                    color = if (bridge.watchConnected) c.accent else c.text,
                )
                if (bridge.watchConnected) {
                    Text(
                        stringResource(
                            if (bridge.appOpenOnWatch) R.string.watch_bridge_app_open else R.string.watch_bridge_app_idle,
                        ),
                        style = Look.type.small,
                        color = c.secondaryText,
                    )
                }
                bridge.lastCommand?.let { cmd ->
                    Text(
                        stringResource(R.string.watch_bridge_last_cmd, cmd, bridge.rxCount, bridge.txCount),
                        style = Look.type.small,
                        color = c.secondaryText,
                    )
                }
                bridge.lastError?.let { err ->
                    Text(err, style = Look.type.small, color = c.destructive)
                }
            }
            if (!bridge.mediaAccessGranted) {
                Text(
                    stringResource(R.string.watch_bridge_media_note),
                    style = Look.type.small,
                    color = c.secondaryText,
                )
                AppButton(
                    stringResource(R.string.watch_bridge_media_btn),
                    { context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) },
                    Modifier.fillMaxWidth(),
                )
            }
            if (!bridge.contactsAccessGranted) {
                Text(
                    stringResource(R.string.watch_bridge_caller_note),
                    style = Look.type.small,
                    color = c.secondaryText,
                )
                AppButton(
                    stringResource(R.string.watch_bridge_caller_btn),
                    {
                        callerPermLauncher.launch(
                            arrayOf(
                                Manifest.permission.READ_PHONE_STATE,
                                Manifest.permission.READ_CALL_LOG,
                                Manifest.permission.READ_CONTACTS,
                            ),
                        )
                    },
                    Modifier.fillMaxWidth(),
                )
            }
            AppButton(
                stringResource(R.string.watch_bridge_reconnect),
                onReconnect,
                Modifier.fillMaxWidth(),
            )
        }
    }
}
