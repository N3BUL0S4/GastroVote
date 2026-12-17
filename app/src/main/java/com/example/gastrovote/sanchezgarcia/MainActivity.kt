package com.example.gastrovote.sanchezgarcia

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import com.example.gastrovote.sanchezgarcia.ui.theme.GastroVoteTheme
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.gastrovote.sanchezgarcia.ui.theme.GastroRojo


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaValoracion(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@SuppressLint("LocalContextGetResourceValueCall")
@Composable
fun PantallaValoracion(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var bar by remember { mutableStateOf("") }
    var tapa by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var meGusta by remember { mutableStateOf(false) }
    var estudiante by remember { mutableStateOf(false) }
    var resumen by remember { mutableStateOf(context.getString(R.string.resumen_inicial)) }
    val bares = stringArrayResource(R.array.bares)
    val tapas = stringArrayResource(R.array.tapas)
    val descripcion = stringArrayResource(R.array.descripcion)
    val precios = stringArrayResource(R.array.precios)
    val nota = stringArrayResource(R.array.nota)
    var indice by remember { mutableStateOf(0) }
    val favoritas = remember { List(bares.size) { false }.toMutableStateList() }


    Column(modifier) {
        Image(
            painter = painterResource(R.drawable.banner_tapas),
            contentDescription = stringResource(R.string.banner_descripcion),
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text(
                text = stringResource(R.string.titulo),
                style = MaterialTheme.typography.headlineMedium,
                color = GastroRojo
            )
            Text(text = stringResource(R.string.subtitulo))
            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalButton(onClick = { indice = (indice - 1 + bares.size) % bares.size }) {
                    Text(stringResource(R.string.flecha_anterior))
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(bares[indice])
                    Text(stringResource(R.string.posicion, indice + 1, bares.size))
                }
                FilledTonalButton(onClick = { indice = (indice + 1) % bares.size }) {
                    Text(stringResource(R.string.flecha_sigiente))
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(tapas[indice], style = MaterialTheme.typography.titleMedium)
                        Text(descripcion[indice])
                    }
                    IconToggleButton(
                        checked = favoritas[indice], onCheckedChange = { favoritas[indice] = it }) {
                        Icon(
                            imageVector = if (favoritas[indice]) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(R.string.me_gusta)
                        )
                    }
                }
                Row(modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Text(precios[indice]+" €")
                }
            }
            /**OutlinedTextField(
            value = bar,
            onValueChange = { bar = it },
            label = { Text(stringResource(R.string.etiqueta_bar)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words
            )
            )
            OutlinedTextField(
            value = tapa,
            onValueChange = { tapa = it },
            label = { Text(stringResource(R.string.etiqueta_tapa)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text(stringResource(R.string.etiqueta_precio)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal
            )
            )**/
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.me_gusta))
                Spacer(Modifier.width(8.dp))
                Switch(
                    checked = meGusta, onCheckedChange = {
                        meGusta = it
                    })
                Spacer(Modifier.width(8.dp))
                Text(if (meGusta) stringResource(R.string.te_gusta) else stringResource(R.string.pregunta_gustado))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = estudiante, onCheckedChange = {
                        estudiante = it
                        if (it) Toast.makeText(
                            context, context.getString(R.string.toast_carnet), Toast.LENGTH_LONG
                        ).show()
                    })
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.descuento_estudiante))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(onClick = {
                    bar = ""
                    tapa = ""
                    precio = ""
                    meGusta = false
                    estudiante = false
                    resumen = context.getString(R.string.resumen_inicial)
                    Toast.makeText(
                        context, context.getString(R.string.toast_limpio), Toast.LENGTH_LONG
                    ).show()
                }, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.boton_limpiar))
                }
                Button(
                    onClick = {
                        val importe = precio.replace(',', '.').toDoubleOrNull()

                        if (bar.isBlank() || tapa.isBlank()) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.toast_bar_tapa),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (importe == null || importe <= 0) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.toast_precio_invalido),
                                Toast.LENGTH_LONG
                            ).show()
                        } else {
                            val descuento = if (estudiante) importe * 0.1 else 0.0
                            val preciof = importe - descuento
                            resumen = context.getString(
                                R.string.resumen_formato,
                                tapa,
                                bar,
                                String.format("%.2f", importe),
                                if (estudiante) context.getString(
                                    R.string.linea_descuento, String.format("%.2f", descuento)
                                )
                                else context.getString(R.string.linea_sin_descuento),
                                String.format("%.2f", preciof),
                                if (meGusta) context.getString(R.string.si)
                                else context.getString(R.string.no)

                            )
                            Toast.makeText(
                                context,
                                context.getString(R.string.toast_calculado),
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = GastroRojo)
                ) {
                    Text(stringResource(R.string.boton_calcular))
                }
            }
            Text(resumen)
        }
    }
}
