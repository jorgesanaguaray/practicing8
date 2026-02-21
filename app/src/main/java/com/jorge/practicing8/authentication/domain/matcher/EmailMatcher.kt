package com.jorge.practicing8.authentication.domain.matcher

interface EmailMatcher {

    fun isValid(email: String): Boolean

}