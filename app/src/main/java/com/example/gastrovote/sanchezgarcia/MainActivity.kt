package com.example.gastrovote.sanchezgarcia

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gastrovote.sanchezgarcia.ui.GastroPrimaryButton
import com.example.gastrovote.sanchezgarcia.ui.GastroScaffold
import com.example.gastrovote.sanchezgarcia.ui.SectionTitle
import com.example.gastrovote.sanchezgarcia.ui.readNetworkStatus
import com.example.gastrovote.sanchezgarcia.ui.theme.GastroVoteTheme

class MainActivity : ComponentActivity() {
    private val viewModel: GastroVoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastroVoteTheme {
                HomeScreen(viewModel) {
                    startActivity(Intent(this, RutaActivity::class.java))
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    viewModel: GastroVoteViewModel,
    openRoute: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val count by viewModel.reviewedBarCount.collectAsState(initial = 0)
    val userName = remember(viewModel) { viewModel.userName() }
    val network = remember(context) { readNetworkStatus(context) }
    GastroScaffold(title = stringResource(R.string.title_home)) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.banner_tapas),
                contentDescription = stringResource(R.string.banner_descripcion),
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
            SectionTitle(
                if (userName.isBlank()) stringResource(R.string.greeting)
                else stringResource(R.string.greeting_named, userName)
            )
            Text(
                text = stringResource(R.string.subtitulo),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                pluralStringResource(R.plurals.progreso_ruta, count, count, 8),
                style = MaterialTheme.typography.titleMedium
            )
            LinearProgressIndicator(
                progress = { count / 8f },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = stringResource(network.labelResource),
                color = if (network.connected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
            GastroPrimaryButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.button_view_route),
                onClick = openRoute
            )
        }
    }
}
