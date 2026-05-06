package com.example.alarmapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.alarmapp.data.local.dao.AlarmDao
import com.example.alarmapp.data.local.entity.AlarmEntity

@Database(
    entities = [AlarmEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AlarmDatabase: RoomDatabase() {
    abstract fun alarmDao(): AlarmDao

    companion object {
        const val DATABASE_NAME = "alarm_db"
    }

}