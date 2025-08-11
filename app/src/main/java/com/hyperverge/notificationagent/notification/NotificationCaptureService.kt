package com.hyperverge.notificationagent.notification

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log
import com.hyperverge.notificationagent.data.NotificationEntity
import com.hyperverge.notificationagent.data.NotificationRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NotificationCaptureService : NotificationListenerService() {

    private val scope = CoroutineScope(Dispatchers.IO)

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        try {
            val pkg = sbn.packageName ?: "unknown"
            val notif = sbn.notification
            val title = notif.extras.getString("android.title") ?: ""
            val text = notif.extras.getCharSequence("android.text")?.toString() ?: ""
            val time = sbn.postTime

            val entity = NotificationEntity(
                packageName = pkg,
                title = title,
                text = text,
                timestamp = time,
                processed = false
            )

            scope.launch {
                NotificationRepository.getInstance(applicationContext).insert(entity)
            }
        } catch (e: Exception) {
            Log.e("NotifSvc", "Error capturing notification", e)
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        // optional cleanup
    }
}
