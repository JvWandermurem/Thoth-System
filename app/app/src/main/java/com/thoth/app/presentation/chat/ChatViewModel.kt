package com.thoth.app.presentation.chat

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoth.app.data.remote.dto.CriarTransacaoRequest
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.domain.model.Indicador
import com.thoth.app.domain.repository.IIndicadorRepository
import com.thoth.app.domain.repository.ITransacaoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

sealed class ChatMessage {
    data class User(val text: String, val id: String = UUID.randomUUID().toString()) : ChatMessage()
    data class ParseResult(val transacoes: List<TransacaoDto>, val id: String = UUID.randomUUID().toString()) : ChatMessage()
    data class System(val text: String, val id: String = UUID.randomUUID().toString()) : ChatMessage()
    data class Loading(val id: String = UUID.randomUUID().toString()) : ChatMessage()
}

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val inputText: String = "",
    val indicadores: Indicador? = null,
    val indicadoresLoading: Boolean = false,
    val lastConfirmedTransacaoId: Int? = null
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val transacaoRepository: ITransacaoRepository,
    private val indicadorRepository: IIndicadorRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init { carregarIndicadores() }

    fun carregarIndicadores() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(indicadoresLoading = true)
            indicadorRepository.buscar()
                .onSuccess { _uiState.value = _uiState.value.copy(indicadores = it, indicadoresLoading = false) }
                .onFailure { _uiState.value = _uiState.value.copy(indicadoresLoading = false) }
        }
    }

    fun onInputChange(text: String) {
        _uiState.value = _uiState.value.copy(inputText = text)
    }

    fun enviarTexto() {
        val texto = _uiState.value.inputText.trim()
        if (texto.isBlank()) return

        val loadingMsg = ChatMessage.Loading()
        _uiState.value = _uiState.value.copy(
            messages  = _uiState.value.messages + ChatMessage.User(texto) + loadingMsg,
            inputText = ""
        )

        viewModelScope.launch {
            transacaoRepository.parseTexto(texto)
                .onSuccess { response ->
                    _uiState.value = _uiState.value.copy(
                        messages = _uiState.value.messages
                            .filterNot { it is ChatMessage.Loading && it.id == loadingMsg.id } +
                            ChatMessage.ParseResult(response.transacoes)
                    )
                }
                .onFailure { err ->
                    _uiState.value = _uiState.value.copy(
                        messages = _uiState.value.messages
                            .filterNot { it is ChatMessage.Loading && it.id == loadingMsg.id } +
                            ChatMessage.System("❌ ${err.message ?: "Erro ao parsear"}")
                    )
                }
        }
    }

    fun confirmarTransacoes(transacoes: List<TransacaoDto>, parseResultId: String) {
        viewModelScope.launch {
            var salvas = 0
            var erros  = 0
            var ultimoId: Int? = null
            transacoes.forEach { t ->
                transacaoRepository.criar(
                    CriarTransacaoRequest(
                        bancoId        = t.bancoId,
                        categoriaId    = t.categoriaId,
                        investimentoId = t.investimentoId,
                        valor          = t.valor,
                        tipo           = t.tipo,
                        isInvestimento = t.isInvestimento,
                        data           = t.data,
                        textoOriginal  = t.textoOriginal
                    )
                ).onSuccess {
                    salvas++
                    ultimoId = it.id
                    transacaoRepository.saveCache(it.toDomain())
                }.onFailure {
                    erros++
                }
            }

            val msg = when {
                erros == 0  -> "✅ $salvas transação(ões) salva(s)!"
                salvas == 0 -> "❌ Falha ao salvar: banco ou categoria não reconhecido pelo sistema."
                else        -> "✅ $salvas salva(s) | ❌ $erros com erro (banco/categoria não reconhecido)"
            }

            _uiState.value = _uiState.value.copy(
                messages = _uiState.value.messages
                    .filterNot { it is ChatMessage.ParseResult && it.id == parseResultId } +
                    ChatMessage.System(msg),
                lastConfirmedTransacaoId = ultimoId
            )

            if (salvas > 0) showNotification(salvas)
        }
    }

    fun salvarFotoNaTransacao(transacaoId: Int, path: String) {
        viewModelScope.launch { transacaoRepository.updateFotoPath(transacaoId, path) }
    }

    private fun showNotification(count: Int) {
        val channelId = "transacoes"
        val manager   = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(
            NotificationChannel(channelId, "Transações", NotificationManager.IMPORTANCE_DEFAULT)
        )
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Thoth")
            .setContentText("$count transação(ões) salva(s) com sucesso!")
            .setAutoCancel(true)
            .build()
        manager.notify(System.currentTimeMillis().toInt(), notification)
    }

    private fun com.thoth.app.data.remote.dto.TransacaoDto.toDomain() =
        com.thoth.app.domain.model.Transacao(
            id             = id,
            usuarioId      = usuarioId,
            bancoId        = bancoId,
            bancoNome      = banco?.nome ?: "",
            categoriaId    = categoriaId,
            categoriaNome  = categoria?.nome ?: "",
            valor          = valor,
            tipo           = tipo,
            isInvestimento = isInvestimento,
            data           = data,
            textoOriginal  = textoOriginal
        )
}
