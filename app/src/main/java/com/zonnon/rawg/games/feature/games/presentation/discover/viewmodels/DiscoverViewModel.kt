package com.zonnon.rawg.games.feature.games.presentation.discover.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.zonnon.rawg.games.feature.games.domain.repositories.GameRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DiscoverViewModel @Inject constructor(
    repository: GameRepository
) : ViewModel() {
    val games = repository.getGames().cachedIn(viewModelScope)
}