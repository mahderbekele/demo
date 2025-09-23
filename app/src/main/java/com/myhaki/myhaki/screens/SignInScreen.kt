package com.myhaki.myhaki.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.ui.theme.MyHakiRed
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography
import com.myhaki.myhaki.viewmodel.SignInViewModel

@Composable
fun SignInScreen(
    onSignInSuccess: () -> Unit,
    onSignUpClick: () -> Unit,
    onForgotPassword: () -> Unit
) {
    val viewModel: SignInViewModel = viewModel()
    val context = LocalContext.current
    var practiceNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var practiceNumberError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    val isLoading = viewModel.isLoading
    val errorMessage by viewModel.errorMessage
    val signInSuccess by viewModel.signInSuccess

    LaunchedEffect(signInSuccess) {
        if (signInSuccess != null) {
            onSignInSuccess()
        }
    }

    fun validateForm(): Boolean {
        var valid = true
        practiceNumberError = null
        passwordError = null

        if (practiceNumber.isBlank()) {
            practiceNumberError = "Practice Number is required."
            valid = false
        } else if (!practiceNumber.startsWith("LSK/")) {
            practiceNumberError = "Practice Number should start with 'LSK/'."
            valid = false
        }
        if (password.isBlank()) {
            passwordError = "Password is required."
            valid = false
        }
        return valid
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyHakiRed)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(MyHakiRed),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.height(24.dp))
            Surface(
                modifier = Modifier.size(104.dp),
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 4.dp
            ) {
                Image(
                    painter = painterResource(id = com.myhaki.myhaki.R.drawable.ic_logo),
                    contentDescription = "Logo",
                    modifier = Modifier.padding(18.dp)
                )
            }
            Spacer(Modifier.height(18.dp))
            Text(
                "Sign In",
                style = MyHakiTypography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
        }

        Box(
            Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .align(Alignment.CenterHorizontally)
        ) {
            Column(
                Modifier
                    .padding(top = 40.dp)
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .shadow(8.dp, RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .background(Color(0xFFFCF7F6))
                    .padding(horizontal = 32.dp, vertical = 50.dp)
            ) {
                OutlinedTextField(
                    value = practiceNumber,
                    onValueChange = {
                        practiceNumber = it
                        practiceNumberError = null
                    },
                    label = {
                        Text(
                            "Practice Number",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    placeholder = {
                        Text(
                            "LSK/2025/008989",
                            style = MyHakiTypography.bodyLarge
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    modifier = Modifier.fillMaxWidth(),
                    isError = practiceNumberError != null
                )
                if (practiceNumberError != null) {
                    Text(
                        text = practiceNumberError!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MyHakiTypography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                    )
                }
                Spacer(Modifier.height(50.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError = null
                    },
                    label = {
                        Text(
                            "Password",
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
                    modifier = Modifier.fillMaxWidth(),
                    isError = passwordError != null
                )
                if (passwordError != null) {
                    Text(
                        text = passwordError!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MyHakiTypography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                    )
                }
                Spacer(Modifier.height(20.dp))

                Text(
                    "Forgot Password?",
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable { onForgotPassword() },
                    color = MyHakiRed,
                    style = MyHakiTypography.labelMedium,
                )

                Spacer(Modifier.height(70.dp))

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .align(Alignment.CenterHorizontally),
                        style = MyHakiTypography.bodyMedium
                    )
                }
                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (validateForm()) {
                            viewModel.signIn(context, practiceNumber, password)
                        }
                    },
                    enabled = !isLoading.value,
                    modifier = Modifier
                        .width(250.dp)
                        .height(50.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(4.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
                ) {
                    if (isLoading.value) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(18.dp))
                    } else {
                        Text(
                            "Log In",
                            color = Color.White,
                            style = MyHakiTypography.bodyLarge
                        )
                    }
                }

                Spacer(Modifier.height(15.dp))

                Row(
                    Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        "Do not have an account? ",
                        style = MyHakiTypography.bodyLarge
                    )
                    Text(
                        "Sign Up",
                        color = MyHakiRed,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onSignUpClick() },
                        style = MyHakiTypography.bodyLarge
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewSignInScreen() {
    SignInScreen(
        onSignInSuccess = {},
        onSignUpClick = {},
        onForgotPassword = {}
    )
}