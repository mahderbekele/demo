package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myhaki.myhaki.R
import com.myhaki.myhaki.model.VerifyOtpRequest
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel

@Composable
fun VerifyOtpScreen(
    viewModel: ForgotPasswordViewModel,
    onVerifyOtp: (String) -> Unit
) {
    var pinDigits by remember { mutableStateOf(List(4) { "" }) }
    val isLoading by viewModel.isLoading
    val error by viewModel.errorMessage

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_envelope),
                contentDescription = "Envelope",
                modifier = Modifier.size(200.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text("Verify your account", style = MaterialTheme.typography.headlineMedium, fontSize = 24.sp)
            Spacer(Modifier.height(4.dp))
            Text("Please enter the 4 digit code sent to your email.", style = MaterialTheme.typography.bodyMedium, fontSize = 16.sp)
            Spacer(Modifier.height(32.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                pinDigits.forEachIndexed { idx, digit ->
                    OutlinedTextField(
                        value = digit,
                        onValueChange = { value ->
                            if (value.length <= 1 && value.all { it.isDigit() }) {
                                pinDigits = pinDigits.toMutableList().apply { set(idx, value) }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier.width(56.dp)
                    )
                }
            }
            if (error != null) {
                Spacer(Modifier.height(14.dp))
                Text(error!!, color = MaterialTheme.colorScheme.error)
            }
            Spacer(Modifier.height(80.dp))
            Button(
                onClick = { onVerifyOtp(pinDigits.joinToString("")) },
                enabled = !isLoading,
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .align(Alignment.CenterHorizontally)
                    .clip(RoundedCornerShape(24.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
            ) {
                if (isLoading) CircularProgressIndicator(Modifier.size(18.dp), color = MaterialTheme.colorScheme.onPrimary)
                else Text("Verify", color = Color.White)
            }
        }
        FooterImage(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .offset(y = 24.dp)
        )       }
}

@Preview(showBackground = true)
@Composable
fun PreviewVerifyOtpScreen() {
    VerifyOtpScreen(
        viewModel = object : ForgotPasswordViewModel() {},
        onVerifyOtp = {}

    )
}