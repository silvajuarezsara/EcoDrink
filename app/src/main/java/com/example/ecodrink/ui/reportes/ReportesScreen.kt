package com.example.ecodrink.ui.reportes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ecodrink.R
import com.example.ecodrink.data.EstadoLote
import com.example.ecodrink.data.Lote
import com.example.ecodrink.data.MERMA_MAXIMA
import com.example.ecodrink.data.estado
import com.example.ecodrink.data.porcentajeMerma
import com.example.ecodrink.data.dosDecimales
import com.example.ecodrink.ui.AppViewModelProvider
import com.example.ecodrink.ui.componentes.BarraProgreso
import com.example.ecodrink.ui.componentes.Tarjeta
import com.example.ecodrink.ui.theme.EcoTheme
import com.example.ecodrink.ui.theme.EstiloTarjeta
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun ReportesScreen(
    esTableta: Boolean,
    modifier: Modifier = Modifier,
    viewModel: ReportesViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.reportesUiState.collectAsState()
    val colores = EcoTheme.colores
    // El lote que el usuario quiere borrar (para preguntarle antes de borrarlo)
    var loteABorrar by remember { mutableStateOf<Lote?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = if (esTableta) 48.dp else 26.dp)
            .padding(top = 40.dp)
    ) {
        Text(
            text = stringResource(R.string.reportes_titulo),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = colores.titulo,
            modifier = Modifier.padding(start = 7.dp, bottom = 16.dp)
        )

        if (esTableta) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(48.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    TarjetaProduccion(uiState)
                    TarjetaMerma(uiState)
                }
                Box(modifier = Modifier.weight(1f)) {
                    TarjetaEstado(uiState)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
            ListaLotes(uiState.lotes, onBorrar = { loteABorrar = it })
            Spacer(modifier = Modifier.height(40.dp))
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(34.dp)) {
                TarjetaProduccion(uiState)
                TarjetaMerma(uiState)
                TarjetaEstado(uiState)
                ListaLotes(uiState.lotes, onBorrar = { loteABorrar = it })
            }
            // Espacio para que el menú de abajo no tape nada
            Spacer(modifier = Modifier.height(130.dp))
        }
    }

    // Ventana para confirmar antes de borrar
    loteABorrar?.let { lote ->
        AlertDialog(
            onDismissRequest = { loteABorrar = null },
            title = { Text(stringResource(R.string.confirmar_borrar_titulo)) },
            text = {
                Text(
                    stringResource(
                        R.string.confirmar_borrar_texto,
                        stringResource(lote.fruta.nombre),
                        formatoFecha(lote.fecha)
                    )
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.borrarLote(lote)
                    loteABorrar = null
                }) {
                    Text(stringResource(R.string.borrar))
                }
            },
            dismissButton = {
                TextButton(onClick = { loteABorrar = null }) {
                    Text(stringResource(R.string.cancelar))
                }
            }
        )
    }
}

private fun formatoFecha(fecha: Long): String =
    SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(fecha))

/** La lista de todos los lotes, cada uno con su botón de borrar. */
@Composable
private fun ListaLotes(lotes: List<Lote>, onBorrar: (Lote) -> Unit) {
    val colores = EcoTheme.colores
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.lista_lotes),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = colores.titulo,
            modifier = Modifier.padding(start = 7.dp)
        )
        if (lotes.isEmpty()) {
            Text(
                text = stringResource(R.string.sin_lotes),
                style = MaterialTheme.typography.bodyLarge,
                color = colores.titulo,
                modifier = Modifier.padding(start = 7.dp)
            )
        }
        lotes.forEachIndexed { indice, lote ->
            FilaLote(lote, colores.filasFruta[indice % colores.filasFruta.size], onBorrar)
        }
    }
}

