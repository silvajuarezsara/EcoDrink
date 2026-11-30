package com.example.ecodrink.ui.reportes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecodrink.data.EstadoLote
import com.example.ecodrink.data.Lote
import com.example.ecodrink.data.LotesRepository
import com.example.ecodrink.data.estado
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Lo que muestra la pantalla de Reportes: el resumen de TODOS los lotes.
 */
data class ReportesUiState(
    val insumoTotal: Double = 0.0,
    val produccionTotal: Double = 0.0,
    val residuosTotal: Double = 0.0,
    val lotesRegistrados: Int = 0,
    val mermaPromedio: Double = 0.0,
    val aceptables: Int = 0,
    val excesivas: Int = 0,
    val inconsistentes: Int = 0,
    val lotes: List<Lote> = emptyList()
)

class ReportesViewModel(private val lotesRepository: LotesRepository) : ViewModel() {

    val reportesUiState: StateFlow<ReportesUiState> =
        lotesRepository.getAllLotesStream()
            .map { lotes ->
                val insumo = lotes.sumOf { it.insumo }
                val residuos = lotes.sumOf { it.residuos }
                ReportesUiState(
                    insumoTotal = insumo,
                    produccionTotal = lotes.sumOf { it.producido },
                    residuosTotal = residuos,
                    lotesRegistrados = lotes.size,
                    mermaPromedio = if (insumo > 0) residuos / insumo * 100 else 0.0,
                    aceptables = lotes.count { it.estado() == EstadoLote.ACEPTABLE },
                    excesivas = lotes.count { it.estado() == EstadoLote.EXCESIVA },
                    inconsistentes = lotes.count { it.estado() == EstadoLote.INCONSISTENTE },
                    lotes = lotes
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = ReportesUiState()
            )

    /** Borra un lote de la base de datos. Los reportes se actualizan solos. */
    fun borrarLote(lote: Lote) {
        viewModelScope.launch {
            lotesRepository.deleteLote(lote)
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}
