package com.lopez.sofia.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lopez.sofia.estados.AssetProfileScreenState
import com.lopez.sofia.model.AssetsProfile
import com.lopez.sofia.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilAssetsScreen(
    state: AssetProfileScreenState,
    onNavigateBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.asset?.name ?: "Perfil del asset") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                state.isLoading -> {
                    LoadingScreen(
                        modifier = Modifier.fillMaxSize()
                    )
                }

                state.isError -> {
                    ErrorScreen(
                        onRetry = onRetry,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                state.asset != null -> {
                    PerfilAssetsContent(
                        asset = state.asset,
                        statusText = buildStatusText(
                            isFromNetwork = state.isFromNetwork,
                            lastUpdatedText = state.lastUpdatedText
                        ),
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

private fun buildStatusText(
    isFromNetwork: Boolean?,
    lastUpdatedText: String?
): String? {
    return when {
        isFromNetwork == true -> "Más reciente"
        isFromNetwork == false && lastUpdatedText != null -> "Datos de $lastUpdatedText"
        else -> null
    }
}

@Composable
fun PerfilAssetsContent(
    asset: AssetsProfile,
    statusText: String?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Banner de estado (online/offline)
        if (statusText != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
            }
        }

        // Sección principal: nombre, símbolo, precio y cambio
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = asset.name,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = asset.symbol,
                    fontSize = 24.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Precio: $${asset.priceUsd}",
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Text(
                    text = "Cambio 24h: ${asset.changePercent24Hr}%",
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Sección de datos de mercado
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Información de mercado",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                InfoRow(label = "Supply", value = asset.supply ?: "N/D")
                InfoRow(label = "Max. Supply", value = asset.maxSupply ?: "N/D")
                InfoRow(label = "Market Cap USD", value = asset.marketCapUsd ?: "N/D")
            }
        }
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PerfilAssetsScreenPreview() {
    AppTheme {
        PerfilAssetsScreen(
            state = AssetProfileScreenState(
                asset = AssetsProfile(
                    id = "bitcoin",
                    name = "Bitcoin",
                    symbol = "BTC",
                    priceUsd = "63000.45",
                    changePercent24Hr = "2.15",
                    supply = "19500000",
                    maxSupply = "21000000",
                    marketCapUsd = "1,200,000,000,000"
                ),
                isFromNetwork = true
            ),
            onNavigateBack = {},
            onRetry = {}
        )
    }
}
