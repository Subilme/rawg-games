package com.zonnon.rawg.games.feature.games.data.repositories

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.zonnon.rawg.games.BuildConfig
import com.zonnon.rawg.games.core.network.RawgApi
import com.zonnon.rawg.games.feature.games.data.datasources.GamesPagingSource
import com.zonnon.rawg.games.feature.games.domain.models.Game
import com.zonnon.rawg.games.feature.games.domain.repositories.GameRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor(
    private val api: RawgApi
) : GameRepository {
    override fun getGames(): Flow<PagingData<Game>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                initialLoadSize = 20,
                prefetchDistance = 5,
                maxSize = 60
            ),
            pagingSourceFactory = { GamesPagingSource(api, BuildConfig.RAWG_API_KEY) },
        ).flow
    }
}