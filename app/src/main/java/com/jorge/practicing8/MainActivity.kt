package com.jorge.practicing8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.jorge.practicing8.authentication.data.repository.LoginRepositoryImpl
import com.jorge.practicing8.authentication.domain.usecases.SaveUsernameAndPasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidatePasswordUseCase
import com.jorge.practicing8.authentication.domain.usecases.ValidateUsernameUseCase
import com.jorge.practicing8.authentication.presentation.login.LoginScreen
import com.jorge.practicing8.authentication.presentation.login.LoginViewModel
import com.jorge.practicing8.ui.theme.Practicing8Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            Practicing8Theme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val viewModel = LoginViewModel(
                        validateUsernameUseCase = ValidateUsernameUseCase(),
                        validatePasswordUseCase = ValidatePasswordUseCase(),
                        saveUsernameAndPasswordUseCase = SaveUsernameAndPasswordUseCase(LoginRepositoryImpl())
                    )

                    LoginScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )

                }

            }

        }

    }

}