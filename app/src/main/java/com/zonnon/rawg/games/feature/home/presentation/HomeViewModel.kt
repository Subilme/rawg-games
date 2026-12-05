package com.zonnon.rawg.games.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zonnon.rawg.games.feature.home.domain.repository.GameRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: GameRepository
) : ViewModel() {
    private var loadGamesJob: Job? = null

    private val _state = MutableStateFlow<HomeState>(HomeState.Loading)
    val state: StateFlow<HomeState> = _state

    fun loadGames() {
        if (loadGamesJob?.isActive == true) return

        loadGamesJob = viewModelScope.launch {
            try {
                _state.value = HomeState.Loading
                val result = repository.getGames()
                _state.value = HomeState.Success(games = result)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = HomeState.Error(
                    error = e.message ?: "Something went wrong"
                )
            }
        }
    }
}
