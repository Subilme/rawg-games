package com.zonnon.rawg.games.feature.games.data.datasources

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.zonnon.rawg.games.core.network.RawgApi
import com.zonnon.rawg.games.feature.games.data.entities.toDomain
import com.zonnon.rawg.games.feature.games.domain.models.Game
import kotlinx.coroutines.CancellationException

class GamesPagingSource(
    private val api: RawgApi,
    private val apiKey: String,
    private val searchQuery: String? = null,
) : PagingSource<Int, Game>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Game> {
        val page = params.key ?: 1
        return try {
            require(apiKey.isNotBlank()) { "Add RAWG_API_KEY to local.properties to load game data." }
            val response = api.getGames(
                apiKey = apiKey,
                page = page,
                pageSize = params.loadSize.coerceAtMost(40),
                ordering = if (searchQuery == null) "-added" else "-rating",
                search = searchQuery,
            )
            LoadResult.Page(
                data = response.results.map { it.toDomain() },
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.next == null) null else page + 1,
            )
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Game>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val anchorPage = state.closestPageToPosition(anchorPosition) ?: return null
        return anchorPage.prevKey?.plus(1) ?: anchorPage.nextKey?.minus(1)
    }

}
