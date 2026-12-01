package com.example.ecodrink.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ecodrink.R
import com.example.ecodrink.ui.componentes.BotonPrincipal
import com.example.ecodrink.ui.theme.Carrot
import com.example.ecodrink.ui.theme.Cream
import com.example.ecodrink.ui.theme.EcoDrinkTheme
import com.example.ecodrink.ui.theme.ForestGreen
import com.example.ecodrink.ui.theme.Rojo

// Usuarios que pueden entrar y el nombre con el que se les saluda
private val USUARIOS = mapOf(
    "blanca" to "Blanca",
    "sara" to "Sara",
    "caro" to "Caro",
    "keyla" to "Keyla",
    "azul" to "Azul",
    "rocio" to "Rocío"
)
private const val CONTRASENA_VALIDA = "eco123"

@Composable
fun LoginScreen(
    onEntrar: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var usuario by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }
    var hayError by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(100.dp))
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
        Spacer(modifier = Modifier.height(40.dp))

        CampoLogin(
            etiqueta = stringResource(R.string.usuario),
            valor = usuario,
            onCambio = {
                usuario = it
                hayError = false
            },
            esContrasena = false
        )
        Spacer(modifier = Modifier.height(24.dp))
        CampoLogin(
            etiqueta = stringResource(R.string.contrasena),
            valor = contrasena,
            onCambio = {
                contrasena = it
                hayError = false
            },
            esContrasena = true
        )

        if (hayError) {
            Text(
                text = stringResource(R.string.error_login),
                style = MaterialTheme.typography.labelLarge,
                color = Rojo,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(80.dp))
        BotonPrincipal(
            texto = stringResource(R.string.iniciar),
            colorFondo = ForestGreen,
            colorTexto = Cream,
            onClick = {
                val nombre = USUARIOS[usuario.trim().lowercase()]
                if (nombre != null && contrasena == CONTRASENA_VALIDA) {
                    onEntrar(nombre)
                } else {
                    hayError = true
                }
            },
            modifier = Modifier.width(189.dp)
        )
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
private fun CampoLogin(
    etiqueta: String,
    valor: String,
    onCambio: (String) -> Unit,
    esContrasena: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.width(300.dp)) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.labelLarge,
            color = Carrot
        )
        BasicTextField(
            value = valor,
            onValueChange = onCambio,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = ForestGreen),
            cursorBrush = SolidColor(ForestGreen),
            visualTransformation = if (esContrasena) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (esContrasena) KeyboardType.Password else KeyboardType.Text,
                imeAction = if (esContrasena) ImeAction.Done else ImeAction.Next
            ),
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = etiqueta },
            decorationBox = { campo ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .background(Cream, RoundedCornerShape(47.dp))
                        .padding(horizontal = 16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    campo()
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    EcoDrinkTheme {
        LoginScreen(onEntrar = {})
    }
}
