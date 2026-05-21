package com.gp.tabletalert.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicines")
data class MedicineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val dosage: String,
    val type: MedicineType,
    val stockCount: Int,
    val reminderTimes: List<String>, // ["08:00", "20:00"] — stored via TypeConverter
    val isActive: Boolean = true
)

enum class MedicineType {
    TABLET, CAPSULE, SYRUP, INJECTION, DROP, OTHER
}
