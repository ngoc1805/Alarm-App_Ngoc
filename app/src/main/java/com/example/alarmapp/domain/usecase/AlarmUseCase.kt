package com.example.alarmapp.domain.usecase

import com.example.alarmapp.domain.model.Alarm
import com.example.alarmapp.domain.repository.AlarmRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AlarmUseCase @Inject constructor(
    private val repository: AlarmRepository
) {
    fun getAlarms(): Flow<List<Alarm>> = repository.getAlarms()
    suspend fun getAlarmById(id: Int): Alarm? =
        repository.getAlarmById(id)
    suspend fun insertAlarm(alarm: Alarm): Long =
        repository.insertAlarm(alarm)
    suspend fun updateAlarm(alarm: Alarm) =
        repository.updateAlarm(alarm)
    suspend fun deleteAlarm(alarm: Alarm) =
        repository.deleteAlarm(alarm)
    suspend fun updateAlarmEnabled(id: Int, isEnabled: Boolean) =
        repository.updateAlarmEnabled(id, isEnabled)
}