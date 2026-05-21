package com.gp.tabletalert.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "dose_logs",
    foreignKeys = [
        ForeignKey(
            entity = MedicineEntity::class,
            parentColumns = ["id"],
            childColumns = ["medicineId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("medicineId"), Index("date")]
)
data class DoseLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicineId: Long,
    val medicineName: String,
    val scheduledTime: String,  // "08:00"
    val date: String,           // "2024-01-15"
    val takenAt: Long? = null,  // epoch millis, null if not yet taken
    val status: DoseStatus = DoseStatus.PENDING
)

enum class DoseStatus {
    PENDING, TAKEN, MISSED
}
