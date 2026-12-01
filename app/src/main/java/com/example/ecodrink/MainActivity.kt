package com.example.ecodrink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.ecodrink.ui.EcoDrinkApp
import com.example.ecodrink.ui.theme.EcoDrinkTheme
import com.example.ecodrink.ui.theme.EcoTema

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // El tema elegido se guarda aunque se gire la pantalla
            var tema by rememberSaveable { mutableStateOf(EcoTema.CLARO) }
            // Saber si es celular o tablet
            val windowSize = calculateWindowSizeClass(this)

            EcoDrinkTheme(tema = tema) {
                EcoDrinkApp(
                    windowSize = windowSize.widthSizeClass,
                    tema = tema,
                    onCambiarTema = { tema = it }
                )
            }
        }
    }
}
