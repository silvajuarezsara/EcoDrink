package com.example.ecodrink.ui.lote

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ecodrink.R
import com.example.ecodrink.data.EstadoLote
import com.example.ecodrink.data.Fruta
import com.example.ecodrink.data.Lote
import com.example.ecodrink.data.dosDecimales
import com.example.ecodrink.data.estado
import com.example.ecodrink.data.porcentajeMerma
import com.example.ecodrink.notificaciones.mostrarNotificacionMermaExcesiva
import com.example.ecodrink.ui.AppViewModelProvider
import com.example.ecodrink.ui.componentes.BotonCircular
import com.example.ecodrink.ui.componentes.BotonPrincipal
import com.example.ecodrink.ui.componentes.Tarjeta
import com.example.ecodrink.ui.theme.Carrot
import com.example.ecodrink.ui.theme.Cream
import com.example.ecodrink.ui.theme.EcoTheme
import com.example.ecodrink.ui.theme.EstiloTarjeta
import com.example.ecodrink.ui.theme.Kiwi
import com.example.ecodrink.ui.theme.Rojo
import com.example.ecodrink.ui.theme.degradado
import com.example.ecodrink.ui.theme.degradadoFruta
import kotlinx.coroutines.launch

@Composable
fun NuevoLoteScreen(
    esTableta: Boolean,
    onRegresar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: NuevoLoteViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState = viewModel.uiState
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val colores = EcoTheme.colores

    val onIngresar: () -> Unit = {
        coroutineScope.launch {
            val lote = viewModel.guardarLote()
            if (lote != null && lote.estado() == EstadoLote.EXCESIVA) {
                mostrarNotificacionMermaExcesiva(
                    context = context,
                    fruta = context.getString(lote.fruta.nombre),
                    porcentaje = lote.porcentajeMerma().dosDecimales()
                )
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(top = 24.dp, bottom = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Botón de regresar y título
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 23.dp)
        ) {
            BotonCircular(
                icono = R.drawable.ic_regresar,
                descripcion = stringResource(R.string.regresar),
                colorFondo = colores.regresarFondo,
                colorIcono = colores.regresarIcono,
                onClick = onRegresar,
                tamano = 47.dp,
                modifier = Modifier.align(Alignment.TopStart)
            )
            TituloNuevoLote(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 24.dp)
            )
        }

        if (esTableta) {
            Spacer(modifier = Modifier.height(48.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(36.dp),
                modifier = Modifier.padding(horizontal = 48.dp)
            ) {
                CamposDelLote(uiState, viewModel, Modifier.weight(1f), soloUno = 0)
                CamposDelLote(uiState, viewModel, Modifier.weight(1f), soloUno = 1)
                CamposDelLote(uiState, viewModel, Modifier.weight(1f), soloUno = 2)
            }
            Spacer(modifier = Modifier.height(48.dp))
            SelectorDeFrutas(uiState, viewModel::elegirFruta)
            Spacer(modifier = Modifier.height(48.dp))
        } else {
            Spacer(modifier = Modifier.height(60.dp))
            SelectorDeFrutas(uiState, viewModel::elegirFruta)
            Spacer(modifier = Modifier.height(48.dp))
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.width(301.dp)
            ) {
                CamposDelLote(uiState, viewModel, Modifier.fillMaxWidth(), soloUno = 0)
                CamposDelLote(uiState, viewModel, Modifier.fillMaxWidth(), soloUno = 1)
                CamposDelLote(uiState, viewModel, Modifier.fillMaxWidth(), soloUno = 2)
            }
            Spacer(modifier = Modifier.height(80.dp))
        }

        BotonPrincipal(
            texto = stringResource(R.string.ingresar),
            colorFondo = colores.botonIngresarFondo,
            colorTexto = colores.botonIngresarTexto,
            onClick = onIngresar,
            modifier = Modifier.width(189.dp)
        )
    }

    // Ventana de resultado: aceptable, excesiva o inconsistente
    uiState.loteGuardado?.let { lote ->
        VentanaResultado(
            lote = lote,
            onOk = {
                viewModel.limpiar()
                onRegresar()
            }
        )
    }
}

@Composable
private fun TituloNuevoLote(modifier: Modifier = Modifier) {
    val estilo = EcoTheme.colores.tituloLote
    Tarjeta(
        estilo = estilo,
        contentAlignment = Alignment.Center,
        modifier = modifier
            .width(203.dp)
            .height(73.dp)
    ) {
        Text(
            text = stringResource(R.string.nuevo_lote),
            style = MaterialTheme.typography.headlineMedium,
            color = estilo.titulo
        )
    }
}

