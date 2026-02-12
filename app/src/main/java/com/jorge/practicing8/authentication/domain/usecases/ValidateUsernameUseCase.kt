package com.jorge.practicing8.authentication.domain.usecases

class ValidateUsernameUseCase {

    operator fun invoke(username: String): Boolean {
        return username.length in 1..30
    }

}