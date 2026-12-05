package com.zonnon.rawg.games.feature.home.domain.repository

import com.zonnon.rawg.games.feature.home.domain.model.Game

interface GameRepository {
    suspend fun getGames(): List<Game>
}