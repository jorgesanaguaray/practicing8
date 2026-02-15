package com.jorge.practicing8.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.jorge.practicing8.authentication.data.repository.LoginRepositoryImpl
import com.jorge.practicing8.authentication.domain.usecases.SaveUsernameAndPasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateUsernameUseCase
import com.jorge.practicing8.authentication.presentation.login.LoginScreen
import com.jorge.practicing8.authentication.presentation.login.LoginViewModel
import com.jorge.practicing8.onboarding.presentation.OnboardingScreen

val loginViewModel = LoginViewModel(
    validateUsernameUseCase = ValidateUsernameUseCase(),
    validatePasswordUseCase = ValidatePasswordUseCase(),
    saveUsernameAndPasswordUseCase = SaveUsernameAndPasswordUseCase(LoginRepositoryImpl())
)

@Composable
fun NavigationHost(
    modifier: Modifier,
    navHostController: NavHostController,
    startDestination: NavigationRoute
) {

    NavHost(navController = navHostController, startDestination = startDestination.route) {

        composable(NavigationRoute.Onboarding.route) {

            OnboardingScreen(
                modifier = modifier
            ) {
                navHostController.popBackStack()
                navHostController.navigate(NavigationRoute.Login.route)
            }

        }

        composable(NavigationRoute.Login.route) {

            LoginScreen(
                modifier = modifier,
                viewModel = loginViewModel
            )

        }

        composable(NavigationRoute.Register.route) {
            Text(text = "Register Screen", modifier = modifier)
        }

        composable(NavigationRoute.Home.route) {
            Text(text = "Home Screen", modifier = modifier)
        }

    }

}