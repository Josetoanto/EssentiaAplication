package com.josetoanto.myapplication.features.auth.data.repository

import com.josetoanto.myapplication.core.data.local.TokenDataStore
import com.josetoanto.myapplication.features.auth.data.datasource.AuthRemoteDataSource
import com.josetoanto.myapplication.features.auth.data.mapper.toDomain
import com.josetoanto.myapplication.features.auth.data.model.LoginRequest
import com.josetoanto.myapplication.features.auth.data.model.RegisterRequest
import com.josetoanto.myapplication.features.auth.domain.entities.User
import com.josetoanto.myapplication.features.auth.domain.repositories.AuthRepository

class AuthRepositoryImpl(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<String> {
        return try {
            val response = authRemoteDataSource.login(LoginRequest(email, password))
            val token = response.toDomain()
            tokenDataStore.saveToken(token)
            Result.success(token)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> {
        return try {
            val response = authRemoteDataSource.register(RegisterRequest(name, email, password))
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }

    override suspend fun getToken(): String? {
        return tokenDataStore.getToken()
    }
}
