package com.zonnon.rawg.games.feature.games.data.entities

import com.zonnon.rawg.games.feature.games.domain.models.Game
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDto(
    val id: Int,
    val slug: String? = null,
    val name: String,
    @SerialName("background_image") val backgroundImage: String? = null,
    val released: String? = null,
    val rating: Double? = null,
    @SerialName("rating_top") val ratingTop: Int? = null,
    val metacritic: Int? = null,
    val playtime: Int? = null,
    val genres: List<NamedItemDto> = emptyList(),
    val platforms: List<PlatformDto> = emptyList(),
    @SerialName("esrb_rating") val esrbRating: NamedItemDto? = null,
)

fun GameDto.toDomain() = Game(
    id = id,
    name = name,
    imageUrl = backgroundImage,
    releaseDate = released,
    rating = rating,
    metacritic = metacritic,
    genres = genres.mapNotNull { it.name },
    platforms = platforms.mapNotNull { it.platform?.name },
)