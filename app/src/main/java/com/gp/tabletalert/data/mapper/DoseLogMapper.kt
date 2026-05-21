package com.gp.tabletalert.data.mapper

import com.gp.tabletalert.data.local.entity.DoseLogEntity
import com.gp.tabletalert.domain.model.DoseLog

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
