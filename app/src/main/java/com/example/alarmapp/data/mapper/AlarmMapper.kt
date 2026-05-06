package com.example.alarmapp.data.mapper

import com.example.alarmapp.data.local.entity.AlarmEntity
import com.example.alarmapp.domain.model.Alarm

fun AlarmEntity.toDomain(): Alarm = Alarm(
    id = id,
    hour = hour,
    minute = minute,
    title = title,
    description = description,
    isEnabled = isEnabled
)

fun Alarm.toEntity(): AlarmEntity = AlarmEntity(
    id = id,
    hour = hour,
    minute = minute,
    title = title,
    description = description,
    isEnabled = isEnabled
)