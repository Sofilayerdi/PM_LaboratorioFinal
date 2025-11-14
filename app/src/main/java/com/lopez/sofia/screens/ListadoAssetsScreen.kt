package com.lopez.sofia.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lopez.sofia.estados.AssetsScreenState
import com.lopez.sofia.model.AssetsBasic
import com.lopez.sofia.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListadoAssetsScreen(
    state: AssetsScreenState,
    onAssetClick: (String) -> Unit,
    onSaveOfflineClick: () -> Unit,
    onRefreshClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Listado Assets"
                    )
                },
                actions = {
                    IconButton(
                        onClick = onSaveOfflineClick,
                        modifier = Modifier
                            .size(60.dp),
                    ) {
                        Column (
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally

                            ) {
                            Icon(
                                imageVector = Icons.Default.WifiOff,
                                contentDescription = "Ver offline"
                            )
                            Text(
                                text = "Offline",
                                fontSize = 8.sp
                            )
                        }

                    }
                }

            )


        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ){
            when {
                state.isLoading -> {
                    LoadingScreen(
                        modifier = Modifier.fillMaxSize()
                    )
                }
                state.isError -> {
                    ErrorScreen(
                        onRetry = onRefreshClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                else -> {
                    ListadoAssetsContent(
                        assets = state.assets,
                        statusText = buildStatusText(
                            isFromNetwork = state.isFromNetwork,
                            lastUpdatedText = state.lastUpdatedText
                        ),
                        onAssetClick = onAssetClick,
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
fun ListadoAssetsContent(
    assets: List<AssetsBasic>,
    statusText: String?,
    onAssetClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        if (statusText != null) {
            Text(
                text = statusText,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(assets) { asset ->
                AssetItem(
                    asset = asset,
                    onClick = { onAssetClick(asset.id) }
                )
            }
        }
    }
}

@Composable
fun AssetItem(
    asset: AssetsBasic,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = asset.name,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 25.sp
                )

                Text(
                    text = asset.symbol,
                    fontSize = 20.sp
                )
            }
            Spacer(Modifier.height(10.dp))

            Row(
                modifier= modifier
                    .fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$${asset.priceUsd}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                val change = asset.changePercent24Hr.toDoubleOrNull()
                val changeColor = when {
                    change == null -> MaterialTheme.colorScheme.onSurfaceVariant
                    change > 0.0 -> Color(0xFF2E7D32)
                    change < 0.0 -> Color(0xFFC62828)
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }

                Text(
                    text = "${asset.changePercent24Hr}%",
                    color = changeColor,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ListadoAssetsScreenPreview() {
    AppTheme {
        ListadoAssetsScreen(
            state = AssetsScreenState(
                assets = listOf(
                    AssetsBasic("bitcoin", "Bitcoin", "BTC", "63000.45", "2.15"),
                    AssetsBasic("ethereum", "Ethereum", "ETH", "3500.10", "-1.25")
                ),
                isFromNetwork = true
            ),
            onAssetClick = {},
            onSaveOfflineClick = {},
            onRefreshClick = {}
        )
    }
}