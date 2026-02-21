package com.jorge.practicing8.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.jorge.practicing8.authentication.presentation.login.LoginScreen
import com.jorge.practicing8.authentication.presentation.register.RegisterScreen
import com.jorge.practicing8.onboarding.presentation.OnboardingScreen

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
                onLogin = {
                    navHostController.navigate(NavigationRoute.Home.route) {
                        popUpTo(navHostController.graph.id) {
                            inclusive = true
                        }
                    }
                },
                onRegister = {
                    navHostController.navigate(NavigationRoute.Register.route)
                }
            )

        }

        composable(NavigationRoute.Register.route) {

            RegisterScreen(
                modifier = modifier,
                onRegister = {
                    navHostController.navigate(NavigationRoute.Home.route) {
                        popUpTo(navHostController.graph.id) {
                            inclusive = true
                        }
                    }
                },
                onLogin = {
                    navHostController.navigate(NavigationRoute.Login.route)
                }
            )

        }

        composable(NavigationRoute.Home.route) {
            Text(text = "Home Screen", modifier = modifier)
        }

    }

}