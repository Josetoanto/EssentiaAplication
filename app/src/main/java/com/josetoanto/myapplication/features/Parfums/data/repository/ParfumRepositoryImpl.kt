package com.josetoanto.myapplication.features.Parfums.data.repository

import com.josetoanto.myapplication.features.Parfums.data.datasource.ParfumsRemoteDataSource
import com.josetoanto.myapplication.features.Parfums.data.mapper.toDomain
import com.josetoanto.myapplication.features.Parfums.data.mapper.toRequest
import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum
import com.josetoanto.myapplication.features.Parfums.domain.repositories.ParfumsRepository

class ParfumRepositoryImpl(
    private val remoteDataSource: ParfumsRemoteDataSource
) : ParfumsRepository {

    override suspend fun getParfums(token: String): Result<List<Parfum>> {
        return try {
            val list = remoteDataSource.getParfums(token).map { it.toDomain() }
            Result.success(list)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createParfum(token: String, parfum: Parfum): Result<Parfum> {
        return try {
            val response = remoteDataSource.createParfum(token, parfum.toRequest())
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateParfum(token: String, id: Int, parfum: Parfum): Result<Parfum> {
        return try {
            val response = remoteDataSource.updateParfum(token, id, parfum.toRequest())
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteParfum(token: String, id: Int): Result<Unit> {
        return try {
            remoteDataSource.deleteParfum(token, id)  // Ignoramos el body
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
