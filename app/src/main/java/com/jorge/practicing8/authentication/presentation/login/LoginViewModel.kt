package com.jorge.practicing8.authentication.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorge.practicing8.authentication.domain.usecases.LoginUseCase
import com.jorge.practicing8.authentication.domain.usecases.PasswordResult
import com.jorge.practicing8.authentication.domain.usecases.ValidateEmailUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor (
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val loginUseCase: LoginUseCase
): ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    fun event(loginEvent: LoginEvent) {

        when(loginEvent) {

            is LoginEvent.EmailChange -> {
                state = state.copy(email = loginEvent.email)
            }
            is LoginEvent.PasswordChange -> {
                state = state.copy(password = loginEvent.password)
            }
            LoginEvent.Login -> {
                login()
            }

        }

    }

    private fun login() {

        state = state.copy(emailError = null, passwordError = null, generalError = null)

        if (!validateEmailUseCase(state.email)) {
            state = state.copy(emailError = "Invalid Email")
        }

        val passwordResult = validatePasswordUseCase(state.password)
        if (passwordResult is PasswordResult.InvalidPassword) {
            state = state.copy(passwordError = passwordResult.error)
        }

        if (state.emailError == null && state.passwordError == null) {

            viewModelScope.launch {

                state = state.copy(loading = true)

                loginUseCase(state.email, state.password).onSuccess {
                    state = state.copy(login = true)
                }.onFailure {
                    state = state.copy(generalError = it.message)
                }

                delay(3000)
                state = state.copy(loading = false)

            }

        }

    }

}