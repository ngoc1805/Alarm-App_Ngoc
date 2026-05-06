package com.example.alarmapp.presentation.component

import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.abs

private val ITEM_HEIGHT = 48.dp
private val VISIBLE_ITEMS = 5
private val CENTER_INDEX = VISIBLE_ITEMS / 2

@Composable
fun WheelColumn(
    count: Int,
    initialIndex: Int,
    label: (Int) -> String,
    onSelected: (Int) -> Unit
) {
    val virtualCount = count * 1_000
    val startIndex = virtualCount / 2 - (virtualCount / 2 % count) + initialIndex

    val listState = rememberLazyListState(initialFirstVisibleItemIndex = startIndex - CENTER_INDEX)
    val snapBehavior = rememberSnapFlingBehavior(lazyListState = listState)

    val centerIndex by remember {
        derivedStateOf { listState.firstVisibleItemIndex + CENTER_INDEX }
    }

    LaunchedEffect(centerIndex) {
        onSelected(centerIndex % count)
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(64.dp)
            .height(ITEM_HEIGHT * VISIBLE_ITEMS)
    ) {
        HorizontalDivider(
            modifier = Modifier.align(Alignment.Center).offset(y = -ITEM_HEIGHT / 2),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.primary
        )
        HorizontalDivider(
            modifier = Modifier.align(Alignment.Center).offset(y = ITEM_HEIGHT / 2),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.primary
        )

        LazyColumn(
            state = listState,
            flingBehavior = snapBehavior,
            modifier = Modifier.fillMaxSize()
        ) {
            items(virtualCount) { idx ->
                val distance = abs(idx - centerIndex)
                val alpha = when (distance) {
                    0 -> 1f
                    1 -> 0.6f
                    2 -> 0.3f
                    else -> 0.1f
                }
                val style = if (distance == 0)
                    MaterialTheme.typography.headlineMedium
                else
                    MaterialTheme.typography.titleMedium

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(ITEM_HEIGHT)
                        .alpha(alpha)
                ) {
                    Text(text = label(idx % count), style = style)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WheelColumnPreview() {
    WheelColumn(
        count = 60,
        initialIndex = 30,
        label = { "%02d".format(it) },
        onSelected = {}
    )
}