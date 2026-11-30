package com.example.ecodrink.notificaciones

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.ecodrink.R

private const val CANAL_ID = "alertas_merma"
private const val NOTIFICACION_ID = 1

/** Crea el canal de notificaciones (Android 8 o más nuevo lo pide). */
fun crearCanalDeNotificaciones(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val canal = NotificationChannel(
            CANAL_ID,
            context.getString(R.string.canal_nombre),
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = context.getString(R.string.canal_descripcion)
        }
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(canal)
    }
}

/** Muestra el aviso de merma excesiva. */
fun mostrarNotificacionMermaExcesiva(context: Context, fruta: String, porcentaje: String) {
    // En Android 13 o más nuevo hay que tener permiso para mostrar notificaciones
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
        != PackageManager.PERMISSION_GRANTED
    ) {
        return
    }

    val notificacion = NotificationCompat.Builder(context, CANAL_ID)
        .setSmallIcon(R.drawable.ic_excesiva)
        .setContentTitle(context.getString(R.string.notificacion_titulo))
        .setContentText(context.getString(R.string.notificacion_texto, fruta, porcentaje))
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(NOTIFICACION_ID, notificacion)
}
