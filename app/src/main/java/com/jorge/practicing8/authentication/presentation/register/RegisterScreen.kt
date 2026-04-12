package com.jorge.practicing8.authentication.presentation.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.jorge.practicing8.authentication.presentation.register.components.RegisterForm

@Composable
fun RegisterScreen(
    modifier: Modifier,
    viewModel: RegisterViewModel = hiltViewModel(),
    onRegister: () -> Unit,
    onLogin: () -> Unit
) {

    val state = viewModel.state

    LaunchedEffect(state.register) {
        if (state.register) onRegister()
    }

    RegisterForm(
        modifier = modifier,
        state = state,
        event = viewModel::event,
        onLogin = onLogin
    )

}