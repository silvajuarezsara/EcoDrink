package com.example.ecodrink.ui.componentes

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ecodrink.ui.theme.EstiloTarjeta

/**
 * Tarjeta con el fondo (degradado o plano) y el borde que diga el tema.
 */
@Composable
fun Tarjeta(
    estilo: EstiloTarjeta,
    modifier: Modifier = Modifier,
    forma: Shape = RoundedCornerShape(16.dp),
    contentAlignment: Alignment = Alignment.TopStart,
    content: @Composable BoxScope.() -> Unit
) {
    var modificador = modifier
        .clip(forma)
        .background(estilo.fondo, forma)
    if (estilo.borde != null) {
        modificador = modificador.border(2.dp, estilo.borde, forma)
    }
    Box(modifier = modificador, contentAlignment = contentAlignment, content = content)
}

/**
 * Barra de progreso redondeada. [fraccion] va de 0 a 1.
 */
@Composable
fun BarraProgreso(
    fraccion: Float,
    colorFondo: Color,
    colorRelleno: Color,
    modifier: Modifier = Modifier,
    alto: Dp = 11.dp
) {
    Box(
        modifier = modifier
            .height(alto)
            .clip(RoundedCornerShape(16.dp))
            .background(colorFondo)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(fraccion.coerceIn(0f, 1f))
                .clip(RoundedCornerShape(16.dp))
                .background(colorRelleno)
        )
    }
}

/**
 * Botón grande en forma de píldora (INICIAR, INGRESAR, OK).
 */
@Composable
fun BotonPrincipal(
    texto: String,
    colorFondo: Color,
    colorTexto: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(64.dp)
            .shadow(4.dp, RoundedCornerShape(44.dp)),
        shape = RoundedCornerShape(44.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFondo,
            contentColor = colorTexto
        )
    ) {
        Text(text = texto, style = MaterialTheme.typography.headlineMedium)
    }
}

/**
 * Botón redondo con un ícono adentro (regresar, añadir producción).
 */
@Composable
fun BotonCircular(
    @DrawableRes icono: Int,
    descripcion: String,
    colorFondo: Color,
    colorIcono: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tamano: Dp = 48.dp
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(tamano)
            .background(colorFondo, CircleShape)
    ) {
        Icon(
            painter = painterResource(icono),
            contentDescription = descripcion,
            tint = colorIcono,
            modifier = Modifier.size(tamano)
        )
    }
}
