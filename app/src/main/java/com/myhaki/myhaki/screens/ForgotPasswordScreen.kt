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
import androidx.compose.ui.unit.sp
import com.myhaki.myhaki.R
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel

@Composable
fun ForgotPasswordScreen(
    viewModel: ForgotPasswordViewModel,
    onSendOtp: (String) -> Unit
) {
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
            Spacer(Modifier.height(40.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_lock_question),
                contentDescription = "Lock Question",
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(16.dp))
            Text("Trouble logging in?", style = MaterialTheme.typography.headlineMedium, fontSize = 24.sp)
            Spacer(Modifier.height(8.dp))
            Text("Enter your email to", style = MaterialTheme.typography.bodyMedium, fontSize = 16.sp)
            Text("receive a verification code.", style = MaterialTheme.typography.bodyMedium, fontSize = 16.sp)

            Spacer(Modifier.height(20.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (error != null) {
                Text(error!!, color = MaterialTheme.colorScheme.error)
                Spacer(Modifier.height(8.dp))
            }
            Spacer(Modifier.height(48.dp))
            Button(
                onClick = { onSendOtp(email) },
                enabled = !isLoading,
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .align(Alignment.CenterHorizontally),
                colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
            ) {
                if (isLoading) CircularProgressIndicator(Modifier.size(18.dp), color = MaterialTheme.colorScheme.onPrimary)
                else Text("Send OTP", color = Color.White)
            }
        }
        FooterImage(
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
        viewModel = object : ForgotPasswordViewModel() {},
        onSendOtp = {}

    )
}