package com.jorge.practicing8.authentication.presentation.login

sealed interface LoginEvent {

    data class UsernameChange(val username: String): LoginEvent
    data class PasswordChange(val password: String): LoginEvent
    data object LogIn: LoginEvent

}