package com.zonnon.rawg.games.feature.games.domain.models

data class Game(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val releaseDate: String?,
    val rating: Double?,
    val metacritic: Int?,
    val genres: List<String>,
    val platforms: List<String>,
)