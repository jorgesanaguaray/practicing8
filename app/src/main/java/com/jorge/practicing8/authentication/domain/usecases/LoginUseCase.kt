package com.jorge.practicing8.authentication.domain.usecases

import com.jorge.practicing8.authentication.domain.repository.AuthenticationRepository

class LoginUseCase(
    private val repository: AuthenticationRepository
) {

    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        return repository.login(email, password)
    }

}