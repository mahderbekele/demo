package com.myhaki.myhaki.model

data class RegisterLawyerResponse(
    val message: String
)
data class LoginResponse(
    val token: String,
    val email: String,
    val first_name: String,
    val last_name: String,
    val role: String
)

data class ApiDetailResponse(
    val detail: String
)