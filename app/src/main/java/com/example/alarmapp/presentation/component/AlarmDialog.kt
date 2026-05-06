package com.example.alarmapp.presentation.component

import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.alarmapp.domain.model.Alarm
import kotlin.math.abs

@Composable
fun AlarmDialog(
    alarm: Alarm?,
    onDismiss: () -> Unit,
    onConfirm: (Alarm) -> Unit
) {
    var hour by remember { mutableIntStateOf(alarm?.hour ?: 7) }
    var minute by remember { mutableIntStateOf(alarm?.minute ?: 0) }
    var title by remember { mutableStateOf(alarm?.title ?: "") }
    var description by remember { mutableStateOf(alarm?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (alarm == null) "Thêm báo thức" else "Sửa báo thức")
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    WheelColumn(
                        count = 24,
                        initialIndex = hour,
                        label = { "%02d".format(it) },
                        onSelected = { hour = it }
                    )

                    Text(
                        text = ":",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    WheelColumn(
                        count = 60,
                        initialIndex = minute,
                        label = { "%02d".format(it) },
                        onSelected = { minute = it }
                    )
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (title.isNotBlank()) {
                        onConfirm(
                            Alarm(
                                id = alarm?.id ?: 0,
                                hour = hour,
                                minute = minute,
                                title = title,
                                description = description,
                                isEnabled = alarm?.isEnabled ?: true
                            )
                        )
                    }
                }
            ) { Text("Lưu") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Huỷ") }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun AlarmDialogAddPreview() {
    AlarmDialog(
        alarm = null,
        onDismiss = {},
        onConfirm = {}
    )
}

@Preview(showBackground = true)
@Composable
fun AlarmDialogEditPreview() {
    AlarmDialog(
        alarm = Alarm(
            id = 1,
            hour = 7,
            minute = 30,
            title = "Thức dậy",
            description = "Đi làm",
            isEnabled = true
        ),
        onDismiss = {},
        onConfirm = {}
    )
}