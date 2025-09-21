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
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel
import com.myhaki.myhaki.viewmodel.SignInViewModel
import com.myhaki.myhaki.viewmodel.SignUpViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val signUpViewModel: SignUpViewModel = viewModel()
    val signInViewModel: SignInViewModel = viewModel()
    val forgotPwViewModel: ForgotPasswordViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = "signup"
    ) {
        composable("signup") {
            SignUpScreen(
                viewModel = signUpViewModel,
                onSignUpSuccess = { navController.navigate("signIn") },
                onSignInClick = { navController.navigate("signIn") }
            )
        }
        composable("signIn") {
            SignInScreen(
                viewModel = signInViewModel,
                onSignInSuccess = { navController.navigate("home") },
                onSignUpClick = { navController.navigate("signup") },
                onForgotPassword = { navController.navigate("forgotPassword") }
            )
        }
        composable("home") {
            HomeScreen()
        }
        // Forgot Password flow
        composable("forgotPassword") {
            ForgotPasswordScreen(
                viewModel = forgotPwViewModel,
                onSendOtp = { email ->
                    forgotPwViewModel.sendOtp(email) {
                        navController.navigate("verifyOtp")
                    }
                }
            )
        }
        composable("verifyOtp") {
            VerifyOtpScreen(
                viewModel = forgotPwViewModel,
                onVerifyOtp = { otp ->
                    forgotPwViewModel.verifyOtp(otp) {
                        navController.navigate("resetPassword")
                    }
                }
            )
        }
        composable("resetPassword") {
            ResetPasswordScreen(
                viewModel = forgotPwViewModel,
                onChangePassword = { newPw, confirmPw ->
                    forgotPwViewModel.resetPassword(newPw, confirmPw) {
                        navController.navigate("congratulations")
                    }
                }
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