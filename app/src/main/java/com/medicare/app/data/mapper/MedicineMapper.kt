package com.medicare.app.data.mapper

import com.medicare.app.data.local.entity.MedicineEntity
import com.medicare.app.domain.model.Medicine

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
