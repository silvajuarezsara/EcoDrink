package com.example.ecodrink.ui

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ecodrink.R
import com.example.ecodrink.ui.navigation.EcoDrinkNavHost
import com.example.ecodrink.ui.navigation.Pantalla
import com.example.ecodrink.ui.theme.EcoTema
import com.example.ecodrink.ui.theme.EcoTheme
import com.example.ecodrink.ui.theme.FondoInicioSesion

/** Las tres opciones del menú de abajo (o del lado, en tablet). */
private enum class OpcionMenu(val pantalla: Pantalla, @StringRes val texto: Int, @DrawableRes val icono: Int) {
    REPORTES(Pantalla.Reportes, R.string.reportes, R.drawable.ic_reportes),
    INICIO(Pantalla.Inicio, R.string.inicio, R.drawable.ic_inicio),
    INVENTARIO(Pantalla.Inventario, R.string.inventario, R.drawable.ic_inventario)
}

/**
 * El "esqueleto" de la app: el fondo, la navegación y el menú.
 */
@Composable
fun EcoDrinkApp(
    windowSize: WindowWidthSizeClass,
    tema: EcoTema,
    onCambiarTema: (EcoTema) -> Unit,
    navController: NavHostController = rememberNavController()
) {
    PedirPermisoNotificaciones()

    val esTableta = windowSize == WindowWidthSizeClass.Expanded
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route
    val conMenu = OpcionMenu.entries.any { it.pantalla.name == rutaActual }
    val esInicioSesion = rutaActual == Pantalla.Bienvenida.name || rutaActual == Pantalla.Login.name

    val fondo = if (esInicioSesion) FondoInicioSesion else EcoTheme.colores.fondo

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            if (esTableta && conMenu) {
                MenuLateral(
                    rutaActual = rutaActual,
                    onElegir = { irA(navController, it) },
                    modifier = Modifier
                        .safeDrawingPadding()
                        .padding(start = 36.dp, top = 24.dp, bottom = 24.dp)
                )
            }
            EcoDrinkNavHost(
                navController = navController,
                esTableta = esTableta,
                tema = tema,
                onCambiarTema = onCambiarTema,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            )
        }

        if (!esTableta && conMenu) {
            MenuInferior(
                rutaActual = rutaActual,
                onElegir = { irA(navController, it) },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp, start = 45.dp, end = 45.dp)
            )
        }
    }
}

private fun irA(navController: NavHostController, pantalla: Pantalla) {
    navController.navigate(pantalla.name) {
        popUpTo(Pantalla.Inicio.name)
        launchSingleTop = true
    }
}

/** En Android 13 o más nuevo, pide permiso para mostrar notificaciones. */
@Composable
private fun PedirPermisoNotificaciones() {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}

/** Menú de abajo para celular. */
@Composable
private fun MenuInferior(
    rutaActual: String?,
    onElegir: (Pantalla) -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(48.dp)
    Row(
        modifier = modifier
            .widthIn(max = 350.dp)
            .height(64.dp)
            .clip(forma)
            .background(EcoTheme.colores.barraFondo, forma)
            .padding(horizontal = 40.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OpcionMenu.entries.forEach { opcion ->
            BotonMenu(opcion, rutaActual == opcion.pantalla.name) { onElegir(opcion.pantalla) }
        }
    }
}

/** Menú del lado izquierdo para tablet. */
@Composable
private fun MenuLateral(
    rutaActual: String?,
    onElegir: (Pantalla) -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(48.dp)
    Column(
        modifier = modifier
            .width(82.dp)
            .fillMaxHeight()
            .clip(forma)
            .background(EcoTheme.colores.barraFondo, forma),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OpcionMenu.entries.forEach { opcion ->
            BotonMenu(opcion, rutaActual == opcion.pantalla.name) { onElegir(opcion.pantalla) }
        }
    }
}

@Composable
private fun BotonMenu(opcion: OpcionMenu, seleccionado: Boolean, onClick: () -> Unit) {
    val color = EcoTheme.colores.barraIconos
    Column(
        modifier = Modifier
            .selectable(selected = seleccionado, onClick = onClick, role = Role.Tab)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(opcion.icono),
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = stringResource(opcion.texto),
            style = MaterialTheme.typography.bodySmall,
            color = color
        )
    }
}
