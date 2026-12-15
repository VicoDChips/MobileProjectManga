package com.example.mobileprojectmanga.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileprojectmanga.repositories.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel (
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val hasActiveSession = authRepository.hasActiveSession()
            _uiState.update { it.copy(isLoggedIn = hasActiveSession, isCheckingSession = false) }
        }
    }

    fun onEmailChanged(email: String) {
        _uiState.value = _uiState.value.copy(email = email)
    }

    fun onPasswordChanged(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }
    fun login(){
        val state = _uiState.value
        if (state.email.isBlank() || state.password.isBlank()){
            _uiState.value = state.copy(error = "Email et mot de passe requis")
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = authRepository.login(state.email, state.password)

            _uiState.update {currentState ->
                result.fold(
                    onSuccess = { currentState.copy(isLoading = false, isLoggedIn = true) },
                    onFailure = { currentState.copy(isLoading = false, error = it.message) }
                )
            }
        }
    }
}