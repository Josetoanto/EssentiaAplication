package com.josetoanto.myapplication.features.Parfums.domain.repositories

import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum

interface ParfumsRepository {
    suspend fun getParfums(token: String): Result<List<Parfum>>
    suspend fun createParfum(token: String, parfum: Parfum): Result<Parfum>
    suspend fun updateParfum(token: String, id: Int, parfum: Parfum): Result<Parfum>
    suspend fun deleteParfum(token: String, id: Int): Result<Unit>
}
