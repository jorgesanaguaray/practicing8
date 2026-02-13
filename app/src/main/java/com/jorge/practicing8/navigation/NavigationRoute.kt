package com.jorge.practicing8.navigation

sealed class NavigationRoute(val route: String) {

    data object Onboarding: NavigationRoute("onboarding")
    data object Login: NavigationRoute("login")
    data object Register: NavigationRoute("register")
    data object Home: NavigationRoute("home")

}