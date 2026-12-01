package com.example.ecodrink.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

/** Los tres temas de EcoDrink. */
enum class EcoTema { CLARO, OSCURO, ALTO_CONTRASTE }

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Cream,
    secondary = Carrot,
    tertiary = Kiwi,
    background = Cream,
    onBackground = ForestGreen,
    surface = Cream,
    onSurface = ForestGreen
)

private val DarkColorScheme = darkColorScheme(
    primary = Sunshine,
    onPrimary = ForestGreen,
    secondary = Carrot,
    tertiary = Kiwi,
    background = ForestGreen,
    onBackground = Cream,
    surface = ForestGreen,
    onSurface = Cream
)

private val HighContrastColorScheme = darkColorScheme(
    primary = Sunshine,
    onPrimary = Negro,
    secondary = Carrot,
    tertiary = Kiwi,
    background = Negro,
    onBackground = Cream,
    surface = Negro,
    onSurface = Cream
)

/** Guarda los colores del tema actual para que cualquier pantalla los pueda leer. */
val LocalEcoColores = staticCompositionLocalOf { ColoresClaro }

/** Atajo para leer los colores: EcoTheme.colores.titulo, etc. */
object EcoTheme {
    val colores: EcoColores
        @Composable get() = LocalEcoColores.current
}

@Composable
fun EcoDrinkTheme(
    tema: EcoTema = EcoTema.CLARO,
    content: @Composable () -> Unit
) {
    val colorScheme = when (tema) {
        EcoTema.CLARO -> LightColorScheme
        EcoTema.OSCURO -> DarkColorScheme
        EcoTema.ALTO_CONTRASTE -> HighContrastColorScheme
    }
    val ecoColores = when (tema) {
        EcoTema.CLARO -> ColoresClaro
        EcoTema.OSCURO -> ColoresOscuro
        EcoTema.ALTO_CONTRASTE -> ColoresAltoContraste
    }

    CompositionLocalProvider(LocalEcoColores provides ecoColores) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
