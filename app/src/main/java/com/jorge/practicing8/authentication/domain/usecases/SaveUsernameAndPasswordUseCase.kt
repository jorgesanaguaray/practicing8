package com.jorge.practicing8.authentication.domain.usecases

import com.jorge.practicing8.authentication.domain.repository.LoginRepository

class SaveUsernameAndPasswordUseCase(
    private val repository: LoginRepository
) {

    suspend operator fun invoke(username: String, password: String) {
        repository.saveUsernameAndPassword(username, password)
    }

}