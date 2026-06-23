package com.thoth.app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoth.app.data.local.datastore.SessionDataStore
import com.thoth.app.data.remote.dto.CadastroRequest
import com.thoth.app.data.remote.dto.LoginRequest
import com.thoth.app.domain.repository.IAuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: IAuthRepository,
    private val session: SessionDataStore
) : ViewModel() {

    // tokenFlow: null = ainda carregando, "" = não autenticado, string = token válido
    val tokenFlow = session.tokenFlow.map { it ?: "" }

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, senha: String) {
        if (email.isBlank() || senha.isBlank()) {
            _uiState.value = AuthUiState(error = "Preencha todos os campos")
            return
        }
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            authRepository.login(LoginRequest(email.trim(), senha))
                .onSuccess { _uiState.value = AuthUiState(success = true) }
                .onFailure { _uiState.value = AuthUiState(error = it.message ?: "Erro ao fazer login") }
        }
    }

    fun cadastro(nome: String, email: String, senha: String, telegramChatId: String) {
        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            _uiState.value = AuthUiState(error = "Preencha os campos obrigatórios")
            return
        }
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            authRepository.cadastro(CadastroRequest(nome.trim(), email.trim(), senha, telegramChatId.trim()))
                .onSuccess { _uiState.value = AuthUiState(success = true) }
                .onFailure { _uiState.value = AuthUiState(error = it.message ?: "Erro ao cadastrar") }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun logout() {
        viewModelScope.launch { session.clearSession() }
    }
}
