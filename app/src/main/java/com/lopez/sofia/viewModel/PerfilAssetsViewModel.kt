package com.lopez.sofia.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lopez.sofia.data.HttpClientFactory
import com.lopez.sofia.data.AssetsApi
import com.lopez.sofia.estados.AssetProfileScreenState
import com.lopez.sofia.model.AssetsProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PerfilAssetsViewModel : ViewModel() {

    private val assetsApi = AssetsApi(HttpClientFactory.create())

    private val _state = MutableStateFlow(AssetProfileScreenState(isLoading = true))
    val state: StateFlow<AssetProfileScreenState> = _state

    fun loadAsset(assetId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, isError = false) }

            assetsApi.getAssetById(assetId)
                .onSuccess { dto ->
                    val asset = AssetsProfile(
                        id = dto.id,
                        name = dto.name,
                        symbol = dto.symbol,
                        priceUsd = dto.priceUsd ?: "-",
                        changePercent24Hr = dto.changePercent24Hr ?: "0.0",
                        supply = dto.supply,
                        maxSupply = dto.maxSupply,
                        marketCapUsd = dto.marketCapUsd
                    )

                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = false,
                            asset = asset,
                            isFromNetwork = true,
                            lastUpdatedText = null // luego para offline
                        )
                    }
                }
                .onFailure {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = true
                        )
                    }
                }
        }
    }
}
