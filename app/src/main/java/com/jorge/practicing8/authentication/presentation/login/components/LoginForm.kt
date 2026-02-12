package com.jorge.practicing8.authentication.presentation.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.jorge.practicing8.authentication.presentation.login.LoginEvent
import com.jorge.practicing8.authentication.presentation.login.LoginState

@Composable
fun LoginForm(
    modifier: Modifier,
    state: LoginState,
    event: (LoginEvent) -> Unit
) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(value = state.username, onValueChange = { event(LoginEvent.UsernameChange(it)) })
        OutlinedTextField(value = state.password, onValueChange = { event(LoginEvent.PasswordChange(it)) })
        Button(onClick = { event(LoginEvent.LogIn) }) {
            Text(text = "Log In")
        }
        if (state.usernameError) Text(text = "Username Error")
        if (state.passwordError) Text(text = "Password Error")
    }

}