package com.lopez.sofia.estados

import com.lopez.sofia.model.AssetsProfile

data class AssetProfileScreenState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val asset: AssetsProfile? = null,
    val isFromNetwork: Boolean? = null,
    val lastUpdatedText: String? = null
)
