package com.jorge.practicing8.authentication.domain.usecases

import com.jorge.practicing8.authentication.domain.repository.AuthenticationRepository

class GetUserIdUseCase(
    private val repository: AuthenticationRepository
) {

    operator fun invoke(): String? {
        return repository.getUserId()
    }

}