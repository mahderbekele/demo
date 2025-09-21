@file:Suppress("SpellCheckingInspection")

package com.myhaki.myhaki.api

import com.myhaki.myhaki.model.ApiDetailResponse
import com.myhaki.myhaki.model.LoginRequest
import com.myhaki.myhaki.model.LoginResponse
import com.myhaki.myhaki.model.RegisterLawyerRequest
import com.myhaki.myhaki.model.RegisterLawyerResponse
import com.myhaki.myhaki.model.ForgotPasswordRequest
import com.myhaki.myhaki.model.VerifyOtpRequest
import com.myhaki.myhaki.model.ResetPasswordRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiInterface {
    @POST("register-lawyer/")
    suspend fun registerLawyer(@Body request: RegisterLawyerRequest): Response<RegisterLawyerResponse>

    @POST("login/")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("forgotpassword/")
    suspend fun forgotPassword(@Body request: ForgotPasswordRequest): Response<ApiDetailResponse>

    @POST("verifycode/")
    suspend fun verifyCode(@Body request: VerifyOtpRequest): Response<ApiDetailResponse>

    @POST("resetpassword/")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Response<ApiDetailResponse>
}