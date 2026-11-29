package io.github.omegadestroyer.pairfree.watch

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.PendingIntent
import android.app.Person
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import android.provider.ContactsContract
import android.service.notification.StatusBarNotification
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CallOverride(
    val number: String,
    val name: String,
    val atMs: Long = System.currentTimeMillis(),
)

data class WhatsAppCallState(
    val caller: String,
    val atMs: Long = System.currentTimeMillis(),
)

/**
 * Resolves the exact phone-saved contact name for incoming calls via two paths:
 * 1) `ACTION_PHONE_STATE_CHANGED` + `ContactsContract.PhoneLookup` (`READ_PHONE_STATE` + `READ_CALL_LOG` + `READ_CONTACTS`)
 * 2) Ongoing incoming `Notification.CATEGORY_CALL` via [WatchMediaListenerService] (`NotificationListenerService`)
 *    plus WhatsApp / WhatsApp Business incoming call notifications with watch Answer / Decline actions.
 */
object WatchCallerBridge {
    const val WA_CMD_PREFIX = 0xFE
    const val WA_EVENT_SLOT = 0xFD
    const val WA_ACTION_ACCEPT = 1
    const val WA_ACTION_DECLINE = 2

    private val _override = MutableStateFlow<CallOverride?>(null)
    val overrideFlow: StateFlow<CallOverride?> = _override.asStateFlow()

    private val _waCall = MutableStateFlow<WhatsAppCallState?>(null)
    val waCallFlow: StateFlow<WhatsAppCallState?> = _waCall.asStateFlow()

    @Volatile private var activeNotifKey: String? = null
    @Volatile private var telephonyRinging: Boolean = false
    @Volatile private var callActive: Boolean = false
    @Volatile private var activeNumber: String = ""

    @Volatile private var activeWaNotifKey: String? = null
    @Volatile private var waAnswerIntent: PendingIntent? = null
    @Volatile private var waDeclineIntent: PendingIntent? = null

    fun hasContactCallerPermissions(context: Context): Boolean =
        hasPerm(context, Manifest.permission.READ_PHONE_STATE) &&
            hasPerm(context, Manifest.permission.READ_CALL_LOG) &&
            hasPerm(context, Manifest.permission.READ_CONTACTS)

    fun onCallNotificationPosted(context: Context, sbn: StatusBarNotification?) {
        if (sbn != null && isWhatsAppPackage(sbn.packageName)) {
            handleWhatsAppCallNotification(context, sbn)
            return
        }
        val notif = sbn?.notification ?: return
        if (notif.category != Notification.CATEGORY_CALL) return

        val extras = notif.extras
        val callType = extras.getInt("android.callType", -1)
        val ongoing = (notif.flags and Notification.FLAG_ONGOING_EVENT) != 0
        val audioMode = runCatching { context.getSystemService(AudioManager::class.java)?.mode }.getOrNull()
        val isRingingSignal = telephonyRinging ||
            audioMode == AudioManager.MODE_RINGTONE ||
            callType == 1 || // Notification.CallStyle.CALL_TYPE_INCOMING
            (ongoing && notif.fullScreenIntent != null)
        if (!isRingingSignal) return

        activeNotifKey = sbn.key

        val person: Person? = if (Build.VERSION.SDK_INT >= 33) {
            extras.getParcelable(Notification.EXTRA_CALL_PERSON, Person::class.java)
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelable(Notification.EXTRA_CALL_PERSON)
        }
        val peopleList: List<Person> = if (Build.VERSION.SDK_INT >= 33) {
            extras.getParcelableArrayList(Notification.EXTRA_PEOPLE_LIST, Person::class.java).orEmpty()
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelableArrayList<Person>(Notification.EXTRA_PEOPLE_LIST).orEmpty()
        }

        val rawPersonUri = person?.uri?.removePrefix("tel:")?.trim()
            ?: peopleList.firstOrNull()?.uri?.removePrefix("tel:")?.trim()
            ?: ""
        val rawTitle = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?.trim().orEmpty()
        val rawText = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()?.trim().orEmpty()
        val personName = person?.name?.toString()?.trim().orEmpty()
            .ifEmpty { peopleList.firstOrNull()?.name?.toString()?.trim().orEmpty() }

        val candidateNumber = listOf(activeNumber, rawPersonUri, rawTitle, rawText)
            .firstOrNull { it.isNotEmpty() && isPhoneLike(it) }
            .orEmpty()
        if (candidateNumber.isNotEmpty()) activeNumber = candidateNumber

        // Prefer exact Android Contacts PhoneLookup name whenever number & READ_CONTACTS are available.
        val lookedUp = if (candidateNumber.isNotEmpty()) lookupContactName(context, candidateNumber) else null
        val bestName = lookedUp
            ?: listOf(personName, rawTitle).firstOrNull { it.isNotEmpty() && !isPhoneLike(it) }

        if (bestName != null) {
            publish(candidateNumber, bestName)
        }
    }

