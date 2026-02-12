package com.jorge.practicing8.authentication.presentation.login

data class LoginState(

    val username: String = "",
    val password: String = "",
    val usernameError: Boolean = false,
    val passwordError: Boolean = false

)