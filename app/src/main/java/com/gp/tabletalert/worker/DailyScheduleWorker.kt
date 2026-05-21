package com.gp.tabletalert.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.gp.tabletalert.domain.repository.MedicineRepository
import com.gp.tabletalert.notification.AlarmScheduler
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@HiltWorker
class DailyScheduleWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: MedicineRepository,
    private val alarmScheduler: AlarmScheduler
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        repository.generateDailySchedule(today)
        // Schedule itself again for the next midnight
        alarmScheduler.scheduleDailyScheduleWorker()
        return Result.success()
    }
}
