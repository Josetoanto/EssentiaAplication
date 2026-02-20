package com.josetoanto.myapplication.features.auth.domain.usecase

import com.josetoanto.myapplication.features.auth.domain.entities.User
import com.josetoanto.myapplication.features.auth.domain.repositories.AuthRepository

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(name: String, email: String, password: String): Result<User> {
        return authRepository.register(name, email, password)
    }
}
