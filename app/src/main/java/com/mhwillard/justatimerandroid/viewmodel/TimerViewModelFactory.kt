package com.mhwillard.justatimerandroid.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mhwillard.justatimerandroid.audio.TimerFinishedPlayer

class TimerViewModelFactory(
    private val application: Application,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(TimerViewModel::class.java)) {
            "Unknown ViewModel class: ${modelClass.name}"
        }

        val preferences = application.getSharedPreferences(PREFERENCES_NAME, 0)
        val finishedPlayer = TimerFinishedPlayer(application)
        return modelClass.cast(
            TimerViewModel(
                initialSeconds = preferences.getLong(DURATION_KEY, 0),
                onDurationChanged = { seconds ->
                    preferences.edit()
                        .putLong(DURATION_KEY, seconds)
                        .apply()
                },
                onTimerFinished = finishedPlayer::play,
            ),
        )
    }

    private companion object {
        const val PREFERENCES_NAME = "timer_preferences"
        const val DURATION_KEY = "configured_duration_seconds"
    }
}
