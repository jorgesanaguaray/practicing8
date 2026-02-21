package com.jorge.practicing8.authentication.presentation.login

data class LoginState(

    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val generalError: String? = null,
    val loading: Boolean = false,
    val login: Boolean = false
)