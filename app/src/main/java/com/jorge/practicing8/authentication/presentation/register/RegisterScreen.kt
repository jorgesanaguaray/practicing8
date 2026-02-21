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

    LaunchedEffect(viewModel.state.register) {
        if (viewModel.state.register) onRegister()
    }

    val state = viewModel.state

    RegisterForm(
        modifier = modifier,
        state = state,
        event = viewModel::event,
        onLogin = onLogin
    )

}