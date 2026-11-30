package com.example.ecodrink.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Lote::class], version = 1, exportSchema = false)
abstract class EcoDrinkDatabase : RoomDatabase() {

    abstract fun loteDao(): LoteDao

    companion object {
        @Volatile
        private var Instance: EcoDrinkDatabase? = null

        fun getDatabase(context: Context): EcoDrinkDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, EcoDrinkDatabase::class.java, "ecodrink_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
