package com.example.ecodrink.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.ecodrink.data.Fruta

/**
 * Cómo se pinta una tarjeta: su fondo (degradado o plano), su borde (si tiene)
 * y el color de cada tipo de texto que lleva adentro.
 */
data class EstiloTarjeta(
    val fondo: Brush,
    val borde: Color? = null,
    val titulo: Color,
    val valor: Color,
    val etiqueta: Color,
    val barraFondo: Color = Cream,
    val barraRelleno: Color = ForestGreen
)

/**
 * Todos los colores de la app. Cada tema (claro, oscuro y alto contraste)
 * llena esta misma lista con sus propios colores.
 */
data class EcoColores(
    val fondo: Brush,
    val titulo: Color,
    val saludo: Color,
    val usuarioDestacado: Color,
    val iconoTema: Color,
    val temaRelleno: Boolean,
    val iconoAccesibilidad: Color,
    val botonMasFondo: Color,
    val botonMasIcono: Color,
    val botonMasTexto: Color,
    val barraFondo: Brush,
    val barraIconos: Color,
    val impacto: EstiloTarjeta,
    val resumen: List<EstiloTarjeta>,
    val reporteProduccion: EstiloTarjeta,
    val reporteMerma: EstiloTarjeta,
    val reporteEstado: EstiloTarjeta,
    val inventarioTotal: EstiloTarjeta,
    val filasFruta: List<EstiloTarjeta>,
    val tituloLote: EstiloTarjeta,
    val campoFondo: Color,
    val campoEtiqueta: Color,
    val campoUnidad: Color,
    val campoTexto: Color,
    val textoError: Color,
    val botonIngresarFondo: Color,
    val botonIngresarTexto: Color,
    val botonOkFondo: Color,
    val botonOkTexto: Color,
    val regresarFondo: Color,
    val regresarIcono: Color,
    val frutaSeleccionBorde: Color,
    val frutasConDegradado: Boolean,
    val frutasPlanas: List<Brush>
)

/** Fondo de la bienvenida y el login (es igual en los tres temas). */
val FondoInicioSesion: Brush = degradado(
    180f,
    0f to Color(0xFFE99662),
    0.3f to Color(0xFFF5C766),
    0.6f to Color(0xFFE0B45E),
    1f to Color(0xFFC9BF56)
)

/** El degradado de cada fruta en las tarjetas de "Nuevo lote". */
fun degradadoFruta(fruta: Fruta): Brush = when (fruta) {
    Fruta.PLATANO -> degradado(183.9f, 0.07f to Carrot, 1f to Kiwi)
    Fruta.MANZANA, Fruta.LIMON -> degradado(184.3f, 0.093f to Sunshine, 2.12f to Carrot)
    Fruta.MANGO, Fruta.UVA -> degradado(132.4f, 0.148f to Kiwi, 1.271f to VerdeUva)
    Fruta.SANDIA, Fruta.NARANJA, Fruta.PERA -> degradado(125.2f, 0.033f to VerdeLima, 0.664f to Sunshine)
}

