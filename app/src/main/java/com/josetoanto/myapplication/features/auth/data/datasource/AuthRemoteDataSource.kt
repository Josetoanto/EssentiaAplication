package com.josetoanto.myapplication.features.auth.data.datasource

import com.josetoanto.myapplication.core.network.AuthApi
import com.josetoanto.myapplication.features.auth.data.model.AuthResponse
import com.josetoanto.myapplication.features.auth.data.model.LoginRequest
import com.josetoanto.myapplication.features.auth.data.model.RegisterRequest
import com.josetoanto.myapplication.features.auth.data.model.UserResponse

class AuthRemoteDataSource(private val authApi: AuthApi) {

    suspend fun login(loginRequest: LoginRequest): AuthResponse {
        return authApi.login(loginRequest)
    }

    suspend fun register(registerRequest: RegisterRequest): UserResponse {
        return authApi.register(registerRequest)
    }
}
