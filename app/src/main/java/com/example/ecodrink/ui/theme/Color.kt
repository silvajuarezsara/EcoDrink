package com.example.ecodrink.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.LinearGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.lerp
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

// Paleta de la Guía EcoDrink (Figma)
val Cream = Color(0xFFF4E8CA)
val ForestGreen = Color(0xFF18522C)
val Kiwi = Color(0xFF9ABD04)
val Sunshine = Color(0xFFFFC929)
val Carrot = Color(0xFFF76116)
val Rojo = Color(0xFFD22519)

// Colores de apoyo
val VerdeLima = Color(0xFF9DF716)
val VerdeUva = Color(0xFF389558)
val Mostaza = Color(0xFFE6C907)
val CampoClaro = Color(0xFFF3ECDB)
val Gris1 = Color(0xFF181818)
val Gris2 = Color(0xFF282828)
val Gris3 = Color(0xFF464646)
val Negro = Color(0xFF000000)

/** Un color sólido, para usarlo donde se espera un degradado. */
fun plano(color: Color): Brush = SolidColor(color)

/**
 * Crea un degradado igual a los de Figma.
 * [angulo] es el ángulo del degradado (0 = hacia arriba, 90 = hacia la derecha)
 * y cada parada es (posición, color). Las posiciones pueden pasar de 0 a 1,
 * por ejemplo 2.12 si en Figma dice 212%.
 */
fun degradado(angulo: Float, vararg paradas: Pair<Float, Color>): Brush = object : ShaderBrush() {
    override fun createShader(size: Size): Shader {
        val radianes = Math.toRadians(angulo.toDouble())
        val dx = sin(radianes).toFloat()
        val dy = -cos(radianes).toFloat()
        val largo = abs(size.width * dx) + abs(size.height * dy)
        val centro = Offset(size.width / 2, size.height / 2)
        val mitad = Offset(dx * largo / 2, dy * largo / 2)

        val (colores, posiciones) = ajustarParadas(paradas.toList())
        return LinearGradientShader(centro - mitad, centro + mitad, colores, posiciones)
    }
}

/** Recorta las paradas para que queden entre 0 y 1, como lo pide Android. */
private fun ajustarParadas(paradas: List<Pair<Float, Color>>): Pair<List<Color>, List<Float>> {
    fun colorEn(posicion: Float): Color {
        if (posicion <= paradas.first().first) return paradas.first().second
        if (posicion >= paradas.last().first) return paradas.last().second
        val i = paradas.indexOfFirst { it.first >= posicion }
        val (p0, c0) = paradas[i - 1]
        val (p1, c1) = paradas[i]
        return lerp(c0, c1, (posicion - p0) / (p1 - p0))
    }

    val colores = mutableListOf(colorEn(0f))
    val posiciones = mutableListOf(0f)
    paradas.filter { it.first > 0f && it.first < 1f }.forEach {
        colores.add(it.second)
        posiciones.add(it.first)
    }
    colores.add(colorEn(1f))
    posiciones.add(1f)
    return colores to posiciones
}
