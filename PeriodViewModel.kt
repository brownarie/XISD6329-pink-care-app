package com.example.pinkc2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pinkc2.data.PeriodRecord
import com.example.pinkc2.data.SimpleDataManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class PeriodViewModel : ViewModel() {
    val periodRecords = SimpleDataManager.userPeriodRecords

    private val _addRecordState = MutableStateFlow<AddRecordState>(AddRecordState.Idle)
    val addRecordState: StateFlow<AddRecordState> = _addRecordState.asStateFlow()

    fun addPeriodRecord(
        userId: Long,
        startDate: String,
        endDate: String,
        symptoms: String,
        mood: String,
        flowIntensity: String
    ) {
        if (startDate.isEmpty() || endDate.isEmpty()) {
            _addRecordState.value = AddRecordState.Error("Please select start and end dates")
            return
        }

        viewModelScope.launch {
            _addRecordState.value = AddRecordState.Loading
            try {
                val record = PeriodRecord(
                    userId = userId,
                    startDate = startDate,
                    endDate = endDate,
                    symptoms = symptoms,
                    mood = mood,
                    flowIntensity = flowIntensity
                )
                val success = SimpleDataManager.addPeriodRecord(record)
                if (success) {
                    _addRecordState.value = AddRecordState.Success
                } else {
                    _addRecordState.value = AddRecordState.Error("Failed to add period record")
                }
            } catch (e: Exception) {
                _addRecordState.value = AddRecordState.Error("Error: ${e.message}")
            }
        }
    }

    fun clearAddRecordState() {
        _addRecordState.value = AddRecordState.Idle
    }

    fun predictNextPeriod(user: com.example.pinkc2.data.User): String {
        val lastPeriod = periodRecords.value.firstOrNull()
        return if (lastPeriod != null && user.lastPeriodDate != null) {
            try {
                val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val lastDate = dateFormat.parse(user.lastPeriodDate)
                val calendar = Calendar.getInstance()

                if (lastDate != null) {
                    calendar.time = lastDate
                    calendar.add(Calendar.DAY_OF_YEAR, user.cycleLength)
                    dateFormat.format(calendar.time)
                } else {
                    "Not enough data"
                }
            } catch (e: Exception) {
                "Date error"
            }
        } else {
            "Not enough data"
        }
    }
}

// Add this sealed class at the bottom of the same file
sealed class AddRecordState {
    object Idle : AddRecordState()
    object Loading : AddRecordState()
    object Success : AddRecordState()
    data class Error(val message: String) : AddRecordState()
}