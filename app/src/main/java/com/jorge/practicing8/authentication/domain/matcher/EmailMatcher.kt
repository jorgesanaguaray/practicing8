package com.jorge.practicing8.authentication.domain.matcher

interface EmailMatcher {

    fun validateEmail(email: String): Boolean

}