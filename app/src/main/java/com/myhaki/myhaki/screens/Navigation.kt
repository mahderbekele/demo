package com.myhaki.myhaki.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "signup"
    ) {
        composable("signup") {
            SignUpScreen(
                onSignUpSuccess = { navController.navigate("signIn") },
                onSignInClick = { navController.navigate("signIn") }
            )
        }
        composable("signIn") {
            SignInScreen(
                onSignInSuccess = { navController.navigate("home") },
                onSignUpClick = { navController.navigate("signup") },
                onForgotPassword = { navController.navigate("forgotPassword") }
            )
        }
        composable("home") {
            HomeScreen()
        }

        composable(
            route = "forgotPassword"
        ) {
            ForgotPasswordScreen(
                onSendOtp = { email ->
                    navController.navigate("verifyOtp?email=${email}")
                }
            )
        }
        composable(
            route = "verifyOtp?email={email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType; nullable = true })
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email")
            VerifyOtpScreen(
                onVerifyOtp = { navController.navigate("resetPassword?email=${email}") },
                email = email
            )
        }

        composable(
            route = "resetPassword?email={email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType; nullable = true })
        ) { backStackEntry ->
            val email= backStackEntry.arguments?.getString("email")
            ResetPasswordScreen(
                onChangePassword = { newPassword, confirmPassword ->
                    navController.navigate("congratulations")
                },
                email = email
            )
        }


        composable("congratulations") {
            AccountRecoveredScreen(
                onSignIn = { navController.navigate("signIn") }
            )
        }
    }
}

@Composable
fun HomeScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Welcome to MyHaki!", style = MaterialTheme.typography.headlineMedium)
        }
    }
}