package com.example.mobileprojectmanga.presentation.viewmodels

import com.example.mobileprojectmanga.repositories.AuthRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class LoginViewModelFactory (
    private val authRepository: AuthRepository): ViewModelProvider.Factory
{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass != LoginViewModel::class.java) {
            throw IllegalArgumentException("Unknown ViewModel class")
        }
        return modelClass.cast(LoginViewModel(authRepository))
    }
}