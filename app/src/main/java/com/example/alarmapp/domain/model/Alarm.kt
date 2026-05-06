package com.example.alarmapp.domain.model

data class Alarm (
    val id: Int = 0,
    val hour: Int,
    val minute: Int,
    val title: String,
    val description: String,
    val isEnabled: Boolean
)