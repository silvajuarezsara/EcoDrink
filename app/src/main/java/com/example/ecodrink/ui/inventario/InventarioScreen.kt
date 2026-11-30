package com.example.ecodrink.ui.inventario

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ecodrink.R
import com.example.ecodrink.data.unDecimal
import com.example.ecodrink.ui.AppViewModelProvider
import com.example.ecodrink.ui.componentes.BarraProgreso
import com.example.ecodrink.ui.componentes.Tarjeta
import com.example.ecodrink.ui.theme.EcoTheme
import com.example.ecodrink.ui.theme.EstiloTarjeta

@Composable
fun InventarioScreen(
    esTableta: Boolean,
    modifier: Modifier = Modifier,
    viewModel: InventarioViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.inventarioUiState.collectAsState()

    if (esTableta) {
        Row(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 48.dp, vertical = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                TituloSeccion(stringResource(R.string.inventario_titulo))
                TarjetaTotal(uiState.total, Modifier.height(320.dp), grande = true)
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                TituloSeccion(stringResource(R.string.frutas_registradas))
                ListaFrutas(uiState)
            }
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 46.dp)
                .padding(top = 64.dp)
        ) {
            TituloSeccion(stringResource(R.string.inventario_titulo))
            TarjetaTotal(uiState.total, Modifier.height(95.dp), grande = false)
            Spacer(modifier = Modifier.height(48.dp))
            TituloSeccion(stringResource(R.string.frutas_registradas))
            ListaFrutas(uiState)
            // Espacio para que el menú de abajo no tape nada
            Spacer(modifier = Modifier.height(130.dp))
        }
    }
}

@Composable
private fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = EcoTheme.colores.titulo,
        modifier = Modifier.padding(start = 14.dp, bottom = 12.dp)
    )
}

@Composable
private fun TarjetaTotal(total: Double, modifier: Modifier = Modifier, grande: Boolean) {
    val estilo = EcoTheme.colores.inventarioTotal
    Tarjeta(
        estilo = estilo,
        forma = RoundedCornerShape(32.dp),
        modifier = modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 32.dp, vertical = if (grande) 40.dp else 12.dp),
            verticalArrangement = Arrangement.spacedBy(if (grande) 48.dp else 0.dp)
        ) {
            Text(
                text = stringResource(R.string.existencias_totales),
                style = if (grande) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.bodyLarge,
                color = estilo.etiqueta
            )
            Text(
                text = "${total.unDecimal()} Kg",
                style = MaterialTheme.typography.headlineLarge,
                color = estilo.valor
            )
        }
    }
}

@Composable
private fun ListaFrutas(uiState: InventarioUiState) {
    val filas = EcoTheme.colores.filasFruta
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        uiState.frutas.forEachIndexed { indice, frutaUsada ->
            FilaFruta(
                frutaUsada = frutaUsada,
                fraccion = if (uiState.total > 0) (frutaUsada.kilos / uiState.total).toFloat() else 0f,
                estilo = filas[indice % filas.size]
            )
        }
    }
}

@Composable
private fun FilaFruta(frutaUsada: FrutaUsada, fraccion: Float, estilo: EstiloTarjeta) {
    Tarjeta(
        estilo = estilo,
        modifier = Modifier
            .fillMaxWidth()
            .height(99.dp)
            .semantics(mergeDescendants = true) {}
    ) {
        Row(
            modifier = Modifier.padding(start = 12.dp, end = 16.dp, top = 10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Image(
                painter = painterResource(frutaUsada.fruta.imagen),
                contentDescription = null,
                modifier = Modifier.size(width = 50.dp, height = 60.dp)
            )
            Column(modifier = Modifier.padding(start = 10.dp)) {
                Text(
                    text = stringResource(frutaUsada.fruta.nombre).uppercase(),
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = estilo.titulo
                )
                Text(
                    text = "${frutaUsada.kilos.unDecimal()} kg",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = estilo.valor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.End
                )
            }
        }
        BarraProgreso(
            fraccion = fraccion,
            colorFondo = estilo.barraFondo,
            colorRelleno = estilo.barraRelleno,
            alto = 8.dp,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 17.dp, bottom = 14.dp)
                .fillMaxWidth(0.73f)
        )
    }
}
