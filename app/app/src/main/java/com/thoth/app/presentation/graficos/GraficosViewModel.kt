package com.thoth.app.presentation.graficos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoth.app.data.remote.dto.AtualizarCdiRequest
import com.thoth.app.data.remote.dto.CriarInvestimentoRequest
import com.thoth.app.data.remote.dto.InvestimentoDto
import com.thoth.app.data.remote.dto.SaldoAtualDto
import com.thoth.app.data.remote.dto.TransacaoDto
import com.thoth.app.domain.repository.IInvestimentoRepository
import com.thoth.app.domain.repository.ISaldoRepository
import com.thoth.app.domain.repository.ITransacaoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

enum class Periodo { SEMANA, MES, PERSONALIZADO }

data class GraficosUiState(
    val periodo: Periodo = Periodo.MES,
    val transacoes: List<TransacaoDto> = emptyList(),
    val investimentos: List<InvestimentoDto> = emptyList(),
    val saldos: List<SaldoAtualDto> = emptyList(),
    val saldoTotal: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null,
    val dataInicio: LocalDate = LocalDate.now().withDayOfMonth(1),
    val dataFim: LocalDate = LocalDate.now()
)

@HiltViewModel
class GraficosViewModel @Inject constructor(
    private val transacaoRepository: ITransacaoRepository,
    private val investimentoRepository: IInvestimentoRepository,
    private val saldoRepository: ISaldoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(GraficosUiState())
    val uiState: StateFlow<GraficosUiState> = _uiState.asStateFlow()

    private val fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private var loadJob: Job? = null

    fun setPeriodo(periodo: Periodo) {
        val hoje = LocalDate.now()
        val (inicio, fim) = when (periodo) {
            Periodo.SEMANA        -> Pair(hoje.minusDays(6), hoje)
            Periodo.MES           -> Pair(hoje.withDayOfMonth(1), hoje)
            Periodo.PERSONALIZADO -> Pair(_uiState.value.dataInicio, _uiState.value.dataFim)
        }
        _uiState.update { it.copy(periodo = periodo, dataInicio = inicio, dataFim = fim) }
        carregar()
    }

    fun setDataPersonalizada(inicio: LocalDate, fim: LocalDate) {
        _uiState.update { it.copy(dataInicio = inicio, dataFim = fim) }
        carregar()
    }

    fun carregar() {
        // Cancela carga anterior para evitar race condition
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            // Lê estado atual DENTRO da coroutine para evitar snapshot desatualizado
            val state = _uiState.value
            val referencia = state.dataInicio.format(fmt)

            _uiState.update { it.copy(isLoading = true, error = null) }

            val transResult = transacaoRepository.listar(
                inicio = state.dataInicio.format(fmt),
                fim    = state.dataFim.format(fmt)
            )
            val invResult   = investimentoRepository.listar()
            val saldoResult = saldoRepository.buscarAtual(referencia)

            // Agrega erros de todas as fontes para o usuário ver falhas de rede
            val error = transResult.exceptionOrNull()?.message
                ?: saldoResult.exceptionOrNull()?.message
                ?: invResult.exceptionOrNull()?.message

            _uiState.update { it.copy(
                isLoading     = false,
                transacoes    = transResult.getOrDefault(emptyList()),
                investimentos = invResult.getOrDefault(emptyList()),
                saldos        = saldoResult.getOrNull()?.saldos ?: emptyList(),
                saldoTotal    = saldoResult.getOrNull()?.total ?: 0.0,
                error         = error
            ) }
        }
    }

    fun atualizarCdi(id: Int, percentual: Double) {
        viewModelScope.launch {
            investimentoRepository.atualizarCdi(id, AtualizarCdiRequest(percentual))
                .onSuccess { updated ->
                    _uiState.update { s -> s.copy(
                        investimentos = s.investimentos.map { if (it.id == id) updated else it }
                    ) }
                }
        }
    }

    fun deletarInvestimento(id: Int) {
        viewModelScope.launch {
            investimentoRepository.deletar(id)
                .onSuccess {
                    _uiState.update { s -> s.copy(
                        investimentos = s.investimentos.filterNot { it.id == id }
                    ) }
                }
                .onFailure { e ->
                    _uiState.update { s -> s.copy(error = "Erro ao remover investimento: ${e.message}") }
                }
        }
    }

    fun criarInvestimento(bancoId: Int, nome: String, percentualCdi: Double, dataAplicacao: String) {
        viewModelScope.launch {
            investimentoRepository.criar(CriarInvestimentoRequest(bancoId, nome, percentualCdi, dataAplicacao))
                .onSuccess { novo ->
                    _uiState.value = _uiState.value.copy(
                        investimentos = _uiState.value.investimentos + novo
                    )
                }
        }
    }
}
