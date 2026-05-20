package com.medicare.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.medicare.app.data.local.dao.DoseLogDao
import com.medicare.app.data.local.dao.MedicineDao
import com.medicare.app.data.local.entity.DoseLogEntity
import com.medicare.app.data.local.entity.MedicineEntity

@Database(
    entities = [MedicineEntity::class, DoseLogEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun medicineDao(): MedicineDao
    abstract fun doseLogDao(): DoseLogDao
}
