package com.example.torneoapp.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.torneoapp.data.model.TeamWithPlayers
import com.example.torneoapp.data.repository.TeamsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TeamDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val teamsRepository: TeamsRepository,
) : ViewModel() {

    private val teamId: Int = checkNotNull(savedStateHandle["teamId"])

    val uiState: StateFlow<TeamDetailsUiState> = 
        teamsRepository.getTeamWithPlayersStream(teamId)
            .filterNotNull()
            .map {
                TeamDetailsUiState(it)
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = TeamDetailsUiState()
            )

    fun deleteTeam() {
        viewModelScope.launch {
            uiState.value.teamWithPlayers?.let {
                teamsRepository.deleteTeam(it.team)
            }
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

data class TeamDetailsUiState(
    val teamWithPlayers: TeamWithPlayers? = null
)
