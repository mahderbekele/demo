package com.myhaki.myhaki.viewmodel



import androidx.compose.runtime.staticCompositionLocalOf

val LocalDetaineeViewModel = staticCompositionLocalOf<DetaineeViewModel> {
    error("No DetaineeViewModel provided!")
}

