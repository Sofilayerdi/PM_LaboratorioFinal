package com.lopez.sofia.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import com.lopez.sofia.data.AssetDto
import com.lopez.sofia.data.AssetsListResponseDto
import com.lopez.sofia.data.AssetResponseDto

class AssetsApi(
    private val httpClient: HttpClient
) {

    suspend fun getAssets(): Result<List<AssetDto>> {
        return try {
            val response: AssetsListResponseDto = httpClient.get("assets").body()
            Result.success(response.data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAssetById(id: String): Result<AssetDto> {
        return try {
            val response: AssetResponseDto = httpClient.get("assets/$id").body()
            Result.success(response.data)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
