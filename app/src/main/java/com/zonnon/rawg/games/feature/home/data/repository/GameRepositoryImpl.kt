package com.zonnon.rawg.games.feature.home.data.repository

import com.zonnon.rawg.games.BuildConfig
import com.zonnon.rawg.games.core.network.RawgApiService
import com.zonnon.rawg.games.feature.home.domain.model.Game
import com.zonnon.rawg.games.feature.home.domain.repository.GameRepository
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val apiService: RawgApiService
) : GameRepository {
    private val apiKey: String = BuildConfig.RAWG_API_KEY

    override suspend fun getGames(): List<Game> {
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
