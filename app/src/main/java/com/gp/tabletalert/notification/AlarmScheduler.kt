package com.gp.tabletalert.notification

import android.content.Context
import androidx.work.Data
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.gp.tabletalert.worker.DailyScheduleWorker
import com.gp.tabletalert.worker.MissedDoseWorker
import com.gp.tabletalert.worker.ReminderWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlarmScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val workManager = WorkManager.getInstance(context)

    fun scheduleDoseReminder(
        logId: Long,
        medicineId: Long,
        medicineName: String,
        time: String,
        date: String
    ) {
        val delay = calculateDelayMillis(date, time)
        if (delay <= 0) return

        val data = Data.Builder()
            .putLong("logId", logId)
            .putLong("medicineId", medicineId)
            .putString("medicineName", medicineName)
            .putString("time", time)
            .build()

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(data)
            .addTag("reminder_$logId")
            .build()

        workManager.enqueue(request)

        // Schedule missed-dose check 30 min after reminder
        val missedDelay = delay + TimeUnit.MINUTES.toMillis(30)
        val missedData = Data.Builder()
            .putLong("logId", logId)
            .putLong("medicineId", medicineId)
            .putString("medicineName", medicineName)
            .putString("time", time)
            .putString("date", date)
            .build()

        val missedRequest = OneTimeWorkRequestBuilder<MissedDoseWorker>()
            .setInitialDelay(missedDelay, TimeUnit.MILLISECONDS)
            .setInputData(missedData)
            .addTag("missed_$logId")
            .build()

        workManager.enqueue(missedRequest)
    }

    fun scheduleDailyScheduleWorker() {
        val delay = calculateDelayMillis(
            LocalDate.now().plusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE),
            "00:00"
        )
        val request = OneTimeWorkRequestBuilder<DailyScheduleWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .addTag("daily_schedule")
            .build()
        workManager.enqueue(request)
    }

    fun cancelRemindersForMedicine(medicineId: Long) {
        workManager.cancelAllWorkByTag("medicine_$medicineId")
    }

    private fun calculateDelayMillis(date: String, time: String): Long {
        val scheduled = LocalDateTime.of(
            LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE),
            LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"))
        )
        return ChronoUnit.MILLIS.between(LocalDateTime.now(), scheduled)
    }
}
