package com.gp.tabletalert.domain.model

import com.gp.tabletalert.data.local.entity.MedicineType

data class Medicine(
    val id: Long = 0,
    val name: String,
    val dosage: String,
    val type: MedicineType,
    val stockCount: Int,
    val reminderTimes: List<String>,
    val isActive: Boolean = true
) {
    val isLowStock: Boolean get() = stockCount <= 5
}
