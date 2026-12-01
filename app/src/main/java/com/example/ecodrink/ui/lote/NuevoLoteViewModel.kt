package com.example.ecodrink.ui.lote

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ecodrink.R
import com.example.ecodrink.data.Fruta
import com.example.ecodrink.data.Lote
import com.example.ecodrink.data.LotesRepository

/**
 * Lo que el usuario va escribiendo en "Nuevo lote", los errores de cada campo
 * y el lote que se acaba de guardar (para mostrar la ventana de resultado).
 */
data class NuevoLoteUiState(
    val fruta: Fruta? = null,
    val insumo: String = "",
    val producido: String = "",
    val residuos: String = "",
    val faltaFruta: Boolean = false,
    @StringRes val errorInsumo: Int? = null,
    @StringRes val errorProducido: Int? = null,
    @StringRes val errorResiduos: Int? = null,
    val loteGuardado: Lote? = null
)

class NuevoLoteViewModel(private val lotesRepository: LotesRepository) : ViewModel() {

    var uiState by mutableStateOf(NuevoLoteUiState())
        private set

    fun elegirFruta(fruta: Fruta) {
        uiState = uiState.copy(fruta = fruta, faltaFruta = false)
    }

    fun cambiarInsumo(texto: String) {
        uiState = uiState.copy(insumo = texto, errorInsumo = null)
    }

    fun cambiarProducido(texto: String) {
        uiState = uiState.copy(producido = texto, errorProducido = null)
    }

    fun cambiarResiduos(texto: String) {
        uiState = uiState.copy(residuos = texto, errorResiduos = null)
    }

    /**
     * Revisa los datos y, si están bien, guarda el lote en la base de datos.
     * Regresa el lote guardado, o null si hay algún error.
     */
    suspend fun guardarLote(): Lote? {
        val insumo = convertirNumero(uiState.insumo)
        val producido = convertirNumero(uiState.producido)
        val residuos = convertirNumero(uiState.residuos)

        val errorInsumo = when {
            uiState.insumo.isBlank() -> R.string.error_campo_vacio
            insumo == null -> R.string.error_numero
            insumo <= 0 -> R.string.error_insumo_cero
            else -> null
        }
        val errorProducido = errorDeCampo(uiState.producido, producido)
        val errorResiduos = errorDeCampo(uiState.residuos, residuos)
        val faltaFruta = uiState.fruta == null

        uiState = uiState.copy(
            faltaFruta = faltaFruta,
            errorInsumo = errorInsumo,
            errorProducido = errorProducido,
            errorResiduos = errorResiduos
        )

        if (faltaFruta || errorInsumo != null || errorProducido != null || errorResiduos != null) {
            return null
        }

        val lote = Lote(
            fruta = uiState.fruta!!,
            insumo = insumo!!,
            producido = producido!!,
            residuos = residuos!!
        )
        lotesRepository.insertLote(lote)
        uiState = uiState.copy(loteGuardado = lote)
        return lote
    }

    /** Se llama al picarle OK: limpia el formulario. */
    fun limpiar() {
        uiState = NuevoLoteUiState()
    }

    private fun convertirNumero(texto: String): Double? =
        texto.trim().replace(',', '.').toDoubleOrNull()

    @StringRes
    private fun errorDeCampo(texto: String, numero: Double?): Int? = when {
        texto.isBlank() -> R.string.error_campo_vacio
        numero == null || numero < 0 -> R.string.error_numero
        else -> null
    }
}
