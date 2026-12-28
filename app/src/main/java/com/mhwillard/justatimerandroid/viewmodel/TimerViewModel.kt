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
    initialSeconds: Long = 30,
    private val countdownTimer: CountdownTimer = CountdownTimer(),
) : ViewModel() {
    private val startingSeconds = initialSeconds.coerceAtLeast(0)
    private val _state = MutableStateFlow(TimerState.idle(startingSeconds))
    val state: StateFlow<TimerState> = _state.asStateFlow()

    private var countdownJob: Job? = null

    fun stop() {
        if (_state.value.status == TimerStatus.Idle) return

        countdownJob?.cancel()
        countdownJob = null
        _state.value = TimerState.idle(startingSeconds)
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
            startingSeconds
        }

        countdownJob = viewModelScope.launch {
            countdownTimer.countdown(secondsToRun).collect { nextState ->
                _state.value = nextState
            }
        }
    }
}
