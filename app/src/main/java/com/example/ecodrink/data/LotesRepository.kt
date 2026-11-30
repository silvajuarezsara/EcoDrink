package com.example.ecodrink.data

import kotlinx.coroutines.flow.Flow

interface LotesRepository {
    fun getAllLotesStream(): Flow<List<Lote>>

    suspend fun insertLote(lote: Lote)

    suspend fun deleteLote(lote: Lote)
}
