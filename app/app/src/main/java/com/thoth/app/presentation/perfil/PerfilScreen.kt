package com.thoth.app.presentation.perfil

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilScreen(
    onLogout: () -> Unit,
    viewModel: PerfilViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(uiState.successMessage) {
        if (uiState.successMessage != null) viewModel.clearMessages()
    }

    uiState.successMessage?.let { msg ->
        LaunchedEffect(msg) {
            kotlinx.coroutines.delay(2000)
            viewModel.clearMessages()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Perfil", style = MaterialTheme.typography.headlineMedium)

        // ── Dados do usuário ──────────────────────────────────────────
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Dados", style = MaterialTheme.typography.titleSmall)

                OutlinedTextField(
                    value = uiState.nome,
                    onValueChange = viewModel::onNomeChange,
                    label = { Text("Nome") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = uiState.usuario?.email ?: "",
                    onValueChange = {},
                    label = { Text("E-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false,
                    singleLine = true
                )
                OutlinedTextField(
                    value = uiState.telegramChatId,
                    onValueChange = viewModel::onTelegramChange,
                    label = { Text("Telegram Chat ID") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // Dia do resumo
                val dias = listOf("Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb")
                Text("Dia do resumo semanal", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    dias.forEachIndexed { index, dia ->
                        FilterChip(
                            selected = uiState.diaResumo == index,
                            onClick  = { viewModel.onDiaResumoChange(index) },
                            label    = { Text(dia, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }

                OutlinedTextField(
                    value = uiState.horaResumo,
                    onValueChange = viewModel::onHoraResumoChange,
                    label = { Text("Hora (HH:mm)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Button(
                    onClick  = { viewModel.salvarPerfil() },
                    modifier = Modifier.fillMaxWidth(),
                    enabled  = !uiState.isSaving
                ) {
                    if (uiState.isSaving) CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                    else Text("Salvar")
                }
            }
        }

        // ── Saldos iniciais ───────────────────────────────────────────
        if (uiState.bancos.isNotEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Saldo inicial do mês", style = MaterialTheme.typography.titleSmall)
                    uiState.bancos.forEach { banco ->
                        OutlinedTextField(
                            value         = uiState.saldosPorBanco[banco.id] ?: "",
                            onValueChange = { viewModel.onSaldoChange(banco.id, it) },
                            label         = { Text(banco.nome) },
                            modifier      = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine    = true,
                            prefix        = { Text("R$ ") }
                        )
                    }
                    Button(
                        onClick  = { viewModel.atualizarSaldos() },
                        modifier = Modifier.fillMaxWidth(),
                        enabled  = !uiState.isSaving
                    ) { Text("Atualizar saldos") }
                }
            }
        }

        // ── Ações ─────────────────────────────────────────────────────
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Ações", style = MaterialTheme.typography.titleSmall)

                OutlinedButton(
                    onClick  = { viewModel.enviarResumo() },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Enviar resumo agora") }

                OutlinedButton(
                    onClick  = {
                        val resumo = "Meu resumo financeiro Thoth:\n" +
                            "Usuário: ${uiState.usuario?.nome ?: ""}\n" +
                            "Acesse o app para mais detalhes."
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type    = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, resumo)
                        }
                        context.startActivity(Intent.createChooser(intent, "Compartilhar resumo"))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Compartilhar resumo") }

                Button(
                    onClick  = {
                        viewModel.logout()
                        onLogout()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors   = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Sair") }
            }
        }

        uiState.error?.let { err ->
            Text(err, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
        uiState.successMessage?.let { msg ->
            Text(msg, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        }
    }
}