    fun onCallNotificationRemoved(sbn: StatusBarNotification?) {
        if (sbn == null) return
        if (sbn.key == activeWaNotifKey) {
            clearWhatsAppCall()
        }
        if (sbn.key == activeNotifKey) {
            activeNotifKey = null
            if (!telephonyRinging && !callActive) {
                clear()
            }
        }
    }

    private fun handleWhatsAppCallNotification(context: Context, sbn: StatusBarNotification) {
        val notif = sbn.notification ?: return
        val extras = notif.extras
        val actions = notif.actions.orEmpty()
        val (ansIdx, decIdx) = classifyCallActions(actions.map { it.title?.toString() })
        val callType = extras.getInt("android.callType", -1)
        val ongoing = (notif.flags and Notification.FLAG_ONGOING_EVENT) != 0
        val audioMode = runCatching { context.getSystemService(AudioManager::class.java)?.mode }.getOrNull()
        val incoming = shouldTreatAsIncomingWhatsAppCall(
            category = notif.category,
            callType = callType,
            ongoing = ongoing,
            hasFullScreenIntent = notif.fullScreenIntent != null,
            ringtoneActive = audioMode == AudioManager.MODE_RINGTONE,
            answerIdx = ansIdx,
            declineIdx = decIdx,
        )
        if (!incoming) {
            if (sbn.key == activeWaNotifKey) {
                clearWhatsAppCall()
            }
            return
        }

        val (personName, rawTitle) = extractNames(extras)
        val rawCaller = personName.ifEmpty { rawTitle }
        val resolved = if (rawCaller.isNotEmpty() && isPhoneLike(rawCaller)) {
            lookupContactName(context, rawCaller) ?: rawCaller
        } else {
            rawCaller
        }.ifEmpty { "WhatsApp" }

        activeWaNotifKey = sbn.key
        waAnswerIntent = ansIdx?.let { actions[it].actionIntent }
        waDeclineIntent = decIdx?.let { actions[it].actionIntent }

        val prev = _waCall.value
        if (prev == null || prev.caller != resolved) {
            _waCall.value = WhatsAppCallState(caller = resolved)
        }
    }

    private fun extractNames(extras: android.os.Bundle): Pair<String, String> {
        val person: Person? = if (Build.VERSION.SDK_INT >= 33) {
            extras.getParcelable(Notification.EXTRA_CALL_PERSON, Person::class.java)
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelable(Notification.EXTRA_CALL_PERSON)
        }
        val peopleList: List<Person> = if (Build.VERSION.SDK_INT >= 33) {
            extras.getParcelableArrayList(Notification.EXTRA_PEOPLE_LIST, Person::class.java).orEmpty()
        } else {
            @Suppress("DEPRECATION")
            extras.getParcelableArrayList<Person>(Notification.EXTRA_PEOPLE_LIST).orEmpty()
        }
        val personName = person?.name?.toString()?.trim().orEmpty()
            .ifEmpty { peopleList.firstOrNull()?.name?.toString()?.trim().orEmpty() }
        val rawTitle = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?.trim().orEmpty()
        return personName to rawTitle
    }

    fun isWhatsAppPackage(pkg: String?): Boolean = pkg == "com.whatsapp" || pkg == "com.whatsapp.w4b"

    fun classifyCallActions(titles: List<String?>): Pair<Int?, Int?> {
        var answerIdx: Int? = null
        var declineIdx: Int? = null
        for ((i, raw) in titles.withIndex()) {
            val t = raw?.trim()?.lowercase().orEmpty()
            if (t.isEmpty()) continue
            if (answerIdx == null && (t.contains("answer") || t.contains("accept") || t.contains("pick up"))) {
                answerIdx = i
            } else if (declineIdx == null && (t.contains("decline") || t.contains("reject") || t.contains("dismiss") || t.contains("ignore"))) {
                declineIdx = i
            }
        }
        return answerIdx to declineIdx
    }

    fun shouldTreatAsIncomingWhatsAppCall(
        category: String?,
        callType: Int,
        ongoing: Boolean,
        hasFullScreenIntent: Boolean,
        ringtoneActive: Boolean,
        answerIdx: Int?,
        declineIdx: Int?,
    ): Boolean {
        if (callType == 2 || callType == 3) return false // active ongoing or screening call
        if (answerIdx != null) return true
        return category == Notification.CATEGORY_CALL &&
            declineIdx != null &&
            (callType == 1 || (ongoing && (hasFullScreenIntent || ringtoneActive)))
    }

    fun onWatchWhatsAppAction(action: Int) {
        val intent = when (action) {
            WA_ACTION_ACCEPT -> waAnswerIntent
            WA_ACTION_DECLINE -> waDeclineIntent
            else -> null
        }
        clearWhatsAppCall()
        if (intent != null) {
            runCatching { intent.send() }
        }
    }

    fun clearWhatsAppCall() {
        activeWaNotifKey = null
        waAnswerIntent = null
        waDeclineIntent = null
        _waCall.value = null
    }

