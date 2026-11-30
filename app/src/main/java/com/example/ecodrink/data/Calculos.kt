package com.example.ecodrink.data

import java.util.Calendar
import kotlin.math.abs

/** Porcentaje máximo de merma permitido. */
const val MERMA_MAXIMA = 10.0

/**
 * Parte del peso de los residuos que se convierte en composta (50%).
 * El compostaje reduce el peso típicamente entre 40% y 50%
 * (UC ANR, Chapter 3 - The composting process). Es un valor aproximado.
 */
const val FACTOR_COMPOSTA = 0.5

enum class EstadoLote { ACEPTABLE, EXCESIVA, INCONSISTENTE }

/** Merma = residuos ÷ insumo × 100 */
fun Lote.porcentajeMerma(): Double =
    if (insumo > 0) residuos / insumo * 100 else 0.0

/** Un lote es inconsistente si insumo no es igual a producido + residuos. */
fun Lote.esInconsistente(): Boolean = abs(insumo - (producido + residuos)) > 0.01

fun Lote.estado(): EstadoLote = when {
    esInconsistente() -> EstadoLote.INCONSISTENTE
    porcentajeMerma() > MERMA_MAXIMA -> EstadoLote.EXCESIVA
    else -> EstadoLote.ACEPTABLE
}

/** Devuelve true si el lote se registró hoy. */
fun Lote.esDeHoy(): Boolean {
    val hoy = Calendar.getInstance()
    val diaLote = Calendar.getInstance().apply { timeInMillis = fecha }
    return hoy.get(Calendar.YEAR) == diaLote.get(Calendar.YEAR) &&
        hoy.get(Calendar.DAY_OF_YEAR) == diaLote.get(Calendar.DAY_OF_YEAR)
}

/** Da formato a un número con un decimal, por ejemplo 5.0 */
fun Double.unDecimal(): String = String.format(java.util.Locale.US, "%.1f", this)

/** Da formato a un número con dos decimales, por ejemplo 13.16 */
fun Double.dosDecimales(): String = String.format(java.util.Locale.US, "%.2f", this)
