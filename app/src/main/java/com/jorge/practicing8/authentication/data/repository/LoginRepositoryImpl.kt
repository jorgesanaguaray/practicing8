package com.jorge.practicing8.authentication.data.repository

import com.jorge.practicing8.authentication.domain.repository.LoginRepository

class LoginRepositoryImpl: LoginRepository {

    private val usernames: MutableList<String> = mutableListOf()
    private val passwords: MutableList<String> = mutableListOf()

    override suspend fun saveUsernameAndPassword(username: String, password: String) {
        usernames.add(username)
        passwords.add(password)
    }

}