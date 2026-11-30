package com.example.ecodrink.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Un lote de producción. Cada lote es una fila en la tabla "lotes".
 */
@Entity(tableName = "lotes")
data class Lote(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fruta: Fruta,
    val insumo: Double,
    val producido: Double,
    val residuos: Double,
    val fecha: Long = System.currentTimeMillis()
)
