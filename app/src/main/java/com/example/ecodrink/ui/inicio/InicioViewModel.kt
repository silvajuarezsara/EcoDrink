package com.example.ecodrink.ui.inicio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecodrink.data.LotesRepository
import com.example.ecodrink.data.esDeHoy
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** Meta diaria de residuos aprovechados, en kg. */
const val META_DIARIA_KG = 10.0

/**
 * Lo que muestra la pantalla de Inicio: los totales de HOY.
 */
data class InicioUiState(
    val insumoHoy: Double = 0.0,
    val producidoHoy: Double = 0.0,
    val residuosHoy: Double = 0.0
)

class InicioViewModel(lotesRepository: LotesRepository) : ViewModel() {

    val inicioUiState: StateFlow<InicioUiState> =
        lotesRepository.getAllLotesStream()
            .map { lotes ->
                val deHoy = lotes.filter { it.esDeHoy() }
                InicioUiState(
                    insumoHoy = deHoy.sumOf { it.insumo },
                    producidoHoy = deHoy.sumOf { it.producido },
                    residuosHoy = deHoy.sumOf { it.residuos }
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = InicioUiState()
            )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}
