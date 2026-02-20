package com.josetoanto.myapplication.core.data.local

interface TokenDataStore {
    suspend fun saveToken(token: String)
    suspend fun getToken(): String?
    suspend fun clearToken()
}
