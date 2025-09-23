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
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.R
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel

@Composable
fun VerifyOtpScreen(
    onVerifyOtp: () -> Unit,
    email: String?

) {
    val viewModel: ForgotPasswordViewModel = viewModel(LocalViewModelStoreOwner.current!!)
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

            Text("Verify your account",
                style = MyHakiTypography.titleLarge)

            Spacer(Modifier.height(4.dp))

            Text("Please enter the 4 digit code sent to your email.",
                style = MyHakiTypography.bodyLarge)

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
                Text(error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MyHakiTypography.labelMedium)
            }
            Spacer(Modifier.height(70.dp))
            Button(
                onClick = {
                    val otp = pinDigits.joinToString("")
                    viewModel.verifyOtp(email ?: "", otp) {
                        onVerifyOtp()
                    }
                          },
                enabled = !isLoading,
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .align(Alignment.CenterHorizontally)
                    .clip(RoundedCornerShape(24.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
            ) {
                if (isLoading) CircularProgressIndicator(Modifier
                    .size(18.dp),
                    color = MyHakiCream)
                else Text("Verify",
                    color = Color.White,
                    style = MyHakiTypography.bodyLarge)
            }
        }
        FooterOnboardingImage(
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
        onVerifyOtp = {},
        email = ""

    )
}