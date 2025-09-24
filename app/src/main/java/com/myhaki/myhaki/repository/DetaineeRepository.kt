package com.myhaki.haki.repository

import android.util.Log
import com.myhaki.myhaki.api.DetaineeApiService
import com.myhaki.myhaki.model.DetaineeForm
import com.myhaki.myhaki.model.DetaineeResponse
import retrofit2.Response

class DetaineeRepository(private val apiService: DetaineeApiService) {

    suspend fun submitDetaineeForm(form: DetaineeForm): Result<DetaineeResponse> {
        return try {
            Log.d("DetaineeRepository", "Submitting detainee form: $form")
            val response: Response<DetaineeResponse> = apiService.submitDetaineeForm(form)
            if (response.isSuccessful && response.body() != null) {
                Log.d("DetaineeRepository", "Detainee form submission success")
                Result.success(response.body()!!)
            } else {
                Log.e("DetaineeRepository", "Detainee submission failed: ${response.code()} - ${response.message()}")
                Result.failure(Exception("Detainee submission failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Log.e("DetaineeRepository", "Exception during detainee submission", e)
            Result.failure(e)
        }
    }

    suspend fun saveDraftForm(form: DetaineeForm): Result<Unit> {
        return try {
            Log.d("DetaineeRepository", "Saving draft form: $form")
            val response = apiService.saveDraftForm(form)
            if (response.isSuccessful) {
                Log.d("DetaineeRepository", "Draft save successful")
                Result.success(Unit)
            } else {
                Log.e("DetaineeRepository", "Draft save failed: ${response.code()} - ${response.message()}")
                Result.failure(Exception("Draft save failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Log.e("DetaineeRepository", "Exception during draft save", e)
            Result.failure(e)
        }
    }
}


