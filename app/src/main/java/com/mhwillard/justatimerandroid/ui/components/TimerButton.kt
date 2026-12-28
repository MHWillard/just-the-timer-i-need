package com.mhwillard.justatimerandroid.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun TimerButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    ) {
        Text(label)
    }
}

@Composable
fun PlayButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    TimerButton(
        label = "Play",
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    )
}

@Composable
fun StopButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    TimerButton(
        label = "Stop",
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    )
}

@Composable
fun PauseButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    TimerButton(
        label = "Pause",
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    )
}
