package com.example.ecodrink.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LoteDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(lote: Lote)

    @Delete
    suspend fun delete(lote: Lote)

    @Query("SELECT * FROM lotes ORDER BY fecha DESC")
    fun getAllLotes(): Flow<List<Lote>>
}
