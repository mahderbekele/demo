package com.myhaki.myhaki.repository

import com.myhaki.myhaki.api.ApiClient
import com.myhaki.myhaki.api.ApiInterface
import com.myhaki.myhaki.model.LoginRequest
import com.myhaki.myhaki.model.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class AuthRepository {
    private val apiInterface = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun login(request: LoginRequest): Result<LoginResponse> {
        return try {
            val response: Response<LoginResponse> = withContext(Dispatchers.IO) {
                apiInterface.login(request)
            }

            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string()
                val friendlyError = parseLoginError(errorBody)
                Result.failure(Exception(friendlyError))

            }
        } catch (e: Exception) {
            Result.failure(Exception("Network or parsing error: ${e.message}"))
        }
    }
    fun parseLoginError(errorBody: String?): String {
        return if (errorBody?.contains("Invalid credentials") == true) {
            "Please input the right credentials."
        } else {
            "Login failed. Please try again."
        }
    }
}