@Composable
private fun FilaLote(lote: Lote, estilo: EstiloTarjeta, onBorrar: (Lote) -> Unit) {
    val nombre = stringResource(lote.fruta.nombre)
    val estado = when (lote.estado()) {
        EstadoLote.ACEPTABLE -> R.string.estado_aceptable
        EstadoLote.EXCESIVA -> R.string.estado_excesiva
        EstadoLote.INCONSISTENTE -> R.string.estado_inconsistente
    }
    Tarjeta(estilo = estilo, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(start = 12.dp, top = 10.dp, bottom = 10.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(lote.fruta.imagen),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
                    .semantics(mergeDescendants = true) {}
            ) {
                Text(
                    text = nombre.uppercase(),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = estilo.titulo
                )
                Text(
                    text = formatoFecha(lote.fecha),
                    style = MaterialTheme.typography.bodySmall,
                    color = estilo.etiqueta
                )
                Text(
                    text = stringResource(R.string.merma_porcentaje, lote.porcentajeMerma().dosDecimales()) +
                        " · " + stringResource(estado),
                    style = MaterialTheme.typography.bodyMedium,
                    color = estilo.valor
                )
            }
            IconButton(onClick = { onBorrar(lote) }) {
                Icon(
                    painter = painterResource(R.drawable.ic_borrar),
                    contentDescription = stringResource(R.string.borrar_lote, nombre),
                    tint = estilo.valor
                )
            }
        }
    }
}

@Composable
private fun TarjetaProduccion(uiState: ReportesUiState) {
    val estilo = EcoTheme.colores.reporteProduccion
    Tarjeta(
        estilo = estilo,
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.resumen_produccion),
                style = MaterialTheme.typography.titleLarge,
                color = estilo.titulo
            )
            Row {
                DatoReporte(
                    stringResource(R.string.insumo_total), "${uiState.insumoTotal.roundToInt()} kg",
                    estilo, Modifier.weight(1f)
                )
                DatoReporte(
                    stringResource(R.string.produccion), "${uiState.produccionTotal.roundToInt()} kg",
                    estilo, Modifier.weight(1f)
                )
            }
            Row {
                DatoReporte(
                    stringResource(R.string.residuos), "${uiState.residuosTotal.roundToInt()} kg",
                    estilo, Modifier.weight(1f)
                )
                DatoReporte(
                    stringResource(R.string.lotes_registrados), "${uiState.lotesRegistrados}",
                    estilo, Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun DatoReporte(
    etiqueta: String,
    valor: String,
    estilo: EstiloTarjeta,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = etiqueta, style = MaterialTheme.typography.bodyLarge, color = estilo.etiqueta)
        Text(
            text = valor,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = estilo.valor
        )
    }
}

@Composable
private fun TarjetaMerma(uiState: ReportesUiState) {
    val estilo = EcoTheme.colores.reporteMerma
    Tarjeta(
        estilo = estilo,
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text(
                text = stringResource(R.string.merma_promedio),
                style = MaterialTheme.typography.titleLarge,
                color = estilo.titulo
            )
            Text(
                text = "${uiState.mermaPromedio.dosDecimales()} %",
                style = MaterialTheme.typography.headlineLarge,
                color = estilo.valor
            )
            Spacer(modifier = Modifier.height(8.dp))
            // La barra va de 0% a 20%, así el 10% permitido queda a la mitad
            BarraProgreso(
                fraccion = (uiState.mermaPromedio / (MERMA_MAXIMA * 2)).toFloat(),
                colorFondo = estilo.barraFondo,
                colorRelleno = estilo.barraRelleno,
                alto = 9.dp,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = stringResource(R.string.maxima_permitida),
                style = MaterialTheme.typography.labelSmall,
                color = estilo.etiqueta,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun TarjetaEstado(uiState: ReportesUiState) {
    val estilo = EcoTheme.colores.reporteEstado
    Tarjeta(
        estilo = estilo,
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.estado_lotes),
                style = MaterialTheme.typography.titleLarge,
                color = estilo.titulo
            )
            FilaEstado(stringResource(R.string.aceptables), uiState.aceptables, estilo)
            FilaEstado(stringResource(R.string.merma_excesiva_corto), uiState.excesivas, estilo)
            FilaEstado(stringResource(R.string.inconsistencias), uiState.inconsistentes, estilo)
        }
    }
}

@Composable
private fun FilaEstado(etiqueta: String, cantidad: Int, estilo: EstiloTarjeta) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyLarge,
            color = estilo.etiqueta,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "$cantidad",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = estilo.valor
        )
    }
}
