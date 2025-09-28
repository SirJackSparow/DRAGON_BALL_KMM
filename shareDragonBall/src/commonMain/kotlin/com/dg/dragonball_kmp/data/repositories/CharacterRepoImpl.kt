package com.dg.dragonball_kmp.data.repositories

import com.dg.dragonball_kmp.data.BASE_URL
import com.dg.dragonball_kmp.data.END_POINTS
import com.dg.dragonball_kmp.data.api.ApiClient
import com.dg.dragonball_kmp.data.model.DragonballModel
import io.ktor.client.call.*
import io.ktor.client.request.*

class CharacterRepoImpl(private val apiClient: ApiClient) : CharacterRepository {
    override suspend fun getCharacters(): Result<DragonballModel> {
        return try {
            val response = apiClient.client.get(BASE_URL + END_POINTS.characters)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
