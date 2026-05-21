package com.gp.tabletalert.domain.repository

import com.gp.tabletalert.domain.model.DoseLog
import com.gp.tabletalert.domain.model.Medicine
import kotlinx.coroutines.flow.Flow

interface MedicineRepository {
    fun getAllActiveMedicines(): Flow<List<Medicine>>
    fun getLowStockMedicines(): Flow<List<Medicine>>
    fun getLogsForDate(date: String): Flow<List<DoseLog>>
    fun getLogsForMedicine(medicineId: Long): Flow<List<DoseLog>>

    suspend fun addMedicine(medicine: Medicine): Long
    suspend fun updateMedicine(medicine: Medicine)
    suspend fun deleteMedicine(medicine: Medicine)

    suspend fun markDoseTaken(logId: Long, medicineId: Long)
    suspend fun markOverdueAsMissed(date: String, cutoffTime: String)

    suspend fun generateDailySchedule(date: String)
    suspend fun getStreakForMedicine(medicineId: Long): Int
}
