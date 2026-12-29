package com.mhwillard.justatimerandroid.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mhwillard.justatimerandroid.model.TimerState
import com.mhwillard.justatimerandroid.model.TimerStatus
import com.mhwillard.justatimerandroid.ui.components.DurationPickerDialog
import com.mhwillard.justatimerandroid.ui.components.PauseButton
import com.mhwillard.justatimerandroid.ui.components.PlayButton
import com.mhwillard.justatimerandroid.ui.components.StopButton
import com.mhwillard.justatimerandroid.ui.components.TimerDisplay
import com.mhwillard.justatimerandroid.ui.components.ThemeToggleButton
import com.mhwillard.justatimerandroid.viewmodel.TimerViewModel

@Composable
fun TimerScreen(
    viewModel: TimerViewModel = viewModel(),
    darkTheme: Boolean = false,
    onThemeToggle: () -> Unit = {},
) {
    val state by viewModel.state.collectAsState()
    val configuredSeconds by viewModel.configuredSeconds.collectAsState()
    TimerScreen(
        state = state,
        configuredSeconds = configuredSeconds,
        darkTheme = darkTheme,
        onThemeToggle = onThemeToggle,
        onPlay = viewModel::start,
        onPause = viewModel::pause,
        onStop = viewModel::stop,
        onDurationSelected = viewModel::setDuration,
    )
}

@Composable
fun TimerScreen(
    state: TimerState,
    configuredSeconds: Long = state.remainingSeconds,
    darkTheme: Boolean = false,
    onThemeToggle: () -> Unit = {},
    onPlay: () -> Unit,
    onPause: () -> Unit,
    onStop: () -> Unit,
    onDurationSelected: (Long) -> Unit = {},
) {
    var showDurationPicker by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box {
                TimerDisplay(
                    remainingSeconds = state.remainingSeconds,
                    modifier = Modifier.clickable { showDurationPicker = true },
                )
            }
            Row(
                modifier = Modifier.padding(top = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (state.status == TimerStatus.Running) {
                    PauseButton(onClick = onPause)
                } else {
                    PlayButton(onClick = onPlay)
                }
                StopButton(
                    onClick = onStop,
                    enabled = state.status != TimerStatus.Idle,
                )
            }
        }

        ThemeToggleButton(
            darkTheme = darkTheme,
            onClick = onThemeToggle,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .systemBarsPadding()
                .padding(16.dp),
        )
    }

    if (showDurationPicker) {
        DurationPickerDialog(
            initialSeconds = configuredSeconds,
            onDurationSelected = { seconds ->
                showDurationPicker = false
                onDurationSelected(seconds)
            },
        )
    }
}
