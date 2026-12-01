package com.example.ecodrink.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ecodrink.ui.bienvenida.BienvenidaScreen
import com.example.ecodrink.ui.inicio.InicioScreen
import com.example.ecodrink.ui.inventario.InventarioScreen
import com.example.ecodrink.ui.login.LoginScreen
import com.example.ecodrink.ui.lote.NuevoLoteScreen
import com.example.ecodrink.ui.reportes.ReportesScreen
import com.example.ecodrink.ui.theme.EcoTema

/** Todas las pantallas de la app. */
enum class Pantalla {
    Bienvenida,
    Login,
    Inicio,
    Reportes,
    Inventario,
    NuevoLote
}

/**
 * El mapa de la app: qué pantalla lleva a cuál.
 */
@Composable
fun EcoDrinkNavHost(
    navController: NavHostController,
    esTableta: Boolean,
    tema: EcoTema,
    onCambiarTema: (EcoTema) -> Unit,
    modifier: Modifier = Modifier
) {
    // Nombre de quien inició sesión, para saludarla en Inicio
    var nombreUsuario by rememberSaveable { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Pantalla.Bienvenida.name,
        modifier = modifier
    ) {
        composable(route = Pantalla.Bienvenida.name) {
            BienvenidaScreen(onIniciar = { navController.navigate(Pantalla.Login.name) })
        }
        composable(route = Pantalla.Login.name) {
            LoginScreen(
                onEntrar = { nombre ->
                    nombreUsuario = nombre
                    navController.navigate(Pantalla.Inicio.name) {
                        // Al entrar ya no se puede regresar al login con el botón de atrás
                        popUpTo(Pantalla.Bienvenida.name) { inclusive = true }
                    }
                }
            )
        }
        composable(route = Pantalla.Inicio.name) {
            InicioScreen(
                nombreUsuario = nombreUsuario,
                esTableta = esTableta,
                tema = tema,
                onCambiarTema = onCambiarTema,
                onAnadirProduccion = { navController.navigate(Pantalla.NuevoLote.name) }
            )
        }
        composable(route = Pantalla.Reportes.name) {
            ReportesScreen(esTableta = esTableta)
        }
        composable(route = Pantalla.Inventario.name) {
            InventarioScreen(esTableta = esTableta)
        }
        composable(route = Pantalla.NuevoLote.name) {
            NuevoLoteScreen(
                esTableta = esTableta,
                onRegresar = { navController.navigateUp() }
            )
        }
    }
}
