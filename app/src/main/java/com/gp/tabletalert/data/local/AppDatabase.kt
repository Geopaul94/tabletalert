package com.gp.tabletalert.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.gp.tabletalert.data.local.dao.DoseLogDao
import com.gp.tabletalert.data.local.dao.MedicineDao
import com.gp.tabletalert.data.local.entity.DoseLogEntity
import com.gp.tabletalert.data.local.entity.MedicineEntity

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
