package com.example.ecodrink.ui.inicio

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ecodrink.R
import com.example.ecodrink.data.FACTOR_COMPOSTA
import com.example.ecodrink.data.unDecimal
import com.example.ecodrink.ui.AppViewModelProvider
import com.example.ecodrink.ui.componentes.BarraProgreso
import com.example.ecodrink.ui.componentes.BotonCircular
import com.example.ecodrink.ui.componentes.BotonPrincipal
import com.example.ecodrink.ui.componentes.Tarjeta
import com.example.ecodrink.ui.theme.EcoTema
import com.example.ecodrink.ui.theme.EcoTheme
import com.example.ecodrink.ui.theme.EstiloTarjeta

@Composable
fun InicioScreen(
    nombreUsuario: String,
    esTableta: Boolean,
    tema: EcoTema,
    onCambiarTema: (EcoTema) -> Unit,
    onAnadirProduccion: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: InicioViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.inicioUiState.collectAsState()

    // Botón de tema: cambia entre claro y oscuro
    val onBotonTema = {
        onCambiarTema(if (tema == EcoTema.CLARO) EcoTema.OSCURO else EcoTema.CLARO)
    }
    // Botón de accesibilidad: prende o apaga el alto contraste
    val onBotonAccesibilidad = {
        onCambiarTema(if (tema == EcoTema.ALTO_CONTRASTE) EcoTema.CLARO else EcoTema.ALTO_CONTRASTE)
    }

    if (esTableta) {
        InicioTableta(uiState, nombreUsuario, onBotonTema, onBotonAccesibilidad, onAnadirProduccion, modifier)
    } else {
        InicioCelular(uiState, nombreUsuario, onBotonTema, onBotonAccesibilidad, onAnadirProduccion, modifier)
    }
}

@Composable
private fun InicioCelular(
    uiState: InicioUiState,
    nombreUsuario: String,
    onBotonTema: () -> Unit,
    onBotonAccesibilidad: () -> Unit,
    onAnadirProduccion: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 45.dp)
    ) {
        BotonesTema(onBotonTema, onBotonAccesibilidad, Modifier.padding(top = 24.dp))
        Spacer(modifier = Modifier.height(24.dp))
        Saludo(nombreUsuario)
        Spacer(modifier = Modifier.height(20.dp))
        TarjetaImpacto(
            residuosHoy = uiState.residuosHoy,
            modifier = Modifier
                .fillMaxWidth()
                .height(154.dp)
        )
        Spacer(modifier = Modifier.height(19.dp))
        ResumenDelDia(uiState, alturaTarjeta = 122.dp)
        Spacer(modifier = Modifier.height(40.dp))
        BotonAnadir(onAnadirProduccion, Modifier.align(Alignment.CenterHorizontally))
        // Espacio para que el menú de abajo no tape nada
        Spacer(modifier = Modifier.height(120.dp))
    }
}

@Composable
private fun InicioTableta(
    uiState: InicioUiState,
    nombreUsuario: String,
    onBotonTema: () -> Unit,
    onBotonAccesibilidad: () -> Unit,
    onAnadirProduccion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colores = EcoTheme.colores
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 48.dp, vertical = 24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Saludo(nombreUsuario, modifier = Modifier.weight(1f))
            BotonesTema(onBotonTema, onBotonAccesibilidad)
        }
        Spacer(modifier = Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(72.dp)) {
            TarjetaImpacto(
                residuosHoy = uiState.residuosHoy,
                modifier = Modifier
                    .weight(1f)
                    .height(430.dp)
            )
            Box(modifier = Modifier.weight(1f)) {
                ResumenDelDia(uiState, alturaTarjeta = 185.dp)
            }
        }
        Spacer(modifier = Modifier.height(56.dp))
        BotonPrincipal(
            texto = stringResource(R.string.anadir_produccion),
            colorFondo = colores.botonMasFondo,
            colorTexto = colores.botonMasIcono,
            onClick = onAnadirProduccion,
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun BotonesTema(
    onBotonTema: () -> Unit,
    onBotonAccesibilidad: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colores = EcoTheme.colores
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(onClick = onBotonTema) {
            Icon(
                painter = painterResource(
                    if (colores.temaRelleno) R.drawable.ic_tema_relleno else R.drawable.ic_tema
                ),
                contentDescription = stringResource(R.string.cambiar_tema),
                tint = if (colores.temaRelleno) Color.Unspecified else colores.iconoTema,
                modifier = Modifier.size(30.dp)
            )
        }
        IconButton(onClick = onBotonAccesibilidad) {
            Icon(
                painter = painterResource(R.drawable.ic_accesibilidad),
                contentDescription = stringResource(R.string.alto_contraste),
                tint = colores.iconoAccesibilidad,
                modifier = Modifier.size(35.dp)
            )
        }
    }
}

