package com.jorge.practicing8.authentication.presentation.login

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.jorge.practicing8.authentication.presentation.login.components.LoginForm

@Composable
fun LoginScreen(
    modifier: Modifier,
    viewModel: LoginViewModel = hiltViewModel()
) {

    val state = viewModel.state

    LoginForm(
        modifier = modifier,
        state = state,
        event = { viewModel.event(it) }
    )

}