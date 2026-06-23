package com.thoth.app.presentation.graficos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.patrykandpatrick.vico.compose.axis.horizontal.rememberBottomAxis
import com.patrykandpatrick.vico.compose.axis.vertical.rememberStartAxis
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.column.columnChart
import com.patrykandpatrick.vico.compose.m3.style.m3ChartStyle
import com.patrykandpatrick.vico.compose.style.ProvideChartStyle
import com.patrykandpatrick.vico.core.entry.ChartEntryModelProducer
import com.patrykandpatrick.vico.core.entry.entryOf
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.presentation.components.PieChart
import com.thoth.app.presentation.components.PieSlice

private val pieColors = listOf(
    Color(0xFF6750A4), Color(0xFF009688), Color(0xFFFF9800),
    Color(0xFFF44336), Color(0xFF2196F3), Color(0xFF4CAF50),
    Color(0xFFE91E63), Color(0xFF795548), Color(0xFF607D8B)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraficosScreen(viewModel: GraficosViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Recarrega toda vez que o usuário volta para esta aba
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.carregar()
    }

    val transacoesFiltradas = uiState.transacoes.filter {
        !it.isInvestimento && it.transferenciaParId == null
    }
    val totalEntradas = transacoesFiltradas.filter { it.tipo == "ENTRADA" }.sumOf { it.valor }
    val totalSaidas   = transacoesFiltradas.filter { it.tipo == "SAIDA"  }.sumOf { it.valor }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Filtro de período
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Periodo.entries.forEach { p ->
                FilterChip(
                    selected = uiState.periodo == p,
                    onClick  = { viewModel.setPeriodo(p) },
                    label    = { Text(p.name.lowercase().replaceFirstChar { it.uppercase() }) }
                )
            }
        }

        uiState.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }

        if (uiState.isLoading) {
            Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            // Resumo
            ResumoSection(totalEntradas, totalSaidas, uiState.saldoTotal)

            // Pizza por categoria
            val categoriaSlices = transacoesFiltradas
                .filter { it.tipo == "SAIDA" }
                .groupBy { it.categoria?.nome ?: "Outro" }
                .entries.mapIndexed { i, (nome, list) ->
                    PieSlice(nome, list.sumOf { it.valor }.toFloat(), pieColors[i % pieColors.size])
                }
            if (categoriaSlices.isNotEmpty()) {
                SectionTitle("Gastos por Categoria")
                PieChart(categoriaSlices, modifier = Modifier.fillMaxWidth())
            }

            // Barras por banco
            val bancosAgrupados = transacoesFiltradas
                .filter { it.tipo == "SAIDA" }
                .groupBy { it.banco?.nome ?: "Outro" }
                .entries.toList()

            if (bancosAgrupados.isNotEmpty()) {
                SectionTitle("Gastos por Banco")
                BarChartSection(bancosAgrupados.map { it.key to it.value.sumOf { t -> t.valor }.toFloat() })
            }

            // Investimentos
            SectionTitle("Meus Investimentos")
            InvestimentosSection(
                investimentos  = uiState.investimentos,
                onAtualizarCdi = { id, pct -> viewModel.atualizarCdi(id, pct) },
                onDeletar      = { id -> viewModel.deletarInvestimento(id) }
            )
        }
    }
}

@Composable
private fun ResumoSection(entradas: Double, saidas: Double, saldoAtual: Double) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SaldoCard("Entradas", entradas, Color(0xFF2E7D32), Modifier.weight(1f))
        SaldoCard("Saídas",   saidas,   Color(0xFFC62828), Modifier.weight(1f))
    }
    // saldoAtual = saldo inicial do mês + movimentações (calculado pelo backend)
    val corSaldo = if (saldoAtual >= 0) Color(0xFF1565C0) else Color(0xFFC62828)
    SaldoCard("Saldo Atual", saldoAtual, corSaldo, Modifier.fillMaxWidth())
}

@Composable
private fun SaldoCard(label: String, valor: Double, cor: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium)
            Text(
                "R$ %.2f".format(valor),
                style = MaterialTheme.typography.titleMedium,
                color = cor
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(title, style = MaterialTheme.typography.titleSmall)
}

@Composable
private fun BarChartSection(data: List<Pair<String, Float>>) {
    if (data.isEmpty()) return
    // Inicializa com dados imediatamente — evita crash de ChartValuesProvider.Empty
    val producer = remember(data) {
        ChartEntryModelProducer(data.mapIndexed { i, (_, v) -> entryOf(i.toFloat(), v) })
    }
    ProvideChartStyle(m3ChartStyle()) {
        Chart(
            chart              = columnChart(),
            chartModelProducer = producer,
            startAxis          = rememberStartAxis(),
            bottomAxis         = rememberBottomAxis(
                valueFormatter = { v, _ -> data.getOrNull(v.toInt())?.first ?: "" }
            ),
            modifier           = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
    }
}

@Composable
private fun InvestimentosSection(
    investimentos: List<com.thoth.app.data.remote.dto.InvestimentoDto>,
    onAtualizarCdi: (Int, Double) -> Unit,
    onDeletar: (Int) -> Unit
) {
    if (investimentos.isEmpty()) {
        Text("Nenhum investimento cadastrado", color = MaterialTheme.colorScheme.outline)
    }
    investimentos.forEach { inv ->
        InvestimentoRow(inv, onAtualizarCdi, onDeletar)
    }
}

@Composable
private fun InvestimentoRow(
    inv: com.thoth.app.data.remote.dto.InvestimentoDto,
    onAtualizarCdi: (Int, Double) -> Unit,
    onDeletar: (Int) -> Unit
) {
    var editingCdi    by remember(inv.id) { mutableStateOf(false) }
    var cdiText       by remember(inv.id) { mutableStateOf("%.0f".format(inv.percentualCdi)) }
    var confirmDelete by remember(inv.id) { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(inv.nome, style = MaterialTheme.typography.bodyMedium)
                    Text(inv.banco?.nome ?: "", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline)
                }
                if (editingCdi) {
                    OutlinedTextField(
                        value         = cdiText,
                        onValueChange = { cdiText = it },
                        label         = { Text("% CDI") },
                        modifier      = Modifier.width(80.dp),
                        singleLine    = true
                    )
                    TextButton(onClick = {
                        cdiText.toDoubleOrNull()?.let { onAtualizarCdi(inv.id, it) }
                        editingCdi = false
                    }) { Text("OK") }
                } else {
                    Text("${inv.percentualCdi.toInt()}% CDI", style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = { editingCdi = true }) { Text("Editar") }
                    IconButton(onClick = { confirmDelete = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Remover",
                            tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
            if (confirmDelete) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = { confirmDelete = false }) { Text("Cancelar") }
                    TextButton(
                        onClick = { onDeletar(inv.id) },
                        colors  = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Confirmar exclusão") }
                }
            }
        }
    }
}
