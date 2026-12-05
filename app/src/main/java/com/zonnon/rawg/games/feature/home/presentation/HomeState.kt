package com.zonnon.rawg.games.feature.home.presentation

import com.zonnon.rawg.games.feature.home.domain.model.Game

sealed interface HomeState {
    data object Loading : HomeState
    data class Success(val games: List<Game>) : HomeState
    data class Error(val error: String) : HomeState
}
