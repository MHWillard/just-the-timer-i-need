package com.mhwillard.justatimerandroid.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mhwillard.justatimerandroid.model.TimerState
import com.mhwillard.justatimerandroid.model.TimerStatus
import com.mhwillard.justatimerandroid.ui.components.PlayButton
import com.mhwillard.justatimerandroid.ui.components.TimerDisplay
import com.mhwillard.justatimerandroid.viewmodel.TimerViewModel

@Composable
fun TimerScreen(
    viewModel: TimerViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsState()
    TimerScreen(
        state = state,
        onPlay = viewModel::start,
    )
}

@Composable
fun TimerScreen(
    state: TimerState,
    onPlay: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        TimerDisplay(state.remainingSeconds)
        PlayButton(
            onClick = onPlay,
            enabled = state.status != TimerStatus.Running,
            modifier = Modifier.padding(top = 24.dp),
        )
    }
}
