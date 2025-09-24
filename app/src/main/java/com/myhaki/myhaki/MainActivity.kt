package com.myhaki.myhaki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.myhaki.myhaki.api.RetrofitClient
import com.myhaki.myhaki.auth.TokenManager
import com.myhaki.myhaki.repository.DetaineeRegistrationApp
import com.myhaki.myhaki.screens.AppNavigation
import com.myhaki.myhaki.ui.theme.MyHakiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        RetrofitClient.initialize(applicationContext)
        TokenManager.getInstance(applicationContext).authToken = "7b4b2cb877e5bbe2ad4dbe3b65cb5ae6bbc56788"
        enableEdgeToEdge()
        setContent {
            MyHakiTheme {
                AppNavigation()
//                DetaineeRegistrationApp()
            }
        }
    }
}