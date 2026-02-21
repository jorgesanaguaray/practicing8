package com.jorge.practicing8.authentication.presentation.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorge.practicing8.authentication.domain.usecases.PasswordResult
import com.jorge.practicing8.authentication.domain.usecases.RegisterUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateEmailUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    var state by mutableStateOf(RegisterState())
        private set

    fun event(registerEvent: RegisterEvent) {

        when(registerEvent) {

            is RegisterEvent.EmailChange -> {
                state = state.copy(email = registerEvent.email)
            }
            is RegisterEvent.PasswordChange -> {
                state = state.copy(password = registerEvent.password)
            }
            RegisterEvent.Register -> {
                register()
            }

        }

    }

    private fun register() {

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

                registerUseCase(state.email, state.password).onSuccess {
                    state = state.copy(register = true)
                }.onFailure {
                    state = state.copy(generalError = it.message)
                }

                delay(3000)
                state = state.copy(loading = false)

            }

        }

    }

}