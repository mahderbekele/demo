package com.myhaki.myhaki.api


import com.myhaki.myhaki.model.CaseForm
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface CaseApiService {
    @POST("cases/")
    suspend fun submitCaseForm(@Body form: CaseForm): Response<Unit>
}
