package com.mhwillard.justatimerandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.mhwillard.justatimerandroid.ui.TimerScreen
import com.mhwillard.justatimerandroid.ui.theme.TimerTheme
import com.mhwillard.justatimerandroid.viewmodel.TimerViewModel
import com.mhwillard.justatimerandroid.viewmodel.TimerViewModelFactory

class MainActivity : ComponentActivity() {
    private val timerViewModel: TimerViewModel by viewModels {
        TimerViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TimerTheme {
                TimerScreen(timerViewModel)
            }
        }
    }
}
