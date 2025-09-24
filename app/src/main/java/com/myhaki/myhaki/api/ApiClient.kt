package com.myhaki.myhaki.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Context
import com.myhaki.myhaki.auth.AuthInterceptor
import com.myhaki.myhaki.auth.TokenManager
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import kotlin.getValue

object ApiClient {
    private const val BASE_URL = "https://myhaki-3e53581dd62e.herokuapp.com/api/"
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun <T> buildApiClient(apiInterface: Class<T>): T {
        return retrofit.create(apiInterface)
    }
}

object RetrofitClient {

    private lateinit var tokenManager: TokenManager

    fun initialize(context: Context) {
        tokenManager = TokenManager.getInstance(context)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val authInterceptor by lazy {
        AuthInterceptor { tokenManager.authToken }
    }

    private val client by lazy {
        OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()
    }

    private fun <T> createService(baseUrl: String, serviceClass: Class<T>): T {
        return Retrofit.Builder()
            .baseUrl(baseUrl.trim())
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(serviceClass)
    }

    val detaineeApiService: DetaineeApiService by lazy {
        createService(
            "https://myhaki-3e53581dd62e.herokuapp.com/api/",
            DetaineeApiService::class.java
        )
    }

    val caseApiService: CaseApiService by lazy {
        createService(
            "https://myhaki-3e53581dd62e.herokuapp.com/api/",
            CaseApiService::class.java
        )
    }
}