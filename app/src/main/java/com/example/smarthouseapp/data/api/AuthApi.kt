package com.example.smarthouseapp.data.api

import com.example.smarthouseapp.data.model.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/token")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginResponse>

    @POST("users")
    suspend fun register(@Body request: RegisterRequest): ApiResponse<UserResponse>

    @GET("users/myInfo")
    suspend fun getMyInfo(): ApiResponse<UserResponse>
}