    fun encodeWhatsAppCallPayload(name: String): ByteArray {
        val clean = name.trim().ifEmpty { "WhatsApp" }
        val bytes = utf8PrefixBytes(clean, 28)
        val out = ByteArray(2 + bytes.size)
        out[0] = WA_CMD_PREFIX.toByte()
        out[1] = 0x01
        bytes.copyInto(out, 2)
        return out
    }

    fun encodeWhatsAppClearPayload(): ByteArray = byteArrayOf(WA_CMD_PREFIX.toByte(), 0x00)

    fun onPhoneStateChanged(context: Context, state: String?, incomingNumber: String?) {
        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                telephonyRinging = true
                callActive = true
                val num = incomingNumber?.trim().orEmpty()
                if (num.isNotEmpty()) activeNumber = num
                val targetNum = num.ifEmpty { activeNumber }
                if (targetNum.isNotEmpty()) {
                    val saved = lookupContactName(context, targetNum)
                    if (saved != null) {
                        publish(targetNum, saved)
                    }
                }
            }
            TelephonyManager.EXTRA_STATE_IDLE -> {
                telephonyRinging = false
                callActive = false
                activeNumber = ""
                activeNotifKey = null
                clear()
            }
            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                telephonyRinging = false
                callActive = true
                val cur = _override.value
                if (cur != null && activeNumber.isNotEmpty() && cur.number.isEmpty()) {
                    _override.value = cur.copy(number = activeNumber)
                }
            }
        }
    }

    fun registerPhoneReceiver(context: Context): BroadcastReceiver? {
        if (!hasPerm(context, Manifest.permission.READ_PHONE_STATE)) return null
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context, intent: Intent?) {
                if (intent?.action != TelephonyManager.ACTION_PHONE_STATE_CHANGED) return
                val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
                @Suppress("DEPRECATION")
                val num = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
                onPhoneStateChanged(ctx, state, num)
            }
        }
        val filter = IntentFilter(TelephonyManager.ACTION_PHONE_STATE_CHANGED)
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
        } else {
            @Suppress("DEPRECATION")
            context.registerReceiver(receiver, filter)
        }
        return receiver
    }

    @SuppressLint("Range")
    fun lookupContactName(context: Context, phoneNumber: String): String? {
        if (!hasPerm(context, Manifest.permission.READ_CONTACTS)) return null
        val cleaned = phoneNumber.trim()
        if (cleaned.isEmpty()) return null
        return runCatching {
            val uri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
                Uri.encode(cleaned),
            )
            context.contentResolver.query(
                uri,
                arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME),
                null,
                null,
                null,
            )?.use { cursor ->
                if (cursor.moveToFirst()) {
                    cursor.getString(0)?.trim()?.takeIf { it.isNotEmpty() && !isPhoneLike(it) }
                } else {
                    null
                }
            }
        }.getOrNull()
    }

    private fun publish(number: String, name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty() || isPhoneLike(cleanName)) return
        val next = CallOverride(number.trim(), cleanName)
        val prev = _override.value
        if (prev == null || prev.number != next.number || prev.name != next.name) {
            _override.value = next
        }
    }

    fun clear() {
        _override.value = null
    }

    private fun hasPerm(context: Context, perm: String): Boolean =
        ContextCompat.checkSelfPermission(context, perm) == PackageManager.PERMISSION_GRANTED

    /** Encodes `WatchCmd.CALLER_NAME` payload: `[num_len, ...num..., ...name...]`, or `null` if invalid. */
    fun encodeCallerPayload(number: String, name: String): ByteArray? {
        val cleanName = name.trim()
        if (cleanName.isEmpty() || isPhoneLike(cleanName)) return null
        val numBytes = utf8PrefixBytes(number.trim(), 27)
        val nameBytes = utf8PrefixBytes(cleanName, 48)
        if (nameBytes.isEmpty()) return null
        val out = ByteArray(1 + numBytes.size + nameBytes.size)
        out[0] = numBytes.size.toByte()
        numBytes.copyInto(out, 1)
        nameBytes.copyInto(out, 1 + numBytes.size)
        return out
    }

    fun isPhoneLike(raw: String): Boolean {
        val s = raw.trim()
        if (s.isEmpty()) return true
        var digits = 0
        var phoneOnly = true
        for (ch in s) {
            if (ch.isDigit()) {
                digits++
            } else if (ch !in "+-() .*#") {
                phoneOnly = false
                break
            }
        }
        if (phoneOnly && digits >= 3) return true
        val lower = s.lowercase()
        return lower.startsWith("unknown") || lower.startsWith("private")
    }

    private fun utf8PrefixBytes(s: String, maxBytes: Int): ByteArray {
        val raw = s.toByteArray(Charsets.UTF_8)
        if (raw.size <= maxBytes) return raw
        var end = maxBytes
        while (end > 0 && (raw[end].toInt() and 0xC0) == 0x80) {
            end--
        }
        return raw.copyOf(end)
    }
}
