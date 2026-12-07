package com.zonnon.rawg.games.feature.games.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class NamedItemDto(
    val id: Int? = null,
    val name: String? = null,
    val slug: String? = null
)