package com.jorge.practicing8.authentication.domain.repository

interface LoginRepository {

    suspend fun saveUsernameAndPassword(username: String, password: String)

}