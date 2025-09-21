package com.myhaki.myhaki.repository

import com.myhaki.myhaki.api.ApiClient
import com.myhaki.myhaki.api.ApiInterface
import com.myhaki.myhaki.model.ForgotPasswordRequest
import com.myhaki.myhaki.model.VerifyOtpRequest
import com.myhaki.myhaki.model.ResetPasswordRequest
import com.myhaki.myhaki.model.ApiDetailResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class ForgotPasswordRepository {
    private val apiInterface = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun sendOtp(email: String): Result<String> {
        return try {
            val response: Response<ApiDetailResponse> = withContext(Dispatchers.IO) {
                apiInterface.forgotPassword(ForgotPasswordRequest(email))
            }
            if (response.isSuccessful) {
                val detail = response.body()?.detail
                if (detail != null) Result.success(detail)
                else Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Send OTP failed: ${errorBody ?: "HTTP ${response.code()}"}"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network or parsing error: ${e.message}"))
        }
    }

    suspend fun verifyOtp(email: String, otp: String): Result<String> {
        return try {
            val response: Response<ApiDetailResponse> = withContext(Dispatchers.IO) {
                apiInterface.verifyCode(VerifyOtpRequest(email, otp))
            }
            if (response.isSuccessful) {
                val detail = response.body()?.detail
                if (detail != null) Result.success(detail)
                else Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Verify OTP failed: ${errorBody ?: "HTTP ${response.code()}"}"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network or parsing error: ${e.message}"))
        }
    }

    suspend fun resetPassword(email: String, password: String, confirmPassword: String): Result<String> {
        return try {
            val response: Response<ApiDetailResponse> = withContext(Dispatchers.IO) {
                apiInterface.resetPassword(ResetPasswordRequest(email, password, confirmPassword))
            }
            if (response.isSuccessful) {
                val detail = response.body()?.detail
                if (detail != null) Result.success(detail)
                else Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string()
                Result.failure(Exception("Reset password failed: ${errorBody ?: "HTTP ${response.code()}"}"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network or parsing error: ${e.message}"))
        }
    }
}