package com.jorge.practicing8.authentication.domain.usecases

class ValidatePasswordUseCase {

    operator fun invoke(password: String): PasswordResult {

        return if (password.length < 6) {
            PasswordResult.InvalidPassword("The password must be 6 or more characters long")
        } else if (!password.any { it.isLowerCase() }) {
            PasswordResult.InvalidPassword("The password must contain at least one lowercase letter")
        } else if (!password.any { it.isUpperCase() }) {
            PasswordResult.InvalidPassword("The password must contain at least one uppercase letter")
        } else if (!password.any { it.isDigit() }) {
            PasswordResult.InvalidPassword("The password must contain at least one number.")
        } else {
            PasswordResult.ValidPassword
        }

    }

}

sealed class PasswordResult {

    data object ValidPassword: PasswordResult()
    data class InvalidPassword(val error: String): PasswordResult()

}