package com.example.ecodrink.data

import android.content.Context

interface AppContainer {
    val lotesRepository: LotesRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val lotesRepository: LotesRepository by lazy {
        OfflineLotesRepository(EcoDrinkDatabase.getDatabase(context).loteDao())
    }
}
