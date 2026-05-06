package com.example.alarmapp.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.alarmapp.service.AlarmService

class AlarmReceiver : BroadcastReceiver() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra("ALARM_TITLE")
        Log.d("AlarmReceiver", "title = $title")
        val serviceIntent = Intent(context, AlarmService::class.java).apply {
            putExtra("ALARM_ID", intent.getIntExtra("ALARM_ID", -1))
            putExtra("ALARM_TITLE", intent.getStringExtra("ALARM_TITLE"))
            putExtra("ALARM_DESCRIPTION", intent.getStringExtra("ALARM_DESCRIPTION"))
        }
        context.startForegroundService(serviceIntent)
    }
}