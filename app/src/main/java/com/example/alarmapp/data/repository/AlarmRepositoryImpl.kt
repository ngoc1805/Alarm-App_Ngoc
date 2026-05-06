package com.example.alarmapp.data.repository

import com.example.alarmapp.data.local.dao.AlarmDao
import com.example.alarmapp.data.mapper.toDomain
import com.example.alarmapp.data.mapper.toEntity
import com.example.alarmapp.domain.model.Alarm
import com.example.alarmapp.domain.repository.AlarmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AlarmRepositoryImpl @Inject constructor(
    private val alarmDao: AlarmDao
): AlarmRepository {
    override fun getAlarms(): Flow<List<Alarm>> =
        alarmDao.getAlarms().map {
            it.map { entity ->
                entity.toDomain()
            }
        }

    override suspend fun getAlarmById(id: Int): Alarm? =
        alarmDao.getAlarmById(id)?.toDomain()

    override suspend fun insertAlarm(alarm: Alarm): Long =
        alarmDao.insertAlarm(alarm.toEntity())

    override suspend fun updateAlarm(alarm: Alarm) =
        alarmDao.updateAlarm(alarm.toEntity())

    override suspend fun deleteAlarm(alarm: Alarm) =
        alarmDao.deleteAlarm(alarm.toEntity())

    override suspend fun updateAlarmEnabled(id: Int, isEnabled: Boolean) =
        alarmDao.updateAlarmEnabled(id, isEnabled)

}