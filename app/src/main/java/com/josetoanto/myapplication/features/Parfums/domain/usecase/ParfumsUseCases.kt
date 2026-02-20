package com.josetoanto.myapplication.features.Parfums.domain.usecase

import com.josetoanto.myapplication.features.Parfums.domain.entities.Parfum
import com.josetoanto.myapplication.features.Parfums.domain.repositories.ParfumsRepository

class GetParfumsUseCase(private val repository: ParfumsRepository) {
    suspend operator fun invoke(token: String): Result<List<Parfum>> = repository.getParfums(token)
}

class CreateParfumUseCase(private val repository: ParfumsRepository) {
    suspend operator fun invoke(token: String, parfum: Parfum): Result<Parfum> =
        repository.createParfum(token, parfum)
}

class PutParfumUseCase(private val repository: ParfumsRepository) {
    suspend operator fun invoke(token: String, id: Int, parfum: Parfum): Result<Parfum> =
        repository.updateParfum(token, id, parfum)
}

class DeleteParfumUseCase(private val repository: ParfumsRepository) {
    suspend operator fun invoke(token: String, id: Int): Result<Unit> =
        repository.deleteParfum(token, id)
}
