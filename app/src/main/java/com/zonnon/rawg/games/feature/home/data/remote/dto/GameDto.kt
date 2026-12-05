package com.zonnon.rawg.games.feature.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDto(
    val id: Int,
    val name: String,
    val rating: Double,
    @SerialName("background_image") val backgroundImage: String?
)