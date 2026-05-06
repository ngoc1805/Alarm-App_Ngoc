package com.example.alarmapp.presentation

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.alarmapp.presentation.screen.AlarmRingScreen
import com.example.alarmapp.presentation.theme.AlarmAppTheme
import com.example.alarmapp.service.AlarmService

class AlarmRingActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED
        )

        val title = intent.getStringExtra("ALARM_TITLE") ?: "Alarm"
        val description = intent.getStringExtra("ALARM_DESCRIPTION") ?: "description"
        Log.d("AlarmRingActivity", "title = $title")

        setContent {
            AlarmAppTheme {
                AlarmRingScreen(
                    title = title,
                    description = description,
                    onDismiss = {
                        stopService(Intent(this, AlarmService::class.java))
                        finishAndRemoveTask()
                    }
                )
            }
        }
    }
}