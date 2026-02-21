package com.jorge.practicing8.authentication.presentation.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.jorge.practicing8.authentication.presentation.login.components.LoginForm

@Composable
fun LoginScreen(
    modifier: Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
    onLogin: () -> Unit,
    onRegister: () -> Unit
) {

    LaunchedEffect(viewModel.state.login) {
        if (viewModel.state.login) onLogin()
    }

    val state = viewModel.state

    LoginForm(
        modifier = modifier,
        state = state,
        event = viewModel::event,
        onRegister = onRegister
    )

}