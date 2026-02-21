package com.jorge.practicing8.authentication.presentation.register

sealed interface RegisterEvent {

    data class EmailChange(val email: String): RegisterEvent
    data class PasswordChange(val password: String): RegisterEvent
    data object Register: RegisterEvent

}