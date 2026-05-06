package com.example.alarmapp.presentation.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.alarmapp.domain.model.Alarm
import com.example.alarmapp.presentation.component.AlarmDialog
import com.example.alarmapp.presentation.component.AlarmItem
import com.example.alarmapp.presentation.viewmodel.AlarmViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmListScreen(
    viewModel: AlarmViewModel = hiltViewModel()
) {
    val alarms by viewModel.alarms.collectAsState()
    val isVibrate by viewModel.isVibrate.collectAsState(initial = true)  // thêm
    var showDialog by remember { mutableStateOf(false) }
    var selectedAlarm by remember { mutableStateOf<Alarm?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alarm") },
                actions = {
                    // thêm toggle rung
                    IconButton(onClick = { viewModel.setVibrate(!isVibrate) }) {
                        Icon(
                            imageVector = if (isVibrate) Icons.Default.Vibration
                            else Icons.Default.PhoneAndroid,
                            contentDescription = if (isVibrate) "Tắt rung" else "Bật rung"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedAlarm = null
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(alarms, key = { it.id }) { alarm ->
                AlarmItem(
                    alarm = alarm,
                    onToggle = { viewModel.updateAlarmEnabled(alarm.id, it) },
                    onDelete = { viewModel.deleteAlarm(alarm) },
                    onEdit = {
                        selectedAlarm = alarm
                        showDialog = true
                    }
                )
            }
        }
    }

    if (showDialog) {
        AlarmDialog(
            alarm = selectedAlarm,
            onDismiss = { showDialog = false },
            onConfirm = { alarm ->
                if (selectedAlarm == null) viewModel.addAlarm(alarm)
                else viewModel.updateAlarm(alarm)
                showDialog = false
            }
        )
    }
}