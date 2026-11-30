package com.example.ecodrink.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ecodrink.EcoDrinkApplication
import com.example.ecodrink.ui.inicio.InicioViewModel
import com.example.ecodrink.ui.inventario.InventarioViewModel
import com.example.ecodrink.ui.lote.NuevoLoteViewModel
import com.example.ecodrink.ui.reportes.ReportesViewModel

/**
 * Crea los ViewModels de la app y les pasa el repositorio de lotes.
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            InicioViewModel(ecoDrinkApplication().container.lotesRepository)
        }
        initializer {
            NuevoLoteViewModel(ecoDrinkApplication().container.lotesRepository)
        }
        initializer {
            ReportesViewModel(ecoDrinkApplication().container.lotesRepository)
        }
        initializer {
            InventarioViewModel(ecoDrinkApplication().container.lotesRepository)
        }
    }
}

fun CreationExtras.ecoDrinkApplication(): EcoDrinkApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as EcoDrinkApplication)
