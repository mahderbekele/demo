package com.myhaki.myhaki.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myhaki.myhaki.model.RegisterLawyerRequest
import com.myhaki.myhaki.model.RegisterLawyerResponse
import com.myhaki.myhaki.repository.LawyerRepository
import kotlinx.coroutines.launch

class SignUpViewModel : ViewModel() {
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var signUpSuccess = mutableStateOf<RegisterLawyerResponse?>(null)

    private val repo = LawyerRepository()

    fun registerLawyer(request: RegisterLawyerRequest) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            signUpSuccess.value = null

            val result = repo.registerLawyer(request)

            if (result.isSuccess) {
                val response = result.getOrNull() as RegisterLawyerResponse
                signUpSuccess.value = response
            } else {
                val exception = result.exceptionOrNull()
                errorMessage.value = parseErrorMessage(exception?.message)
            }

            isLoading.value = false
        }
    }

    private fun parseErrorMessage(errorMessage: String?): String {
        return when {
            errorMessage.isNullOrEmpty() -> "Registration failed. Please try again."
            errorMessage.contains("practice_number") -> "Invalid practice number"
            errorMessage.contains("email") -> "Email already in use or invalid."
            errorMessage.contains("<!DOCTYPE html>") -> "Something went wrong, try again later."
            else -> "$errorMessage"
        }
    }
}