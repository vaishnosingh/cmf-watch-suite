package io.github.omegadestroyer.pairfree.watch

import android.content.ComponentName
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.media.AudioManager
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState
import android.net.Uri
import android.os.SystemClock
import android.provider.Settings
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.view.KeyEvent
import java.util.zip.CRC32

/** Registered so Android allows PairFree to inspect active `MediaController` sessions and call notifications. */
class WatchMediaListenerService : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        WatchCallerBridge.onCallNotificationPosted(this, sbn)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        WatchCallerBridge.onCallNotificationRemoved(sbn)
    }
}

data class MediaSnapshot(
    val active: Boolean = false,
    val playing: Boolean = false,
    val title: String = "",
    val artist: String = "",
    val volume: Int = 0,
    val maxVolume: Int = 0,
    val posSec: Int = 0,
    val durSec: Int = 0,
    val artGen: Long = 0L,
    val artRgb332: ByteArray? = null,
) {
    override fun equals(other: Any?): Boolean =
        other is MediaSnapshot &&
            active == other.active &&
            playing == other.playing &&
            title == other.title &&
            artist == other.artist &&
            volume == other.volume &&
            maxVolume == other.maxVolume &&
            posSec == other.posSec &&
            durSec == other.durSec &&
            artGen == other.artGen

    override fun hashCode(): Int {
        var h = active.hashCode()
        h = 31 * h + playing.hashCode()
        h = 31 * h + title.hashCode()
        h = 31 * h + artist.hashCode()
        h = 31 * h + volume
        h = 31 * h + maxVolume
        h = 31 * h + posSec
        h = 31 * h + durSec
        h = 31 * h + artGen.hashCode()
        return h
    }
}

class WatchMediaBridge(private val context: Context) {
    private val audio = context.getSystemService(AudioManager::class.java)
    private val sessions = context.getSystemService(MediaSessionManager::class.java)
    private val component = ComponentName(context, WatchMediaListenerService::class.java)

    private var cachedArtKey: String = ""
    private var cachedArtGen: Long = 0L
    private var cachedArtBytes: ByteArray? = null

    fun hasNotificationAccess(): Boolean {
        val enabled = runCatching {
            Settings.Secure.getString(context.contentResolver, "enabled_notification_listeners")
        }.getOrNull().orEmpty()
        return enabled.contains(component.flattenToString()) || enabled.contains(WatchMediaListenerService::class.java.name)
    }

