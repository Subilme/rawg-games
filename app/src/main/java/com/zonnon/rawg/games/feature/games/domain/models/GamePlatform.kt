package com.zonnon.rawg.games.feature.games.domain.models

data class GamePlatform(
    val name: String,
    val minimumRequirements: String?,
    val recommendedRequirements: String?,
)