package com.jorge.practicing8.authentication.domain.usecases

class ValidatePasswordUseCase {

    operator fun invoke(password: String): Boolean {
        return password.length >= 6
    }

}