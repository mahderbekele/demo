package com.myhaki.myhaki.repository

import android.util.Log
import com.myhaki.myhaki.api.ApiClient
import com.myhaki.myhaki.api.ApiInterface
import com.myhaki.myhaki.model.RegisterLawyerRequest
import com.myhaki.myhaki.model.RegisterLawyerResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response

class LawyerRepository {
    private val apiInterface = ApiClient.buildApiClient(ApiInterface::class.java)

    suspend fun registerLawyer(request: RegisterLawyerRequest): Result<RegisterLawyerResponse> {
        return try {
            val response: Response<RegisterLawyerResponse> = withContext(Dispatchers.IO) {
                apiInterface.registerLawyer(request)
            }

            if (response.isSuccessful) {
                response.body()?.let {
                    Log.i("LawyerRepository", "Registration successful: $it")
                    Result.success(it)
                } ?: Result.failure(Exception("Empty response body from server"))
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e(
                    "LawyerRepository",
                    "Registration failed. HTTP ${response.code()}.\nError body:\n${errorBody ?: "No error body"}"
                )
                Result.failure(
                    Exception(
                        "Registration failed: ${parseFriendlyError(errorBody) ?: "HTTP ${response.code()}"}"
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("LawyerRepository", "Network or parsing error: ${e.message}", e)
            Result.failure(Exception("Network or parsing error: ${e.message}"))
        }
    }

    private fun parseFriendlyError(errorBody: String?): String? {
        return if (errorBody != null && errorBody.trim().startsWith("<")) {
            null
        } else {
            errorBody
        }
    }
}