/** Las tarjetas de frutas que se deslizan hacia los lados. */
@Composable
private fun SelectorDeFrutas(
    uiState: NuevoLoteUiState,
    onElegir: (Fruta) -> Unit
) {
    val colores = EcoTheme.colores
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 18.dp)
        ) {
            itemsIndexed(Fruta.entries) { indice, fruta ->
                val fondo = if (colores.frutasConDegradado) {
                    degradadoFruta(fruta)
                } else {
                    colores.frutasPlanas[indice % colores.frutasPlanas.size]
                }
                TarjetaFruta(
                    fruta = fruta,
                    estilo = EstiloTarjeta(
                        fondo = fondo,
                        borde = if (uiState.fruta == fruta) colores.frutaSeleccionBorde else null,
                        titulo = Cream, valor = Cream, etiqueta = Cream
                    ),
                    seleccionada = uiState.fruta == fruta,
                    onClick = { onElegir(fruta) }
                )
            }
        }
        if (uiState.faltaFruta) {
            Text(
                text = stringResource(R.string.elige_fruta),
                style = MaterialTheme.typography.labelLarge,
                color = colores.textoError,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun TarjetaFruta(
    fruta: Fruta,
    estilo: EstiloTarjeta,
    seleccionada: Boolean,
    onClick: () -> Unit
) {
    val nombre = stringResource(fruta.nombre)
    val forma = RoundedCornerShape(20.dp)
    Tarjeta(
        estilo = estilo,
        forma = forma,
        modifier = Modifier
            .size(129.dp)
            .selectable(selected = seleccionada, onClick = onClick, role = Role.RadioButton)
            .then(
                // Un borde más grueso para que se note cuál está elegida
                if (seleccionada) Modifier.border(4.dp, estilo.borde ?: Cream, forma) else Modifier
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(fruta.imagen),
                contentDescription = null,
                modifier = Modifier.size(72.dp)
            )
            Text(
                text = nombre.uppercase(),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                ),
                color = estilo.titulo
            )
        }
    }
}

/**
 * Dibuja uno de los tres campos (insumo, producido o residuos)
 * según [soloUno]: 0 = insumo, 1 = producido, 2 = residuos.
 */
@Composable
private fun CamposDelLote(
    uiState: NuevoLoteUiState,
    viewModel: NuevoLoteViewModel,
    modifier: Modifier = Modifier,
    soloUno: Int
) {
    when (soloUno) {
        0 -> CampoCantidad(
            etiqueta = stringResource(R.string.cantidad_insumo),
            valor = uiState.insumo,
            error = uiState.errorInsumo,
            onCambio = viewModel::cambiarInsumo,
            modifier = modifier
        )
        1 -> CampoCantidad(
            etiqueta = stringResource(R.string.cantidad_producida),
            valor = uiState.producido,
            error = uiState.errorProducido,
            onCambio = viewModel::cambiarProducido,
            modifier = modifier
        )
        else -> CampoCantidad(
            etiqueta = stringResource(R.string.total_residuos),
            valor = uiState.residuos,
            error = uiState.errorResiduos,
            onCambio = viewModel::cambiarResiduos,
            modifier = modifier,
            ultimo = true
        )
    }
}

@Composable
private fun CampoCantidad(
    etiqueta: String,
    valor: String,
    error: Int?,
    onCambio: (String) -> Unit,
    modifier: Modifier = Modifier,
    ultimo: Boolean = false
) {
    val colores = EcoTheme.colores
    val kg = stringResource(R.string.kg)
    Column(modifier = modifier) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.titleLarge,
            color = colores.campoEtiqueta,
            modifier = Modifier.padding(start = 6.dp)
        )
        BasicTextField(
            value = valor,
            onValueChange = onCambio,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = colores.campoTexto),
            cursorBrush = SolidColor(colores.campoTexto),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = if (ultimo) ImeAction.Done else ImeAction.Next
            ),
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "$etiqueta, $kg" },
            decorationBox = { campo ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .clip(RoundedCornerShape(34.dp))
                        .background(colores.campoFondo)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) { campo() }
                    Text(
                        text = kg,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        ),
                        color = colores.campoUnidad
                    )
                }
            }
        )
        if (error != null) {
            Text(
                text = stringResource(error),
                style = MaterialTheme.typography.labelLarge,
                color = colores.textoError,
                modifier = Modifier.padding(start = 6.dp, top = 4.dp)
            )
        }
    }
}

/** La ventana que aparece después de guardar el lote. */
@Composable
private fun VentanaResultado(lote: Lote, onOk: () -> Unit) {
    val colores = EcoTheme.colores
    val estado = lote.estado()

    val texto = when (estado) {
        EstadoLote.ACEPTABLE -> R.string.merma_aceptable
        EstadoLote.EXCESIVA -> R.string.merma_excesiva
        EstadoLote.INCONSISTENTE -> R.string.lote_inconsistente
    }
    val icono = if (estado == EstadoLote.ACEPTABLE) R.drawable.ic_aceptable else R.drawable.ic_excesiva
    val fondo = if (estado == EstadoLote.ACEPTABLE) {
        degradado(139.1f, 0.552f to Kiwi, 1.604f to Carrot)
    } else {
        degradado(-16.1f, 0.009f to Rojo, 0.862f to Carrot)
    }

    Dialog(
        onDismissRequest = onOk,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Tarjeta(
                estilo = EstiloTarjeta(fondo = fondo, titulo = Cream, valor = Cream, etiqueta = Cream),
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(328.dp)
                    .semantics(mergeDescendants = true) {}
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = stringResource(texto),
                        style = MaterialTheme.typography.headlineLarge,
                        color = Cream,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Image(
                        painter = painterResource(icono),
                        contentDescription = null,
                        modifier = Modifier.height(if (estado == EstadoLote.ACEPTABLE) 39.dp else 80.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(90.dp))
            BotonPrincipal(
                texto = stringResource(R.string.ok),
                colorFondo = colores.botonOkFondo,
                colorTexto = colores.botonOkTexto,
                onClick = onOk,
                modifier = Modifier.width(139.dp)
            )
        }
    }
}
