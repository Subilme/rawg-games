package com.zonnon.rawg.games.feature.games.domain.repositories

import androidx.paging.PagingData
import com.zonnon.rawg.games.feature.games.domain.models.Game
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun getGames(): Flow<PagingData<Game>>
}