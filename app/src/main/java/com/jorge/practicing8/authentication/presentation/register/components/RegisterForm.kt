package com.jorge.practicing8.authentication.presentation.register.components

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
import com.jorge.practicing8.authentication.presentation.register.RegisterEvent
import com.jorge.practicing8.authentication.presentation.register.RegisterState

@Composable
fun RegisterForm(
    modifier: Modifier,
    state: RegisterState,
    event: (RegisterEvent) -> Unit,
    onLogin: () -> Unit
) {

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(value = state.email, onValueChange = { event(RegisterEvent.EmailChange(it)) })
        if (state.emailError != null) Text(text = state.emailError)
        OutlinedTextField(value = state.password, onValueChange = { event(RegisterEvent.PasswordChange(it)) })
        if (state.passwordError != null) Text(text = state.passwordError)
        Button(onClick = { event(RegisterEvent.Register) }) {
            Text(text = "Register")
        }
        if (state.generalError != null) Text(text = state.generalError)
        TextButton(onClick = onLogin) {
            Text(text = "Do you already have an account? Log in")
        }
        if (state.loading) CircularProgressIndicator()
    }

}