val ColoresClaro = EcoColores(
    fondo = degradado(
        180f,
        0f to Color(0xFFF0C9A6),
        0.33f to Color(0xFFF5E0A7),
        1f to Color(0xFFE6D9A1)
    ),
    titulo = ForestGreen,
    saludo = ForestGreen,
    usuarioDestacado = Carrot,
    iconoTema = ForestGreen,
    temaRelleno = false,
    iconoAccesibilidad = ForestGreen,
    botonMasFondo = ForestGreen,
    botonMasIcono = Kiwi,
    botonMasTexto = ForestGreen,
    barraFondo = degradado(
        179.2f,
        0.052f to Sunshine.copy(alpha = 0.44f),
        1.025f to Kiwi.copy(alpha = 0.44f)
    ),
    barraIconos = ForestGreen,
    impacto = EstiloTarjeta(
        fondo = degradado(128f, 0.204f to Kiwi, 1.299f to Sunshine),
        titulo = ForestGreen, valor = Cream, etiqueta = ForestGreen
    ),
    resumen = listOf(
        EstiloTarjeta(degradado(241.8f, 0.206f to Carrot, 1.162f to Sunshine), titulo = Cream, valor = Cream, etiqueta = Cream),
        EstiloTarjeta(degradado(130.7f, 0.196f to Sunshine, 1.125f to Kiwi), titulo = Cream, valor = Cream, etiqueta = Cream),
        EstiloTarjeta(degradado(168.6f, 0.252f to Kiwi, 1.675f to Carrot), titulo = Cream, valor = Cream, etiqueta = Cream),
        EstiloTarjeta(degradado(240f, 0.042f to Rojo, 0.827f to Carrot), titulo = Cream, valor = Cream, etiqueta = Cream)
    ),
    reporteProduccion = EstiloTarjeta(
        fondo = degradado(-55.7f, 0.138f to Rojo, 0.544f to Carrot),
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    reporteMerma = EstiloTarjeta(
        fondo = degradado(181.4f, 0.093f to Sunshine, 2.12f to Carrot),
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    reporteEstado = EstiloTarjeta(
        fondo = degradado(-66f, 0.178f to Rojo, 0.512f to Carrot),
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    inventarioTotal = EstiloTarjeta(
        fondo = degradado(60f, 0f to Carrot, 1f to Kiwi),
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    filasFruta = listOf(
        EstiloTarjeta(degradado(181.2f, 0.093f to Sunshine, 2.12f to Carrot), titulo = Cream, valor = Cream, etiqueta = Cream),
        EstiloTarjeta(degradado(165.8f, 0.235f to Kiwi, 0.895f to Mostaza), titulo = Cream, valor = Cream, etiqueta = Cream)
    ),
    tituloLote = EstiloTarjeta(
        fondo = degradado(-51.6f, 0.032f to Rojo, 0.522f to Carrot),
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    campoFondo = CampoClaro,
    campoEtiqueta = Carrot,
    campoUnidad = ForestGreen,
    campoTexto = ForestGreen,
    textoError = Rojo,
    botonIngresarFondo = ForestGreen,
    botonIngresarTexto = Cream,
    botonOkFondo = ForestGreen,
    botonOkTexto = Cream,
    regresarFondo = ForestGreen,
    regresarIcono = Kiwi,
    frutaSeleccionBorde = ForestGreen,
    frutasConDegradado = true,
    frutasPlanas = emptyList()
)

val ColoresOscuro = ColoresClaro.copy(
    fondo = degradado(
        160f,
        0f to Color(0xFF2C4E15),
        0.45f to Color(0xFF10371E),
        1f to Color(0xFF5A5A10)
    ),
    titulo = Kiwi,
    saludo = Kiwi,
    usuarioDestacado = Sunshine,
    iconoTema = Sunshine,
    temaRelleno = true,
    iconoAccesibilidad = Sunshine,
    botonMasFondo = Sunshine,
    botonMasIcono = ForestGreen,
    botonMasTexto = Kiwi,
    barraIconos = Sunshine,
    impacto = EstiloTarjeta(
        fondo = degradado(173.3f, 0.223f to Sunshine, 0.894f to ForestGreen),
        titulo = ForestGreen, valor = Cream, etiqueta = Cream,
        barraFondo = Cream, barraRelleno = Kiwi
    ),
    resumen = listOf(
        EstiloTarjeta(degradado(239f, 0.002f to Carrot, 1.001f to Sunshine), titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen),
        EstiloTarjeta(degradado(130.7f, 0.196f to Sunshine, 1.125f to Kiwi), titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen),
        EstiloTarjeta(degradado(168.6f, 0.252f to Kiwi, 1.675f to Carrot), titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen),
        EstiloTarjeta(degradado(240f, 0.042f to Rojo, 0.827f to Carrot), titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen)
    ),
    reporteProduccion = EstiloTarjeta(
        fondo = degradado(164.9f, 0.173f to Kiwi, 0.868f to Carrot),
        titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen
    ),
    reporteMerma = EstiloTarjeta(
        fondo = degradado(174.9f, 0.223f to Sunshine, 0.894f to ForestGreen),
        titulo = ForestGreen, valor = Cream, etiqueta = Cream,
        barraFondo = Cream, barraRelleno = Kiwi
    ),
    reporteEstado = EstiloTarjeta(
        fondo = degradado(182.3f, 0.07f to Carrot, 1f to Kiwi),
        titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen
    ),
    inventarioTotal = EstiloTarjeta(
        fondo = degradado(173.3f, 0.223f to Sunshine, 0.894f to ForestGreen),
        titulo = ForestGreen, valor = Cream, etiqueta = ForestGreen
    ),
    tituloLote = EstiloTarjeta(
        fondo = degradado(158.5f, 0.148f to Kiwi, 1.271f to VerdeUva),
        titulo = ForestGreen, valor = ForestGreen, etiqueta = ForestGreen
    ),
    campoFondo = Kiwi,
    campoEtiqueta = Cream,
    campoUnidad = ForestGreen,
    campoTexto = ForestGreen,
    textoError = Sunshine,
    botonIngresarFondo = Sunshine,
    botonIngresarTexto = Carrot,
    botonOkFondo = Sunshine,
    botonOkTexto = ForestGreen,
    regresarFondo = Sunshine,
    regresarIcono = ForestGreen,
    frutaSeleccionBorde = Sunshine
)

val ColoresAltoContraste = EcoColores(
    fondo = degradado(180f, 0f to Color(0xFF14100D), 1f to Color(0xFF0E120D)),
    titulo = Cream,
    saludo = Cream,
    usuarioDestacado = Kiwi,
    iconoTema = Kiwi,
    temaRelleno = false,
    iconoAccesibilidad = Sunshine,
    botonMasFondo = Carrot,
    botonMasIcono = Cream,
    botonMasTexto = Cream,
    barraFondo = plano(Color(0x70403F3F)),
    barraIconos = Sunshine,
    impacto = EstiloTarjeta(
        fondo = plano(Gris1), borde = Kiwi,
        titulo = Cream, valor = Sunshine, etiqueta = Cream,
        barraFondo = Gris3, barraRelleno = Carrot
    ),
    resumen = listOf(
        EstiloTarjeta(plano(Gris2), Carrot, titulo = Cream, valor = Sunshine, etiqueta = Cream),
        EstiloTarjeta(plano(Negro), Sunshine, titulo = Cream, valor = Kiwi, etiqueta = Cream),
        EstiloTarjeta(plano(Negro), Sunshine, titulo = Cream, valor = Kiwi, etiqueta = Cream),
        EstiloTarjeta(plano(Gris2), Carrot, titulo = Cream, valor = Sunshine, etiqueta = Cream)
    ),
    reporteProduccion = EstiloTarjeta(
        fondo = plano(Gris1), borde = Kiwi,
        titulo = Carrot, valor = Sunshine, etiqueta = Cream
    ),
    reporteMerma = EstiloTarjeta(
        fondo = plano(Gris2), borde = Sunshine,
        titulo = Carrot, valor = Sunshine, etiqueta = Cream,
        barraFondo = Gris3, barraRelleno = Kiwi
    ),
    reporteEstado = EstiloTarjeta(
        fondo = plano(Negro), borde = Kiwi,
        titulo = Carrot, valor = Sunshine, etiqueta = Cream
    ),
    inventarioTotal = EstiloTarjeta(
        fondo = plano(Gris1), borde = Carrot,
        titulo = Cream, valor = Sunshine, etiqueta = Cream
    ),
    filasFruta = listOf(
        EstiloTarjeta(plano(Gris2), titulo = Cream, valor = Sunshine, etiqueta = Cream, barraFondo = Gris3, barraRelleno = Kiwi),
        EstiloTarjeta(plano(Negro), titulo = Cream, valor = Sunshine, etiqueta = Cream, barraFondo = Gris3, barraRelleno = Kiwi)
    ),
    tituloLote = EstiloTarjeta(
        fondo = plano(Negro), borde = Kiwi,
        titulo = Cream, valor = Cream, etiqueta = Cream
    ),
    campoFondo = Gris3,
    campoEtiqueta = Cream,
    campoUnidad = Sunshine,
    campoTexto = Cream,
    textoError = Sunshine,
    botonIngresarFondo = Carrot,
    botonIngresarTexto = Cream,
    botonOkFondo = Sunshine,
    botonOkTexto = ForestGreen,
    regresarFondo = Sunshine,
    regresarIcono = ForestGreen,
    frutaSeleccionBorde = Sunshine,
    frutasConDegradado = false,
    frutasPlanas = listOf(plano(Negro), plano(Gris2))
)
