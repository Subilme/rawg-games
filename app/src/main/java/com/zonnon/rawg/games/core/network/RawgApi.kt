package com.zonnon.rawg.games.core.network

import com.zonnon.rawg.games.feature.games.data.entities.GamesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RawgApi {
    @GET("games")
    suspend fun getGames(
        @Query("key") apiKey: String,
        @Query("page") page: Int = 1,
        @Query("page_size") pageSize: Int = 20,
        @Query("ordering") ordering: String? = "-added",
        @Query("dates") dates: String? = null,
        @Query("search") search: String? = null,
        @Query("genres") genres: String? = null,
        @Query("parent_platforms") parentPlatforms: String? = null,
        @Query("metacritic") metacritic: String? = null,
    ): GamesResponseDto
}