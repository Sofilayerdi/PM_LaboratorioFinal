package com.lopez.sofia.model

data class  AssetsBasic(
    val id: String,
    val name: String,
    val symbol: String,
    val priceUsd: String,
    val changePercent24Hr: String
)
