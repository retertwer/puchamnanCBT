package com.kiip.premium.app

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import com.kiip.premium.app.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // Handle FCM messages here.
        Log.d(TAG, "From: ${remoteMessage.from}")

        var title = ""
        var message = ""

        // Check if message contains a notification payload.
        remoteMessage.notification?.let {
            title = it.title ?: "Notification"
            message = it.body ?: ""
        }

        // Check if message contains a data payload (usually for custom notifications)
        if (remoteMessage.data.isNotEmpty()) {
            if (title.isEmpty()) title = remoteMessage.data["title"] ?: "KIIP News"
            if (message.isEmpty()) message = remoteMessage.data["message"] ?: remoteMessage.data["body"] ?: ""
        }

        if (title.isNotEmpty() || message.isNotEmpty()) {
            // បន្ថែមទៅក្នុងបញ្ជីសារក្នុង App ដើម្បីឱ្យឡើងលេខ Badge
            NotificationStore.addNotification(
                AppNotification(
                    id = (System.currentTimeMillis() % 10000).toInt(),
                    title = title,
                    message = message,
                    time = "ឥឡូវនេះ"
                )
            )
            
            showNotification(title, message)
        }
    }

    override fun onNewToken(token: String) {
        Log.d(TAG, "Refreshed token: $token")
        // If you want to send messages to this application instance or
        // manage this apps subscriptions on the server side, send the
        // FCM registration token to your app server.
    }

    private fun showNotification(title: String, message: String) {
        val channelId = "kiip_notifications"
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent: PendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
        )

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Since android Oreo notification channel is needed.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "KIIP Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        notificationManager.notify(0, builder.build())
    }

    companion object {
        private const val TAG = "MyFirebaseMsgService"
    }
}