    fun snapshot(): MediaSnapshot {
        val vol = runCatching { audio?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: 0 }.getOrDefault(0)
        val maxVol = runCatching { audio?.getStreamMaxVolume(AudioManager.STREAM_MUSIC) ?: 0 }.getOrDefault(0)
        val ctrl = activeController()
        if (ctrl == null) {
            return MediaSnapshot(
                active = audio?.isMusicActive == true,
                playing = audio?.isMusicActive == true,
                volume = vol,
                maxVolume = maxVol,
            )
        }
        val meta = ctrl.metadata
        val pb = ctrl.playbackState
        val playing = pb?.state == PlaybackState.STATE_PLAYING
        val title = meta?.getString(MediaMetadata.METADATA_KEY_DISPLAY_TITLE)
            ?: meta?.getString(MediaMetadata.METADATA_KEY_TITLE)
            ?: ""
        val artist = meta?.getString(MediaMetadata.METADATA_KEY_ARTIST)
            ?: meta?.getString(MediaMetadata.METADATA_KEY_ALBUM_ARTIST)
            ?: ""
        val durMs = (meta?.getLong(MediaMetadata.METADATA_KEY_DURATION) ?: 0L).coerceAtLeast(0L)
        val posMs = estimatePositionMs(pb, durMs)
        val bmp = meta?.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART)
            ?: meta?.getBitmap(MediaMetadata.METADATA_KEY_ART)
            ?: meta?.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON)
        val artUri = if (bmp == null) resolveArtworkUri(meta) else null
        val artKey = when {
            bmp != null && !bmp.isRecycled -> "$title|$artist|${bmp.width}x${bmp.height}|${bmp.generationId}"
            artUri != null -> "$title|$artist|uri:$artUri"
            else -> ""
        }
        if (artKey != cachedArtKey) {
            cachedArtKey = artKey
            val resolved = when {
                bmp != null && !bmp.isRecycled -> runCatching { downscaleRgb332(bmp, ART_SIDE, ART_SIDE) }.getOrNull()
                artUri != null -> runCatching {
                    decodeLocalUriBitmap(artUri, ART_SIDE)?.let { decoded ->
                        try {
                            downscaleRgb332(decoded, ART_SIDE, ART_SIDE)
                        } finally {
                            decoded.recycle()
                        }
                    }
                }.getOrNull()
                else -> null
            }
            if (resolved != null) {
                cachedArtBytes = resolved
                val crc = CRC32().apply { update(resolved) }.value
                cachedArtGen = if (crc == 0L) 1L else crc
            } else {
                cachedArtBytes = null
                cachedArtGen = 0L
            }
        }
        return MediaSnapshot(
            active = true,
            playing = playing,
            title = sanitizeAscii(title, 56),
            artist = sanitizeAscii(artist, 56),
            volume = vol,
            maxVolume = maxVol,
            posSec = (posMs / 1000L).toInt().coerceIn(0, 65_535),
            durSec = (durMs / 1000L).toInt().coerceIn(0, 65_535),
            artGen = cachedArtGen,
            artRgb332 = cachedArtBytes,
        )
    }

    fun artworkFor(gen: Long): ByteArray? = cachedArtBytes?.takeIf { gen != 0L && gen == cachedArtGen }

    fun handleCommand(op: Int) {
        val ctrl = activeController()
        when (op) {
            BudsWatchProtocol.MEDIA_TOGGLE -> {
                if (ctrl != null) {
                    val playing = ctrl.playbackState?.state == PlaybackState.STATE_PLAYING
                    if (playing) ctrl.transportControls.pause() else ctrl.transportControls.play()
                } else {
                    sendMediaKey(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE)
                }
            }
            BudsWatchProtocol.MEDIA_PLAY -> {
                if (ctrl != null) ctrl.transportControls.play() else sendMediaKey(KeyEvent.KEYCODE_MEDIA_PLAY)
            }
            BudsWatchProtocol.MEDIA_PAUSE -> {
                if (ctrl != null) ctrl.transportControls.pause() else sendMediaKey(KeyEvent.KEYCODE_MEDIA_PAUSE)
            }
            BudsWatchProtocol.MEDIA_PREV -> {
                if (ctrl != null) ctrl.transportControls.skipToPrevious() else sendMediaKey(KeyEvent.KEYCODE_MEDIA_PREVIOUS)
            }
            BudsWatchProtocol.MEDIA_NEXT -> {
                if (ctrl != null) ctrl.transportControls.skipToNext() else sendMediaKey(KeyEvent.KEYCODE_MEDIA_NEXT)
            }
            BudsWatchProtocol.MEDIA_VOL_DOWN -> {
                audio?.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, 0)
            }
            BudsWatchProtocol.MEDIA_VOL_UP -> {
                audio?.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, 0)
            }
        }
    }

    fun setVolume(vol: Int) {
        val a = audio ?: return
        val max = runCatching { a.getStreamMaxVolume(AudioManager.STREAM_MUSIC) }.getOrDefault(0)
        if (max <= 0) return
        a.setStreamVolume(AudioManager.STREAM_MUSIC, vol.coerceIn(0, max), 0)
    }

    fun seekToSec(posSec: Int) {
        val ctrl = activeController() ?: return
        ctrl.transportControls.seekTo(posSec.toLong() * 1000L)
    }

    private fun resolveArtworkUri(meta: MediaMetadata?): String? {
        if (meta == null) return null
        val candidates = listOf(
            meta.getString(MediaMetadata.METADATA_KEY_ALBUM_ART_URI),
            meta.getString(MediaMetadata.METADATA_KEY_ART_URI),
            meta.getString(MediaMetadata.METADATA_KEY_DISPLAY_ICON_URI),
        )
        return candidates.firstOrNull { raw ->
            if (raw.isNullOrBlank()) return@firstOrNull false
            val scheme = Uri.parse(raw).scheme?.lowercase()
            scheme == "content" || scheme == "file" || scheme == "android.resource"
        }
    }

    private fun decodeLocalUriBitmap(uriStr: String, targetSize: Int): Bitmap? {
        val uri = Uri.parse(uriStr)
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        val opened = context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, bounds)
            true
        } ?: false
        if (!opened || bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
        var sample = 1
        while (bounds.outWidth / (sample * 2) >= targetSize && bounds.outHeight / (sample * 2) >= targetSize) {
            sample *= 2
        }
        val opts = BitmapFactory.Options().apply {
            inSampleSize = sample
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        return context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, opts)
        }
    }

    private fun activeController(): MediaController? {
        if (!hasNotificationAccess()) return null
        val list = runCatching { sessions?.getActiveSessions(component) }.getOrNull().orEmpty()
        return list.firstOrNull { it.playbackState?.state == PlaybackState.STATE_PLAYING }
            ?: list.firstOrNull()
    }

    private fun sendMediaKey(keyCode: Int) {
        val now = SystemClock.uptimeMillis()
        audio?.dispatchMediaKeyEvent(KeyEvent(now, now, KeyEvent.ACTION_DOWN, keyCode, 0))
        audio?.dispatchMediaKeyEvent(KeyEvent(now, now, KeyEvent.ACTION_UP, keyCode, 0))
    }

    private fun estimatePositionMs(pb: PlaybackState?, durMs: Long): Long {
        if (pb == null) return 0L
        var pos = pb.position
        if (pb.state == PlaybackState.STATE_PLAYING && pb.lastPositionUpdateTime > 0) {
            val elapsed = SystemClock.elapsedRealtime() - pb.lastPositionUpdateTime
            pos += (elapsed * pb.playbackSpeed).toLong()
        }
        return if (durMs > 0) pos.coerceIn(0L, durMs) else pos.coerceAtLeast(0L)
    }

    companion object {
        const val ART_SIDE = 48

        internal fun downscaleRgb332(src: Bitmap, w: Int, h: Int): ByteArray? {
            if (src.isRecycled || src.width <= 0 || src.height <= 0) return null
            val swSrc = if (src.config == Bitmap.Config.HARDWARE) {
                src.copy(Bitmap.Config.ARGB_8888, false) ?: return null
            } else {
                src
            }
            val scaled = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            try {
                val canvas = Canvas(scaled)
                val sq = minOf(swSrc.width, swSrc.height)
                val sx = (swSrc.width - sq) / 2
                val sy = (swSrc.height - sq) / 2
                val paint = Paint(Paint.FILTER_BITMAP_FLAG)
                canvas.drawBitmap(swSrc, Rect(sx, sy, sx + sq, sy + sq), Rect(0, 0, w, h), paint)
                val pixels = IntArray(w * h)
                scaled.getPixels(pixels, 0, w, 0, 0, w, h)
                val out = ByteArray(w * h)
                for (i in pixels.indices) {
                    val p = pixels[i]
                    val r = (p shr 16) and 0xFF
                    val g = (p shr 8) and 0xFF
                    val b = p and 0xFF
                    out[i] = (((r and 0xE0)) or ((g and 0xE0) shr 3) or ((b and 0xC0) shr 6)).toByte()
                }
                return out
            } finally {
                scaled.recycle()
                if (swSrc !== src) swSrc.recycle()
            }
        }

        internal fun sanitizeAscii(s: String, maxLen: Int): String {
            val clean = buildString {
                for (ch in s) {
                    if (ch in ' '..'~') append(ch)
                    else if (ch == '\u2019' || ch == '\u2018') append('\'')
                    else if (ch == '\u201C' || ch == '\u201D') append('"')
                    else if (ch == '\u2013' || ch == '\u2014') append('-')
                }
            }.trim()
            return if (clean.length <= maxLen) clean else clean.take(maxLen - 1) + "."
        }
    }
}
