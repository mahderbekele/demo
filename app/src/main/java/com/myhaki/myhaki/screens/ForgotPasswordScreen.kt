package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.R
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel

@Composable
fun ForgotPasswordScreen(
    onSendOtp: (String) -> Unit
) {
    val viewModel: ForgotPasswordViewModel = viewModel()
    var email by remember { mutableStateOf("") }
    val isLoading by viewModel.isLoading
    val error by viewModel.errorMessage

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(100.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_lock_question),
                contentDescription = "Lock Question",
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(16.dp))
            Text("Trouble logging in?",
                style = MyHakiTypography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Text("Enter your email to",
                style = MyHakiTypography.bodyLarge
            )
            Text("receive a verification code.",
                style = MyHakiTypography.bodyLarge)

            Spacer(Modifier.height(20.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address", style = MyHakiTypography.labelMedium) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                textStyle = MyHakiTypography.labelMedium
            )
            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
            }
            Spacer(Modifier.height(48.dp))
            Button(
                onClick = {
                    viewModel.sendOtp(email) {
                        onSendOtp(email)
                    }
                },
                enabled = !isLoading && email.isNotBlank(),
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .align(Alignment.CenterHorizontally),
                colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
            ) {
                if (isLoading) CircularProgressIndicator(
                    Modifier.size(18.dp),
                    color = MyHakiCream
                )
                else Text(
                    "Send OTP",
                    color = Color.White,
                    style = MyHakiTypography.bodyLarge
                )
            }
        }
        FooterOnboardingImage(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .offset(y = 24.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewForgotPasswordScreen() {
    ForgotPasswordScreen(
        onSendOtp = {}
    )
}