package com.myhaki.myhaki.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myhaki.myhaki.model.RegisterLawyerRequest
import com.myhaki.myhaki.model.RegisterLawyerResponse
import com.myhaki.myhaki.repository.LawyerRepository
import kotlinx.coroutines.launch

open class SignUpViewModel : ViewModel() {
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var signUpSuccess = mutableStateOf<String?>(null)

    private val repo = LawyerRepository()

    fun registerLawyer(request: RegisterLawyerRequest) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            signUpSuccess.value = null

            val result = repo.registerLawyer(request)

            if (result.isSuccess) {
                val loginResponse = result.getOrNull() as RegisterLawyerResponse
                signUpSuccess.value = "Registration successful!"
            } else {
                errorMessage.value = result.exceptionOrNull()?.message ?: "Registration failed"
            }

            isLoading.value = false
        }
    }
}