package com.jorge.practicing8.authentication.domain.repository

interface AuthenticationRepository {

    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String): Result<Unit>
    fun getUserId(): String?

}