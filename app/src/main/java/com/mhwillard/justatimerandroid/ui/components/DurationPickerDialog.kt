package com.mhwillard.justatimerandroid.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

private const val MAX_DURATION_COMPONENT = 99

@Composable
fun DurationPickerDialog(
    initialSeconds: Long,
    onDurationSelected: (Long) -> Unit,
) {
    val initial = initialSeconds.toDurationComponents()
    var hours by remember { mutableIntStateOf(initial.hours) }
    var minutes by remember { mutableIntStateOf(initial.minutes) }
    var seconds by remember { mutableIntStateOf(initial.seconds) }

    Dialog(
        onDismissRequest = {
            onDurationSelected(hours * 3_600L + minutes * 60L + seconds)
        },
    ) {
        Card(modifier = Modifier.testTag("duration_picker_dialog")) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = "Set timer duration",
                    style = MaterialTheme.typography.titleLarge,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NumberWheel("Hours", initial.hours) { hours = it }
                    NumberWheel("Minutes", initial.minutes) { minutes = it }
                    NumberWheel("Seconds", initial.seconds) { seconds = it }
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun NumberWheel(
    label: String,
    initialValue: Int,
    onValueChange: (Int) -> Unit,
) {
    val pagerState = rememberPagerState(initialPage = initialValue) {
        MAX_DURATION_COMPONENT + 1
    }

    LaunchedEffect(pagerState.currentPage) {
        onValueChange(pagerState.currentPage)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
        )
        VerticalPager(
            state = pagerState,
            modifier = Modifier
                .width(72.dp)
                .height(144.dp)
                .semantics { contentDescription = "$label selector" },
            contentPadding = PaddingValues(vertical = 48.dp),
            pageSize = PageSize.Fixed(48.dp),
        ) { value ->
            Text(
                text = value.toString().padStart(2, '0'),
                modifier = Modifier.alpha(
                    if (value == pagerState.currentPage) 1f else 0.4f,
                ),
                fontSize = 28.sp,
                fontWeight = if (value == pagerState.currentPage) {
                    FontWeight.SemiBold
                } else {
                    FontWeight.Normal
                },
            )
        }
    }
}

private data class DurationComponents(
    val hours: Int,
    val minutes: Int,
    val seconds: Int,
)

private fun Long.toDurationComponents(): DurationComponents {
    val safeSeconds = coerceAtLeast(0)
    return DurationComponents(
        hours = (safeSeconds / 3_600).toInt().coerceAtMost(MAX_DURATION_COMPONENT),
        minutes = ((safeSeconds % 3_600) / 60).toInt(),
        seconds = (safeSeconds % 60).toInt(),
    )
}
