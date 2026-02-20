package com.josetoanto.myapplication.features.auth.domain.repositories

import com.josetoanto.myapplication.features.auth.domain.entities.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<String>
    suspend fun register(name: String, email: String, password: String): Result<User>
    suspend fun logout()
    suspend fun getToken(): String?
}
