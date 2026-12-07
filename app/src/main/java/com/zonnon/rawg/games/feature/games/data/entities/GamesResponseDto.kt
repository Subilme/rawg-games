package com.zonnon.rawg.games.feature.games.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class GamesResponseDto(
    val count: Int = 0,
    val next: String? = null,
    val previous: String? = null,
    val results: List<GameDto> = emptyList(),
)