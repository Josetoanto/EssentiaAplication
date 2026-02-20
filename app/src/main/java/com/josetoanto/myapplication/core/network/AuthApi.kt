package com.josetoanto.myapplication.core.network

import com.josetoanto.myapplication.features.auth.data.model.AuthResponse
import com.josetoanto.myapplication.features.auth.data.model.LoginRequest
import com.josetoanto.myapplication.features.auth.data.model.RegisterRequest
import com.josetoanto.myapplication.features.auth.data.model.UserResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): UserResponse
}
