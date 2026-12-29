package com.mhwillard.justatimerandroid.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mhwillard.justatimerandroid.model.TimerState
import com.mhwillard.justatimerandroid.model.TimerStatus
import com.mhwillard.justatimerandroid.timer.CountdownTimer
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TimerViewModel(
    initialSeconds: Long = 0,
    private val countdownTimer: CountdownTimer = CountdownTimer(),
    private val onDurationChanged: (Long) -> Unit = {},
    private val onTimerFinished: () -> Unit = {},
) : ViewModel() {
    private val safeInitialSeconds = initialSeconds.coerceAtLeast(0)
    private val _configuredSeconds = MutableStateFlow(safeInitialSeconds)
    val configuredSeconds: StateFlow<Long> = _configuredSeconds.asStateFlow()
    private val _state = MutableStateFlow(TimerState.idle(safeInitialSeconds))
    val state: StateFlow<TimerState> = _state.asStateFlow()

    private var countdownJob: Job? = null

    fun setDuration(seconds: Long) {
        countdownJob?.cancel()
        countdownJob = null
        val configuredDuration = seconds.coerceAtLeast(0)
        _configuredSeconds.value = configuredDuration
        _state.value = TimerState.idle(configuredDuration)
        onDurationChanged(configuredDuration)
    }

    fun stop() {
        if (_state.value.status == TimerStatus.Idle) return

        countdownJob?.cancel()
        countdownJob = null
        _state.value = TimerState.idle(_configuredSeconds.value)
    }

    fun pause() {
        if (_state.value.status != TimerStatus.Running) return

        countdownJob?.cancel()
        countdownJob = null
        _state.value = TimerState.paused(_state.value.remainingSeconds)
    }

    fun start() {
        if (_state.value.status == TimerStatus.Running || countdownJob?.isActive == true) return

        val secondsToRun = if (_state.value.status == TimerStatus.Paused) {
            _state.value.remainingSeconds
        } else {
            _configuredSeconds.value
        }

        countdownJob = viewModelScope.launch {
            countdownTimer.countdown(secondsToRun).collect { nextState ->
                if (nextState.status == TimerStatus.Finished) {
                    _state.value = TimerState.idle(_configuredSeconds.value)
                    onTimerFinished()
                } else {
                    _state.value = nextState
                }
            }
        }
    }
}
