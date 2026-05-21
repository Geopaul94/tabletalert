package com.gp.tabletalert.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.gp.tabletalert.MainActivity
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

const val CHANNEL_REMINDERS = "reminders"
const val CHANNEL_ALERTS = "alerts"

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {

    fun createChannels() {
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_REMINDERS, "Dose Reminders",
                NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Reminds you to take your medicine"
            }
        )
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ALERTS, "Health Alerts",
                NotificationManager.IMPORTANCE_DEFAULT).apply {
                description = "Low stock and missed dose alerts"
            }
        )
    }

    fun showDoseReminder(logId: Long, medicineName: String, time: String) {
        val intent = PendingIntent.getActivity(
            context, logId.toInt(),
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val notification = NotificationCompat.Builder(context, CHANNEL_REMINDERS)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Time to take $medicineName")
            .setContentText("Scheduled at $time")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(intent)
            .setAutoCancel(true)
            .build()

        context.getSystemService(NotificationManager::class.java)
            .notify(logId.toInt(), notification)
    }

    fun showMissedDoseAlert(medicineName: String, time: String) {
        val notification = NotificationCompat.Builder(context, CHANNEL_ALERTS)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("Missed dose: $medicineName")
            .setContentText("You missed your $time dose")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        context.getSystemService(NotificationManager::class.java)
            .notify((medicineName + time).hashCode(), notification)
    }

    fun showLowStockAlert(medicineName: String, remaining: Int) {
        val notification = NotificationCompat.Builder(context, CHANNEL_ALERTS)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("Low stock: $medicineName")
            .setContentText("Only $remaining tablet(s) remaining — restock soon")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        context.getSystemService(NotificationManager::class.java)
            .notify(("low_$medicineName").hashCode(), notification)
    }
}
