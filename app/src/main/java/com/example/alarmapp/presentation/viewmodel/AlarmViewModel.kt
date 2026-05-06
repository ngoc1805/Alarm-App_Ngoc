package com.example.alarmapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alarmapp.domain.model.Alarm
import com.example.alarmapp.domain.usecase.AlarmUseCase
import com.example.alarmapp.utils.AlarmScheduler
import com.example.alarmapp.utils.VibrationPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlarmViewModel @Inject constructor(
    private val useCase: AlarmUseCase,
    private val scheduler: AlarmScheduler,
    private val vibrationPreferences: VibrationPreferences  // thêm
): ViewModel() {
    private val _alarms = MutableStateFlow<List<Alarm>>(emptyList())
    val alarms: StateFlow<List<Alarm>> = _alarms.asStateFlow()

    private val _selectedAlarm = MutableStateFlow<Alarm?>(null)
    val selectedAlarm: StateFlow<Alarm?> = _selectedAlarm.asStateFlow()

    // thêm
    val isVibrate = vibrationPreferences.isVibrate

    init {
        getAlarms()
    }

    private fun getAlarms() {
        viewModelScope.launch {
            useCase.getAlarms().collect { list ->
                _alarms.value = list
            }
        }
    }

    fun getAlarmById(id: Int) {
        viewModelScope.launch {
            _selectedAlarm.value = useCase.getAlarmById(id)
        }
    }

    fun addAlarm(alarm: Alarm) {
        viewModelScope.launch {
            val id = useCase.insertAlarm(alarm).toInt()
            scheduler.schedule(alarm.copy(id = id))
        }
    }

    fun updateAlarm(alarm: Alarm) {
        viewModelScope.launch {
            useCase.updateAlarm(alarm)
            scheduler.cancel(alarm)
            scheduler.schedule(alarm)
        }
    }

    fun deleteAlarm(alarm: Alarm) {
        viewModelScope.launch {
            scheduler.cancel(alarm)
            useCase.deleteAlarm(alarm)
        }
    }

    fun updateAlarmEnabled(id: Int, isEnabled: Boolean) {
        viewModelScope.launch {
            useCase.updateAlarmEnabled(id, isEnabled)
            val alarm = useCase.getAlarmById(id)
            alarm?.let {
                if (isEnabled) scheduler.schedule(it)
                else scheduler.cancel(it)
            }
        }
    }

    // thêm
    fun setVibrate(enabled: Boolean) {
        viewModelScope.launch {
            vibrationPreferences.setVibrate(enabled)
        }
    }
}