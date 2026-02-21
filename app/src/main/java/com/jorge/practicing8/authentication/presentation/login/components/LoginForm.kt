package com.jorge.practicing8.authentication.presentation.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.jorge.practicing8.authentication.presentation.login.LoginEvent
import com.jorge.practicing8.authentication.presentation.login.LoginState

@Composable
fun LoginForm(
    modifier: Modifier,
    state: LoginState,
    event: (LoginEvent) -> Unit,
    onRegister: () -> Unit
) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(value = state.email, onValueChange = { event(LoginEvent.EmailChange(it)) })
        if (state.emailError != null) Text(text = state.emailError)
        OutlinedTextField(value = state.password, onValueChange = { event(LoginEvent.PasswordChange(it)) })
        if (state.passwordError != null) Text(text = state.passwordError)
        Button(onClick = { event(LoginEvent.Login) }) {
            Text(text = "Log In")
        }
        if (state.generalError != null) Text(text = state.generalError)
        TextButton(onClick = onRegister) {
            Text(text = "Don't you have an account? Register Here")
        }
        if (state.loading) CircularProgressIndicator()
    }

}