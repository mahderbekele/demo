package com.myhaki.myhaki.api



import com.myhaki.myhaki.model.DetaineeForm
import com.myhaki.myhaki.model.DetaineeResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


interface DetaineeApiService {
    @POST("drafts")
    suspend fun saveDraftForm(@Body form: DetaineeForm): Response<Unit>


    @POST("detainees/")
    suspend fun submitDetaineeForm(@Body form: DetaineeForm): Response<DetaineeResponse>
}
