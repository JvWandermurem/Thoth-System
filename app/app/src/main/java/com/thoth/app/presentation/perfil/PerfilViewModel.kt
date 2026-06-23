package com.thoth.app.presentation.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoth.app.data.local.datastore.SessionDataStore
import com.thoth.app.data.remote.dto.AtualizarPerfilRequest
import com.thoth.app.data.remote.dto.BancoDto
import com.thoth.app.data.remote.dto.CriarSaldoRequest
import com.thoth.app.data.remote.dto.UsuarioDto
import com.thoth.app.domain.repository.ISaldoRepository
import com.thoth.app.domain.repository.IUsuarioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class PerfilUiState(
    val usuario: UsuarioDto? = null,
    val bancos: List<BancoDto> = emptyList(),
    val saldosPorBanco: Map<Int, String> = emptyMap(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null,
    // Campos de edição
    val nome: String = "",
    val telegramChatId: String = "",
    val diaResumo: Int = 0,
    val horaResumo: String = "20:00"
)

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val usuarioRepository: IUsuarioRepository,
    private val saldoRepository: ISaldoRepository,
    private val session: SessionDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    init { carregar() }

    private fun carregar() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val perfilResult = usuarioRepository.getPerfil()
            val bancosResult = usuarioRepository.getBancos()

            perfilResult.onSuccess { u ->
                _uiState.value = _uiState.value.copy(
                    usuario        = u,
                    nome           = u.nome,
                    telegramChatId = u.telegramChatId,
                    diaResumo      = u.diaResumo,
                    horaResumo     = u.horaResumo
                )
            }
            bancosResult.onSuccess { bancos ->
                _uiState.value = _uiState.value.copy(bancos = bancos)
            }
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun onNomeChange(v: String)           { _uiState.value = _uiState.value.copy(nome = v) }
    fun onTelegramChange(v: String)       { _uiState.value = _uiState.value.copy(telegramChatId = v) }
    fun onDiaResumoChange(v: Int)         { _uiState.value = _uiState.value.copy(diaResumo = v) }
    fun onHoraResumoChange(v: String)     { _uiState.value = _uiState.value.copy(horaResumo = v) }
    fun onSaldoChange(bancoId: Int, v: String) {
        _uiState.value = _uiState.value.copy(
            saldosPorBanco = _uiState.value.saldosPorBanco + (bancoId to v)
        )
    }

    fun salvarPerfil() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true)
            val state = _uiState.value
            usuarioRepository.atualizarPerfil(
                AtualizarPerfilRequest(
                    nome           = state.nome,
                    telegramChatId = state.telegramChatId,
                    diaResumo      = state.diaResumo,
                    horaResumo     = state.horaResumo
                )
            ).onSuccess {
                _uiState.value = _uiState.value.copy(
                    isSaving       = false,
                    successMessage = "Perfil atualizado!"
                )
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    error    = it.message
                )
            }
        }
    }

    fun atualizarSaldos() {
        val referencia = LocalDate.now().withDayOfMonth(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true, error = null)
            var hadError = false
            _uiState.value.saldosPorBanco.forEach { (bancoId, valorStr) ->
                val valor = valorStr.replace(",", ".").toDoubleOrNull() ?: return@forEach
                saldoRepository.criar(CriarSaldoRequest(bancoId, valor, referencia))
                    .onFailure {
                        hadError = true
                        _uiState.value = _uiState.value.copy(error = it.message)
                    }
            }
            _uiState.value = _uiState.value.copy(
                isSaving       = false,
                successMessage = if (!hadError) "Saldos atualizados!" else null
            )
        }
    }

    fun enviarResumo() {
        viewModelScope.launch {
            usuarioRepository.enviarResumo()
                .onSuccess { _uiState.value = _uiState.value.copy(successMessage = "Resumo enviado!") }
                .onFailure { _uiState.value = _uiState.value.copy(error = it.message) }
        }
    }

    fun logout() {
        viewModelScope.launch { session.clearSession() }
    }

    fun clearMessages() {
        _uiState.value = _uiState.value.copy(error = null, successMessage = null)
    }
}