@Composable
private fun Saludo(nombre: String, modifier: Modifier = Modifier) {
    val colores = EcoTheme.colores
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(fontStyle = FontStyle.Italic, color = colores.saludo)) {
                append(stringResource(R.string.hola_de_nuevo))
                append(" ")
            }
            withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = colores.usuarioDestacado)) {
                append(nombre)
            }
            withStyle(SpanStyle(fontStyle = FontStyle.Italic, color = colores.saludo)) {
                append("!")
            }
        },
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Normal),
        modifier = modifier
    )
}

@Composable
private fun TarjetaImpacto(residuosHoy: Double, modifier: Modifier = Modifier) {
    val estilo = EcoTheme.colores.impacto
    Tarjeta(
        estilo = estilo,
        forma = RoundedCornerShape(32.dp),
        modifier = modifier.semantics(mergeDescendants = true) {}
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.residuos_de_hoy),
                style = MaterialTheme.typography.bodyLarge,
                color = estilo.titulo
            )
            Text(
                text = "${residuosHoy.unDecimal()} Kg",
                style = MaterialTheme.typography.headlineLarge,
                color = estilo.valor,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Column(modifier = Modifier.padding(horizontal = 9.dp)) {
                Text(
                    text = stringResource(R.string.limite_recomendado),
                    style = MaterialTheme.typography.bodySmall,
                    color = estilo.etiqueta
                )
                BarraProgreso(
                    fraccion = (residuosHoy / META_DIARIA_KG).toFloat(),
                    colorFondo = estilo.barraFondo,
                    colorRelleno = estilo.barraRelleno,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = stringResource(R.string.ideal_menos_10),
                    style = MaterialTheme.typography.labelSmall,
                    color = estilo.etiqueta,
                    modifier = Modifier.padding(start = 6.dp, top = 2.dp)
                )
            }
        }
    }
}

@Composable
private fun ResumenDelDia(
    uiState: InicioUiState,
    alturaTarjeta: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    val colores = EcoTheme.colores
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.resumen_del_dia),
            style = MaterialTheme.typography.titleLarge,
            color = colores.titulo
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TarjetaResumen(
                "${uiState.insumoHoy.unDecimal()}Kg", stringResource(R.string.inventario),
                colores.resumen[0], Modifier.weight(1f).height(alturaTarjeta)
            )
            TarjetaResumen(
                "${uiState.producidoHoy.unDecimal()}Lt", stringResource(R.string.inventario),
                colores.resumen[1], Modifier.weight(1f).height(alturaTarjeta)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TarjetaResumen(
                "${uiState.residuosHoy.unDecimal()}Kg", stringResource(R.string.merma),
                colores.resumen[2], Modifier.weight(1f).height(alturaTarjeta)
            )
            TarjetaResumen(
                "${(uiState.residuosHoy * FACTOR_COMPOSTA).unDecimal()}Kg", stringResource(R.string.composta_estimada),
                colores.resumen[3], Modifier.weight(1f).height(alturaTarjeta)
            )
        }
    }
}

@Composable
private fun TarjetaResumen(
    valor: String,
    etiqueta: String,
    estilo: EstiloTarjeta,
    modifier: Modifier = Modifier
) {
    Tarjeta(
        estilo = estilo,
        contentAlignment = Alignment.Center,
        modifier = modifier.semantics(mergeDescendants = true) {}
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = valor, style = MaterialTheme.typography.headlineMedium, color = estilo.valor)
            Text(
                text = etiqueta,
                style = MaterialTheme.typography.bodyMedium,
                color = estilo.etiqueta,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun BotonAnadir(onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colores = EcoTheme.colores
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        BotonCircular(
            icono = R.drawable.ic_mas,
            descripcion = stringResource(R.string.anadir_produccion),
            colorFondo = colores.botonMasFondo,
            colorIcono = colores.botonMasIcono,
            onClick = onClick
        )
        Text(
            text = stringResource(R.string.anadir_produccion),
            style = MaterialTheme.typography.bodySmall,
            color = colores.botonMasTexto,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
