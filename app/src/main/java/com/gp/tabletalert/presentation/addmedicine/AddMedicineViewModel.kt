package com.gp.tabletalert.presentation.addmedicine

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gp.tabletalert.data.local.entity.MedicineType
import com.gp.tabletalert.domain.model.Medicine
import com.gp.tabletalert.domain.repository.MedicineRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddMedicineState(
    val name: String = "",
    val dosage: String = "",
    val type: MedicineType = MedicineType.TABLET,
    val stockCount: String = "",
    val reminderTimes: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val nameError: String? = null,
    val dosageError: String? = null,
    val stockError: String? = null,
    val timesError: String? = null
)

@HiltViewModel
class AddMedicineViewModel @Inject constructor(
    private val repository: MedicineRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddMedicineState())
    val state: StateFlow<AddMedicineState> = _state

    fun onNameChange(value: String) = _state.update { it.copy(name = value, nameError = null) }
    fun onDosageChange(value: String) = _state.update { it.copy(dosage = value, dosageError = null) }
    fun onTypeChange(value: MedicineType) = _state.update { it.copy(type = value) }
    fun onStockCountChange(value: String) = _state.update { it.copy(stockCount = value, stockError = null) }

    fun addReminderTime(time: String) = _state.update {
        it.copy(reminderTimes = (it.reminderTimes + time).sorted(), timesError = null)
    }

    fun removeReminderTime(time: String) = _state.update {
        it.copy(reminderTimes = it.reminderTimes - time)
    }

    fun save() {
        if (!validate()) return
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            val s = _state.value
            repository.addMedicine(
                Medicine(
                    name = s.name.trim(),
                    dosage = s.dosage.trim(),
                    type = s.type,
                    stockCount = s.stockCount.toInt(),
                    reminderTimes = s.reminderTimes
                )
            )
            _state.update { it.copy(isLoading = false, isSaved = true) }
        }
    }

    private fun validate(): Boolean {
        val s = _state.value
        var valid = true
        if (s.name.isBlank()) {
            _state.update { it.copy(nameError = "Name is required") }
            valid = false
        }
        if (s.dosage.isBlank()) {
            _state.update { it.copy(dosageError = "Dosage is required") }
            valid = false
        }
        if (s.stockCount.toIntOrNull() == null || s.stockCount.toInt() < 0) {
            _state.update { it.copy(stockError = "Enter a valid stock count") }
            valid = false
        }
        if (s.reminderTimes.isEmpty()) {
            _state.update { it.copy(timesError = "Add at least one reminder time") }
            valid = false
        }
        return valid
    }
}
