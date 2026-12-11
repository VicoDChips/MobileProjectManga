package com.example.mobileprojectmanga.repositories

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
}