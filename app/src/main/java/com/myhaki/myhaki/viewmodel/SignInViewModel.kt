package com.myhaki.myhaki.viewmodel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myhaki.myhaki.model.LoginRequest
import com.myhaki.myhaki.model.LoginResponse
import com.myhaki.myhaki.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import androidx.core.content.edit

class SignInViewModel : ViewModel() {
    var isLoading = mutableStateOf(false)
    var errorMessage = mutableStateOf<String?>(null)
    var signInSuccess = mutableStateOf<LoginResponse?>(null)

    private val repo = AuthRepository()

    fun signIn(context: Context, practiceNumber: String, password: String) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            signInSuccess.value = null

            val result = repo.login(LoginRequest(practiceNumber, password))

            if (result.isSuccess) {
                val loginResponse = result.getOrNull() as LoginResponse
                signInSuccess.value = loginResponse
                saveToken(context, loginResponse.token)
            } else {
                val exception = result.exceptionOrNull()
                errorMessage.value = exception?.message ?: "Login failed"
            }

            isLoading.value = false
        }
    }

    private fun saveToken(context: Context, token: String) {
        try {
            val masterKey = MasterKey.Builder(context.applicationContext)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()

            val prefs = EncryptedSharedPreferences.create(
                context.applicationContext,
                "secure_prefs",
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
            prefs.edit { putString("auth_token", token) }
        } catch (e: Exception) {
            e.printStackTrace()

            context.getSharedPreferences("secure_prefs", Context.MODE_PRIVATE).edit { clear() }
            errorMessage.value = "Something went wrong. Please log in again."
        }
    }
}