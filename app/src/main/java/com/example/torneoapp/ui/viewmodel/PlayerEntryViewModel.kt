package com.example.torneoapp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.torneoapp.data.model.Player
import com.example.torneoapp.data.repository.PlayersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PlayerEntryViewModel(
    savedStateHandle: SavedStateHandle,
    private val playersRepository: PlayersRepository
) : ViewModel() {

    private val teamId: Int = checkNotNull(savedStateHandle["teamId"])

    private val _playerUiState = MutableStateFlow(PlayerUiState(teamId = teamId))
    val playerUiState = _playerUiState.asStateFlow()

    fun updateUiState(playerDetails: PlayerDetails) {
        _playerUiState.update {
            it.copy(playerDetails = playerDetails)
        }
    }

    suspend fun savePlayer() {
        playersRepository.insertPlayer(playerUiState.value.playerDetails.toPlayer())
    }
}

data class PlayerUiState(
    val playerDetails: PlayerDetails = PlayerDetails(),
    val teamId: Int
)

data class PlayerDetails(
    val id: Int = 0,
    val name: String = "",
    val teamId: Int = 0,
)

fun PlayerDetails.toPlayer(): Player = Player(
    id = id,
    name = name,
    teamId = teamId
)
