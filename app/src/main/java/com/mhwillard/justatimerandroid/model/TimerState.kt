package com.mhwillard.justatimerandroid.model

enum class TimerStatus {
    Idle,
    Running,
    Paused,
    Finished,
}

data class TimerState(
    val remainingSeconds: Long,
    val status: TimerStatus,
) {
    init {
        require(remainingSeconds >= 0) { "Remaining seconds cannot be negative." }
    }

    companion object {
        fun idle(seconds: Long): TimerState = TimerState(seconds, TimerStatus.Idle)
        fun running(seconds: Long): TimerState = TimerState(seconds, TimerStatus.Running)
        fun paused(seconds: Long): TimerState = TimerState(seconds, TimerStatus.Paused)
        fun finished(): TimerState = TimerState(0, TimerStatus.Finished)
    }
}
