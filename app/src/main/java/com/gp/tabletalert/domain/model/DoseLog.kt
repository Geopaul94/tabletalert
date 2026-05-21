package com.gp.tabletalert.domain.model

import com.gp.tabletalert.data.local.entity.DoseStatus

data class DoseLog(
    val id: Long = 0,
    val medicineId: Long,
    val medicineName: String,
    val scheduledTime: String,
    val date: String,
    val takenAt: Long? = null,
    val status: DoseStatus = DoseStatus.PENDING
) {
    val isTaken: Boolean get() = status == DoseStatus.TAKEN
    val isMissed: Boolean get() = status == DoseStatus.MISSED
    val isPending: Boolean get() = status == DoseStatus.PENDING
}
