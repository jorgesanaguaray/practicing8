package com.jorge.practicing8.authentication.domain.usecases

import com.jorge.practicing8.authentication.domain.matcher.EmailMatcher

class ValidateEmailUseCase(
    private val emailMatcher: EmailMatcher
) {
    operator fun invoke(email: String): Boolean {
        return emailMatcher.validateEmail(email)
    }
}