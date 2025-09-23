package com.myhaki.myhaki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.myhaki.myhaki.screens.AppNavigation
import com.myhaki.myhaki.ui.theme.MyHakiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyHakiTheme {
                AppNavigation()
            }
        }
    }
}