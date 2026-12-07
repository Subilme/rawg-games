package com.zonnon.rawg.games.feature.games.data.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlatformDto(
    val platform: NamedItemDto? = null,
    @SerialName("released_at") val releasedAt: String? = null,
    val requirements: PlatformRequirementsDto? = null,
)