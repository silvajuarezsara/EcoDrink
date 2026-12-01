package com.example.ecodrink.ui.bienvenida

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecodrink.R
import com.example.ecodrink.ui.componentes.BotonPrincipal
import com.example.ecodrink.ui.theme.Cream
import com.example.ecodrink.ui.theme.EcoDrinkTheme
import com.example.ecodrink.ui.theme.ForestGreen

@Composable
fun BienvenidaScreen(
    onIniciar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = stringResource(R.string.logo_descripcion),
            modifier = Modifier.size(155.dp)
        )
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            color = Cream
        )
        Spacer(modifier = Modifier.weight(1f))
        BotonPrincipal(
            texto = stringResource(R.string.iniciar),
            colorFondo = ForestGreen,
            colorTexto = Cream,
            onClick = onIniciar,
            modifier = Modifier.width(189.dp)
        )
        Spacer(modifier = Modifier.height(150.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun BienvenidaScreenPreview() {
    EcoDrinkTheme {
        BienvenidaScreen(onIniciar = {})
    }
}
