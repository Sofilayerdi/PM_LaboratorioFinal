package com.lopez.sofia.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lopez.sofia.data.HttpClientFactory
import com.lopez.sofia.data.AssetsApi
import com.lopez.sofia.estados.AssetsScreenState
import com.lopez.sofia.model.AssetsBasic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AssetsViewModel : ViewModel() {

    private val assetsApi = AssetsApi(HttpClientFactory.create())

    private val _state = MutableStateFlow(AssetsScreenState(isLoading = true))
    val state: StateFlow<AssetsScreenState> = _state

    init {
        loadAssets()
    }

    fun loadAssets() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, isError = false) }

            assetsApi.getAssets()
                .onSuccess { dtoList ->
                    val assets = dtoList.map { dto ->
                        AssetsBasic(
                            id = dto.id,
                            name = dto.name,
                            symbol = dto.symbol,
                            priceUsd = dto.priceUsd ?: "-",
                            changePercent24Hr = dto.changePercent24Hr ?: "0.0"
                        )
                    }

                    _state.update {
                        it.copy(
                            isLoading = false,
                            isError = false,
                            assets = assets,
                            isFromNetwork = true,
                            lastUpdatedText = null // luego aquí metemos la fecha de DataStore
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

    fun saveOffline() {

    }
}
