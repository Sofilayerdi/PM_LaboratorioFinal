package com.lopez.sofia.estados

import com.lopez.sofia.model.AssetsBasic

data class AssetsScreenState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val assets: List<AssetsBasic> = emptyList(),
    val isFromNetwork: Boolean? = null,
    val lastUpdatedText: String? = null
)