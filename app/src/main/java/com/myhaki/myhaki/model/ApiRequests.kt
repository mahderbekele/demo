package com.myhaki.myhaki.model

data class RegisterLawyerRequest(
    val email: String,
    val password: String,
    val practice_number: String,
    val first_name: String,
    val last_name: String
)

data class LoginRequest(
    val practice_number: String,
    val password: String
)

data class ForgotPasswordRequest(
    val email: String
)

data class VerifyOtpRequest(
    val email: String,
    val otp: String
)

data class ResetPasswordRequest(
    val email: String,
    val password: String,
    val confirm_password: String
)