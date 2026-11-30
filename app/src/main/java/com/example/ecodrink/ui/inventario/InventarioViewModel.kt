package com.example.ecodrink.ui.inventario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecodrink.data.Fruta
import com.example.ecodrink.data.LotesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** Cuántos kg de una fruta se han usado. */
data class FrutaUsada(val fruta: Fruta, val kilos: Double)

/**
 * Lo que muestra Inventario: los kg de insumo usados en total y por fruta.
 */
data class InventarioUiState(
    val total: Double = 0.0,
    val frutas: List<FrutaUsada> = Fruta.entries.map { FrutaUsada(it, 0.0) }
)

class InventarioViewModel(lotesRepository: LotesRepository) : ViewModel() {

    val inventarioUiState: StateFlow<InventarioUiState> =
        lotesRepository.getAllLotesStream()
            .map { lotes ->
                InventarioUiState(
                    total = lotes.sumOf { it.insumo },
                    frutas = Fruta.entries.map { fruta ->
                        FrutaUsada(
                            fruta = fruta,
                            kilos = lotes.filter { it.fruta == fruta }.sumOf { it.insumo }
                        )
                    }
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = InventarioUiState()
            )

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}
