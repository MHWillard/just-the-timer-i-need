package com.mhwillard.justatimerandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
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
            val systemDarkTheme = isSystemInDarkTheme()
            var darkTheme by rememberSaveable { mutableStateOf(systemDarkTheme) }
            val view = LocalView.current

            SideEffect {
                if (!view.isInEditMode) {
                    val insetsController = WindowCompat.getInsetsController(window, view)
                    insetsController.isAppearanceLightStatusBars = !darkTheme
                    insetsController.isAppearanceLightNavigationBars = !darkTheme
                }
            }

            TimerTheme(darkTheme = darkTheme) {
                TimerScreen(
                    viewModel = timerViewModel,
                    darkTheme = darkTheme,
                    onThemeToggle = { darkTheme = !darkTheme },
                )
            }
        }
    }
}
