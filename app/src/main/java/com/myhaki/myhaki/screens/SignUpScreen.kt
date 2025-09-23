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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myhaki.myhaki.model.RegisterLawyerRequest
import com.myhaki.myhaki.ui.theme.MyHakiRed
import com.myhaki.myhaki.ui.theme.MyHakiCream
import com.myhaki.myhaki.ui.theme.MyHakiTypography
import com.myhaki.myhaki.viewmodel.SignUpViewModel




@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit = {},
    onSignInClick: () -> Unit = {}
) {
    val viewModel: SignUpViewModel = viewModel()
    var practiceNumber by remember { mutableStateOf("") }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val isLoading = viewModel.isLoading
    val errorMessage by viewModel.errorMessage
    val signUpSuccess by viewModel.signUpSuccess

    LaunchedEffect(signUpSuccess) {
        if (signUpSuccess != null) {
            onSignUpSuccess()
        }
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
            Spacer(Modifier.height(10.dp))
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
                "Sign Up",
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
                    .padding(top = 2.dp)
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .shadow(8.dp, RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .background(Color(0xFFFCF7F6))
                    .padding(horizontal = 32.dp, vertical = 20.dp)
            ) {
                OutlinedTextField(
                    value = practiceNumber,
                    onValueChange = { practiceNumber = it },
                    label = {
                        Text(
                            "Practice Number",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    placeholder = {
                        Text(
                            "LSK/2025/008989",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = {
                        Text(
                            "First Name",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = {
                        Text(
                            "Last Name",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = {
                        Text(
                            "Email Address",
                            style = MyHakiTypography.labelMedium
                        )
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = {
                        Text(
                            "Create Password",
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

                Spacer(Modifier.height(20.dp))

                if (errorMessage != null) {
                    Text(
                        text = errorMessage!!,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(horizontal = 8.dp),
                        style = MyHakiTypography.labelMedium
                    )
                    Spacer(Modifier.height(8.dp))
                }

                Button(
                    onClick = {
                        if (
                            validateForm(practiceNumber, firstName, lastName, email, password, confirmPassword)
                        ) {
                            viewModel.registerLawyer(
                                RegisterLawyerRequest(
                                    email = email,
                                    password = password,
                                    practice_number = practiceNumber,
                                    first_name = firstName,
                                    last_name = lastName
                                )
                            )
                        } else {
                            viewModel.errorMessage.value = "Please fill all fields correctly."
                        }
                    },
                    enabled = !isLoading.value,
                    modifier = Modifier
                        .width(250.dp)
                        .height(50.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(24.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = MyHakiCream)
                ) {
                    if (isLoading.value) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(18.dp))
                    } else {
                        Text(
                            "Create account",
                            color = Color.White,
                            style = MyHakiTypography.bodyLarge
                        )
                    }
                }

                Spacer(Modifier.height(20.dp))

                Row(
                    Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        "Already have an account? ",
                        style = MyHakiTypography.bodyLarge
                    )
                    Text(
                        "Sign In",
                        color = MyHakiRed,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onSignInClick() },
                        style = MyHakiTypography.bodyLarge
                    )
                }

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}


private fun validateForm(
    practiceNumber: String,
    firstName: String,
    lastName: String,
    email: String,
    password: String,
    confirmPassword: String
): Boolean {
    return practiceNumber.isNotBlank() &&
            firstName.isNotBlank() &&
            lastName.isNotBlank() &&
            email.isNotBlank() &&
            password.isNotBlank() &&
            confirmPassword.isNotBlank() &&
            password == confirmPassword &&
            email.contains("@") && email.contains(".")
}


@Preview(showBackground = true)
@Composable
fun PreviewSignUpScreen() {
    SignUpScreen(
        onSignUpSuccess = {},
        onSignInClick = {}
    )
}