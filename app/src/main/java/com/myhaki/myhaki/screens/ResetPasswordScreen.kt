package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.R
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography
import com.myhaki.myhaki.viewmodel.ForgotPasswordViewModel

@Composable
fun ResetPasswordScreen(
    onChangePassword: (String, String) -> Unit,
    email: String?

) {
    val viewModel: ForgotPasswordViewModel = viewModel(LocalViewModelStoreOwner.current!!)
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    val isLoading = viewModel.isLoading.value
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
                painter = painterResource(id = R.drawable.ic_open_lock),
                contentDescription = "Lock",
                modifier = Modifier.size(200.dp)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Reset Password",
                style = MyHakiTypography.titleLarge
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "Please enter your new password.",
                style = MyHakiTypography.bodyLarge
            )

            Spacer(Modifier.height(32.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = {
                    Text(
                        "New Password",
                        style = MyHakiTypography.labelMedium
                    )
                },
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = if (passwordVisible) "Hide password" else "Show password"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = {
                    Text(
                        "Confirm Password",
                        style = MyHakiTypography.labelMedium
                    )
                },
                singleLine = true,
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            if (confirmPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
            if (error != null) {
                Spacer(Modifier.height(14.dp))
                Text(
                    error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MyHakiTypography.bodySmall
                )
            }
            Spacer(Modifier.height(32.dp))
            Button(
                onClick = {
                    viewModel.resetPassword(email ?: "", password, confirmPassword) {
                        onChangePassword(password, confirmPassword)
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
                if (isLoading) {
                    CircularProgressIndicator(Modifier.size(18.dp), color = MyHakiCream)
                } else {
                    Text(
                        "Change Password",
                        color = Color.White,
                        style = MyHakiTypography.bodyLarge
                    )
                }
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
fun PreviewResetPasswordScreen() {
    ResetPasswordScreen(
        onChangePassword = { pw, cpw -> println("pw: $pw, cpw: $cpw") },
        email = ""
    )
}