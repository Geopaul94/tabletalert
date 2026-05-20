package com.medicare.app.data.mapper

import com.medicare.app.data.local.entity.DoseLogEntity
import com.medicare.app.domain.model.DoseLog

fun DoseLogEntity.toDomain() = DoseLog(
    id = id,
    medicineId = medicineId,
    medicineName = medicineName,
    scheduledTime = scheduledTime,
    date = date,
    takenAt = takenAt,
    status = status
)

fun DoseLog.toEntity() = DoseLogEntity(
    id = id,
    medicineId = medicineId,
    medicineName = medicineName,
    scheduledTime = scheduledTime,
    date = date,
    takenAt = takenAt,
    status = status
)
