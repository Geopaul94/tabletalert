package com.gp.tabletalert.data.local

import androidx.room.TypeConverter
import com.gp.tabletalert.data.local.entity.DoseStatus
import com.gp.tabletalert.data.local.entity.MedicineType

class Converters {

    @TypeConverter
    fun fromReminderTimes(times: List<String>): String = times.joinToString(",")

    @TypeConverter
    fun toReminderTimes(value: String): List<String> =
        if (value.isBlank()) emptyList() else value.split(",")

    @TypeConverter
    fun fromMedicineType(type: MedicineType): String = type.name

    @TypeConverter
    fun toMedicineType(value: String): MedicineType = MedicineType.valueOf(value)

    @TypeConverter
    fun fromDoseStatus(status: DoseStatus): String = status.name

    @TypeConverter
    fun toDoseStatus(value: String): DoseStatus = DoseStatus.valueOf(value)
}
