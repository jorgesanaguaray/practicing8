package com.jorge.practicing8.authentication.presentation.register

data class RegisterState(

    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val generalError: String? = null,
    val loading: Boolean = false,
    val register: Boolean = false

)