package com.example.ecodrink

import android.app.Application
import com.example.ecodrink.data.AppContainer
import com.example.ecodrink.data.AppDataContainer
import com.example.ecodrink.notificaciones.crearCanalDeNotificaciones

class EcoDrinkApplication : Application() {

// Es lo primero que se abre al iniciar la app
    // Prepara la base de datos donde se guardan los lotes
    // y los avisos de "merma excesiva"

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
        crearCanalDeNotificaciones(this)
    }
}
