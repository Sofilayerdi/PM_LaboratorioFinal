package com.lopez.sofia.data

import kotlinx.serialization.Serializable

@Serializable
data class AssetDto(
    val id: String,
    val rank: String,
    val symbol: String,
    val name: String,
    val supply: String? = null,
    val maxSupply: String? = null,
    val marketCapUsd: String? = null,
    val volumeUsd24Hr: String? = null,
    val priceUsd: String? = null,
    val changePercent24Hr: String? = null,
    val vwap24Hr: String? = null,
    val explorer: String? = null
)

@Serializable
data class AssetsListResponseDto(
    val data: List<AssetDto>
)

@Serializable
data class AssetResponseDto(
    val data: AssetDto
)
