package com.example.mobileprojectmanga.presentation.viewmodels

data class LoginUiState (
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isLoggedIn: Boolean = false,
    val isCheckingSession: Boolean = true
)