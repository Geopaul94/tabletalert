package com.gp.tabletalert.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gp.tabletalert.domain.model.DoseLog
import com.gp.tabletalert.domain.model.Medicine
import com.gp.tabletalert.domain.repository.MedicineRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MedicineRepository
) : ViewModel() {

    private val today: String = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)

    val todaySchedule: StateFlow<List<DoseLog>> = repository
        .getLogsForDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val lowStockMedicines: StateFlow<List<Medicine>> = repository
        .getLowStockMedicines()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _streaks = MutableStateFlow<Map<Long, Int>>(emptyMap())
    val streaks: StateFlow<Map<Long, Int>> = _streaks

    fun markDoseTaken(logId: Long, medicineId: Long) {
        viewModelScope.launch {
            repository.markDoseTaken(logId, medicineId)
            refreshStreak(medicineId)
        }
    }

    fun refreshStreak(medicineId: Long) {
        viewModelScope.launch {
            val streak = repository.getStreakForMedicine(medicineId)
            _streaks.value = _streaks.value + (medicineId to streak)
        }
    }
}
