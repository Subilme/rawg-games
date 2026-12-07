package com.zonnon.rawg.games.feature.games.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class PlatformRequirementsDto(
    val minimum: String? = null,
    val recommended: String? = null
)
