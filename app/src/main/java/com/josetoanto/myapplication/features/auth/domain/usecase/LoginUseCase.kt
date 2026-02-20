package com.josetoanto.myapplication.features.auth.domain.usecase

import com.josetoanto.myapplication.features.auth.domain.repositories.AuthRepository

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<String> {
        return authRepository.login(email, password)
    }
}
