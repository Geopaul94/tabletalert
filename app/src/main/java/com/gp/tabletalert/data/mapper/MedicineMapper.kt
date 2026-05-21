package com.gp.tabletalert.data.mapper

import com.gp.tabletalert.data.local.entity.MedicineEntity
import com.gp.tabletalert.domain.model.Medicine

fun MedicineEntity.toDomain() = Medicine(
    id = id,
    name = name,
    dosage = dosage,
    type = type,
    stockCount = stockCount,
    reminderTimes = reminderTimes,
    isActive = isActive
)

fun Medicine.toEntity() = MedicineEntity(
    id = id,
    name = name,
    dosage = dosage,
    type = type,
    stockCount = stockCount,
    reminderTimes = reminderTimes,
    isActive = isActive
)
