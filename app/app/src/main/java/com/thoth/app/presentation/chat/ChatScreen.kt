package com.thoth.app.presentation.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.presentation.components.IndicadoresBar
import com.thoth.app.presentation.components.TransacaoConfirmCard
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel = hiltViewModel()) {
    val uiState      by viewModel.uiState.collectAsStateWithLifecycle()
    val listState     = rememberLazyListState()
    val scope         = rememberCoroutineScope()
    var showCamera    by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.size - 1)
        }
    }

    if (showCamera) {
        CameraScreen(
            onFotoCapturada = { path ->
                showCamera = false
                uiState.lastConfirmedTransacaoId?.let { id ->
                    viewModel.salvarFotoNaTransacao(id, path)
                }
            },
            onFechar = { showCamera = false }
        )
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Barra de indicadores
        IndicadoresBar(
            indicadores = uiState.indicadores,
            isLoading   = uiState.indicadoresLoading
        )

        HorizontalDivider()

        // Lista de mensagens
        LazyColumn(
            state    = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding      = PaddingValues(vertical = 12.dp)
        ) {
            items(uiState.messages, key = { msg ->
                when (msg) {
                    is ChatMessage.User        -> msg.id
                    is ChatMessage.ParseResult -> msg.id
                    is ChatMessage.System      -> msg.id
                    is ChatMessage.Loading     -> msg.id
                }
            }) { msg ->
                when (msg) {
                    is ChatMessage.User        -> UserBubble(msg.text)
                    is ChatMessage.Loading     -> LoadingBubble()
                    is ChatMessage.System      -> SystemBubble(msg.text)
                    is ChatMessage.ParseResult -> TransacaoConfirmCard(
                        transacoes         = msg.transacoes,
                        onConfirmar        = { viewModel.confirmarTransacoes(msg.transacoes, msg.id) },
                        onEditar           = { /* TODO: bottom sheet de edição */ }
                    )
                }
            }
        }

        HorizontalDivider()

        // Campo de input
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { showCamera = true }) {
                Icon(Icons.Default.CameraAlt, "Foto comprovante")
            }
            OutlinedTextField(
                value         = uiState.inputText,
                onValueChange = viewModel::onInputChange,
                placeholder   = { Text("Digite um gasto...") },
                modifier      = Modifier.weight(1f),
                maxLines      = 3,
                shape         = RoundedCornerShape(24.dp)
            )
            Spacer(Modifier.width(4.dp))
            IconButton(
                onClick  = { viewModel.enviarTexto() },
                enabled  = uiState.inputText.isNotBlank()
            ) {
                Icon(Icons.Default.Send, "Enviar")
            }
        }
    }
}

@Composable
private fun UserBubble(text: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
        Surface(
            shape = RoundedCornerShape(16.dp, 4.dp, 16.dp, 16.dp),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text  = text,
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun SystemBubble(text: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
        Surface(
            shape = RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text     = text,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun LoadingBubble() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
        Surface(
            shape = RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            CircularProgressIndicator(
                modifier = Modifier.padding(12.dp).size(20.dp),
                strokeWidth = 2.dp
            )
        }
    }
}
