package com.gp.tabletalert.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.gp.tabletalert.domain.repository.MedicineRepository
import com.gp.tabletalert.notification.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class MissedDoseWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: MedicineRepository,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val logId = inputData.getLong("logId", -1)
        val medicineName = inputData.getString("medicineName") ?: return Result.failure()
        val time = inputData.getString("time") ?: return Result.failure()
        val date = inputData.getString("date") ?: return Result.failure()

        // Mark overdue as missed and notify
        repository.markOverdueAsMissed(date, time)
        notificationHelper.showMissedDoseAlert(medicineName, time)
        return Result.success()
    }
}
