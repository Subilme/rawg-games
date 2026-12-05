package com.zonnon.rawg.games.feature.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GamesResponseDto(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<GameDto>
)