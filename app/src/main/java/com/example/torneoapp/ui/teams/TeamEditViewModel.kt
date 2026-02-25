package com.example.torneoapp.ui.teams

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.torneoapp.data.repository.TeamsRepository
import com.example.torneoapp.ui.viewmodel.TeamDetails
import com.example.torneoapp.ui.viewmodel.TeamUiState
import com.example.torneoapp.ui.viewmodel.toTeam
import com.example.torneoapp.ui.viewmodel.toTeamUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TeamEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val teamsRepository: TeamsRepository
) : ViewModel() {

    private val teamId: Int = checkNotNull(savedStateHandle[TeamEditDestination.TEAM_ID_ARG])

    private val _teamUiState = MutableStateFlow(TeamUiState())
    val teamUiState: StateFlow<TeamUiState> = _teamUiState

    init {
        viewModelScope.launch {
            _teamUiState.value = teamsRepository.getTeamStream(teamId)
                .filterNotNull()
                .first()
                .toTeamUiState(true)
        }
    }

    suspend fun updateTeam() {
        if (validateInput(teamUiState.value.teamDetails)) {
            teamsRepository.updateTeam(teamUiState.value.teamDetails.toTeam())
        }
    }

    fun updateUiState(teamDetails: TeamDetails) {
        _teamUiState.value = TeamUiState(teamDetails = teamDetails, isEntryValid = validateInput(teamDetails))
    }

    private fun validateInput(uiState: TeamDetails = teamUiState.value.teamDetails): Boolean {
        return with(uiState) {
            name.isNotBlank()
        }
    }
}