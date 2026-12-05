package com.zonnon.rawg.games.feature.home.data

import com.zonnon.rawg.games.BuildConfig
import com.zonnon.rawg.games.core.network.RawgApiService
import com.zonnon.rawg.games.feature.home.domain.model.Game
import javax.inject.Inject

class GameRepository @Inject constructor(
    private val apiService: RawgApiService
) {
    private val apiKey: String = BuildConfig.RAWG_API_KEY

    suspend fun getGames(): List<Game> {
        val response = apiService.getGames(apiKey = apiKey)
        return response.results.map { dto ->
            Game(
                id = dto.id,
                name = dto.name,
                rating = dto.rating,
                backgroundImage = dto.backgroundImage
            )
        }
    }
}
