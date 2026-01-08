package com.simats.smartservellm_frontend.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("controllers/login.php")
    suspend fun login(@Body request: Map<String, String>): Response<LoginResponse>

    @POST("controllers/register.php")
    suspend fun signup(@Body request: Map<String, String>): Response<SignupResponse>
}
