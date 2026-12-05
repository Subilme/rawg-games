package com.zonnon.rawg.games.core.network

import com.zonnon.rawg.games.feature.home.data.remote.dto.GamesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RawgApiService {
    @GET("games")
    suspend fun getGames(
        @Query("key") apiKey: String,
        @Query("page_size") pageSize: Int = 20
    ): GamesResponseDto
}