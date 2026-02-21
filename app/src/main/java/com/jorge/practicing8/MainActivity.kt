package com.jorge.practicing8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.jorge.practicing8.navigation.NavigationHost
import com.jorge.practicing8.navigation.NavigationRoute
import com.jorge.practicing8.ui.theme.Practicing8Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            Practicing8Theme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()
                    NavigationHost(
                        modifier = Modifier.padding(innerPadding),
                        navHostController = navController,
                        startDestination = getStartDestination()
                    )

                }

            }

        }

    }

    private fun getStartDestination(): NavigationRoute {

        return if (viewModel.getUserId) {
            NavigationRoute.Home
        } else if (viewModel.hasSeenOnboarding) {
            NavigationRoute.Login
        } else {
            NavigationRoute.Onboarding
        }

    }

}