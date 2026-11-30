package com.example.ecodrink.data

import kotlinx.coroutines.flow.Flow

class OfflineLotesRepository(private val loteDao: LoteDao) : LotesRepository {
    override fun getAllLotesStream(): Flow<List<Lote>> = loteDao.getAllLotes()

    override suspend fun insertLote(lote: Lote) = loteDao.insert(lote)

    override suspend fun deleteLote(lote: Lote) = loteDao.delete(lote)
}
