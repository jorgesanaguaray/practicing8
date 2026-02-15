package com.jorge.practicing8.authentication.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jorge.practicing8.authentication.domain.usecases.SaveUsernameAndPasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateUsernameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor (
    private val validateUsernameUseCase: ValidateUsernameUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val saveUsernameAndPasswordUseCase: SaveUsernameAndPasswordUseCase
): ViewModel() {

    var state by mutableStateOf(LoginState())
        private set

    fun event(loginEvent: LoginEvent) {

        when(loginEvent) {

            is LoginEvent.UsernameChange -> {
                state = state.copy(username = loginEvent.username)
            }
            is LoginEvent.PasswordChange -> {
                state = state.copy(password = loginEvent.password)
            }
            LoginEvent.LogIn -> {

                val usernameResult = validateUsernameUseCase(state.username)
                state = state.copy(usernameError = !usernameResult)

                val passwordResult = validatePasswordUseCase(state.password)
                state = state.copy(passwordError = !passwordResult)

                if (usernameResult && passwordResult) {
                    viewModelScope.launch {
                        saveUsernameAndPasswordUseCase(state.username, state.password)
                    }
                }

            }

        }

    }

}