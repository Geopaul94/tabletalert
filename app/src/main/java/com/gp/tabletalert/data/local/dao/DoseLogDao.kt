package com.gp.tabletalert.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.gp.tabletalert.data.local.entity.DoseLogEntity
import com.gp.tabletalert.data.local.entity.DoseStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface DoseLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: DoseLogEntity): Long

    @Update
    suspend fun update(log: DoseLogEntity)

    @Query("SELECT * FROM dose_logs WHERE date = :date ORDER BY scheduledTime ASC")
    fun getLogsForDate(date: String): Flow<List<DoseLogEntity>>

    @Query("SELECT * FROM dose_logs WHERE medicineId = :medicineId ORDER BY date DESC, scheduledTime DESC")
    fun getLogsForMedicine(medicineId: Long): Flow<List<DoseLogEntity>>

    @Query("""
        UPDATE dose_logs SET status = :status, takenAt = :takenAt
        WHERE id = :id
    """)
    suspend fun updateStatus(id: Long, status: DoseStatus, takenAt: Long?)

    @Query("""
        SELECT COUNT(*) FROM dose_logs
        WHERE medicineId = :medicineId AND status = 'TAKEN'
        AND date >= :fromDate
    """)
    suspend fun getTakenCount(medicineId: Long, fromDate: String): Int

    @Query("""
        UPDATE dose_logs SET status = 'MISSED'
        WHERE status = 'PENDING' AND date = :date AND scheduledTime < :cutoffTime
    """)
    suspend fun markOverdueAsMissed(date: String, cutoffTime: String)

    @Query("SELECT * FROM dose_logs WHERE date = :date AND status = 'PENDING'")
    suspend fun getPendingForDate(date: String): List<DoseLogEntity>

    // Returns consecutive taken days for streak calculation
    @Query("""
        SELECT DISTINCT date FROM dose_logs
        WHERE medicineId = :medicineId AND status = 'TAKEN'
        ORDER BY date DESC
    """)
    suspend fun getTakenDates(medicineId: Long): List<String>
}
