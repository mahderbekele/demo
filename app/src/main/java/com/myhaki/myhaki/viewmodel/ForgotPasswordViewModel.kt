package com.myhaki.myhaki.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myhaki.myhaki.repository.ForgotPasswordRepository
import kotlinx.coroutines.launch

open class ForgotPasswordViewModel : ViewModel() {
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var email: String = ""
    private val repo = ForgotPasswordRepository()

    fun sendOtp(email: String, onSuccess: () -> Unit) {
        this.email = email
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            val result = repo.sendOtp(email)
            if (result.isSuccess) {
                onSuccess()
            } else {
                errorMessage.value = result.exceptionOrNull()?.message
            }
            isLoading.value = false
        }
    }

    fun verifyOtp(otp: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            val result = repo.verifyOtp(email, otp)
            if (result.isSuccess) {
                onSuccess()
            } else {
                errorMessage.value = result.exceptionOrNull()?.message
            }
            isLoading.value = false
        }
    }

    fun resetPassword(newPassword: String, confirmPassword: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            val result = repo.resetPassword(email, newPassword, confirmPassword)
            if (result.isSuccess) {
                onSuccess()
            } else {
                errorMessage.value = result.exceptionOrNull()?.message
            }
            isLoading.value = false
        }
    }
}