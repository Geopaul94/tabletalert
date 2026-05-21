package com.gp.tabletalert.data.repository

import com.gp.tabletalert.data.local.dao.DoseLogDao
import com.gp.tabletalert.data.local.dao.MedicineDao
import com.gp.tabletalert.data.local.entity.DoseLogEntity
import com.gp.tabletalert.data.local.entity.DoseStatus
import com.gp.tabletalert.data.mapper.toDomain
import com.gp.tabletalert.data.mapper.toEntity
import com.gp.tabletalert.domain.model.DoseLog
import com.gp.tabletalert.domain.model.Medicine
import com.gp.tabletalert.domain.repository.MedicineRepository
import com.gp.tabletalert.notification.AlarmScheduler
import com.gp.tabletalert.notification.NotificationHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MedicineRepositoryImpl @Inject constructor(
    private val medicineDao: MedicineDao,
    private val doseLogDao: DoseLogDao,
    private val alarmScheduler: AlarmScheduler,
    private val notificationHelper: NotificationHelper
) : MedicineRepository {

    override fun getAllActiveMedicines(): Flow<List<Medicine>> =
        medicineDao.getAllActive().map { list -> list.map { it.toDomain() } }

    override fun getLowStockMedicines(): Flow<List<Medicine>> =
        medicineDao.getLowStock().map { list -> list.map { it.toDomain() } }

    override fun getLogsForDate(date: String): Flow<List<DoseLog>> =
        doseLogDao.getLogsForDate(date).map { list -> list.map { it.toDomain() } }

    override fun getLogsForMedicine(medicineId: Long): Flow<List<DoseLog>> =
        doseLogDao.getLogsForMedicine(medicineId).map { list -> list.map { it.toDomain() } }

    override suspend fun addMedicine(medicine: Medicine): Long {
        val medicineId = medicineDao.insert(medicine.toEntity())
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        medicine.reminderTimes.forEach { time ->
            val logId = doseLogDao.insert(
                DoseLogEntity(
                    medicineId = medicineId,
                    medicineName = medicine.name,
                    scheduledTime = time,
                    date = today
                )
            )
            // Schedule the notification worker for this dose
            alarmScheduler.scheduleDoseReminder(
                logId = logId,
                medicineId = medicineId,
                medicineName = medicine.name,
                time = time,
                date = today
            )
        }
        return medicineId
    }

    override suspend fun updateMedicine(medicine: Medicine) =
        medicineDao.update(medicine.toEntity())

    override suspend fun deleteMedicine(medicine: Medicine) =
        medicineDao.delete(medicine.toEntity())

    override suspend fun markDoseTaken(logId: Long, medicineId: Long) {
        doseLogDao.updateStatus(logId, DoseStatus.TAKEN, System.currentTimeMillis())
        medicineDao.decrementStock(medicineId)
        // Check stock after decrement and alert if low
        val medicine = medicineDao.getById(medicineId)
        if (medicine != null && medicine.stockCount <= 5) {
            notificationHelper.showLowStockAlert(medicine.name, medicine.stockCount)
        }
    }

    override suspend fun markOverdueAsMissed(date: String, cutoffTime: String) =
        doseLogDao.markOverdueAsMissed(date, cutoffTime)

    override suspend fun generateDailySchedule(date: String) {
        val existing = doseLogDao.getPendingForDate(date)
            .map { it.medicineId to it.scheduledTime }.toSet()
        val medicines = medicineDao.getAllActive().first()
        medicines.forEach { entity ->
            entity.reminderTimes.forEach { time ->
                if ((entity.id to time) !in existing) {
                    val logId = doseLogDao.insert(
                        DoseLogEntity(
                            medicineId = entity.id,
                            medicineName = entity.name,
                            scheduledTime = time,
                            date = date
                        )
                    )
                    alarmScheduler.scheduleDoseReminder(
                        logId = logId,
                        medicineId = entity.id,
                        medicineName = entity.name,
                        time = time,
                        date = date
                    )
                }
            }
        }
    }

    override suspend fun getStreakForMedicine(medicineId: Long): Int {
        val takenDates = doseLogDao.getTakenDates(medicineId)
        if (takenDates.isEmpty()) return 0

        val formatter = DateTimeFormatter.ISO_LOCAL_DATE
        var streak = 0
        var expected = LocalDate.now()

        for (dateStr in takenDates) {
            val date = LocalDate.parse(dateStr, formatter)
            if (date == expected) {
                streak++
                expected = expected.minusDays(1)
            } else {
                break
            }
        }
        return streak
    }
}
