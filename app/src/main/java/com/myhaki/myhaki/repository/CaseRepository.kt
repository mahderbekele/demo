package com.myhaki.haki.repository

import android.util.Log
import com.myhaki.myhaki.api.CaseApiService
import com.myhaki.myhaki.model.CaseForm


class CaseRepository(private val apiService: CaseApiService) {

    suspend fun submitCaseForm(form: CaseForm): Result<Unit> {
        return try {
            Log.d("CaseRepository", "Submitting case form: $form")
            val response = apiService.submitCaseForm(form)
            if (response.isSuccessful) {
                Log.d("CaseRepository", "Case form submission success")
                Result.success(Unit)
            } else {
                Log.e("CaseRepository", "Case submission failed: ${response.code()} - ${response.message()}")
                Result.failure(Exception("Case submission failed: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Log.e("CaseRepository", "Exception during case submission", e)
            Result.failure(e)
        }
    }
}

