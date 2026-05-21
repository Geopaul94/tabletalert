package com.gp.tabletalert.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.gp.tabletalert.notification.AlarmScheduler
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class BootReceiver : BroadcastReceiver() {

    @Inject
    lateinit var alarmScheduler: AlarmScheduler

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            alarmScheduler.scheduleDailyScheduleWorker()
        }
    }
}
