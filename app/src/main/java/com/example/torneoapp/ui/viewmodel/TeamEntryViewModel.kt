package com.example.torneoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.torneoapp.data.model.Team
import com.example.torneoapp.data.repository.TeamsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TeamUiState(
    var teamDetails: TeamDetails = TeamDetails(),
    val isEntryValid: Boolean = false
)

data class TeamDetails(
    var id: Int = 0,
    var name: String = "",
)

fun TeamDetails.toTeam(): Team = Team(
    id = id,
    name = name,
)

fun Team.toTeamUiState(isEntryValid: Boolean = false): TeamUiState = TeamUiState(
    teamDetails = this.toTeamDetails(),
    isEntryValid = isEntryValid
)

fun Team.toTeamDetails(): TeamDetails = TeamDetails(
    id = id,
    name = name,
)

class TeamEntryViewModel(private val teamsRepository: TeamsRepository) : ViewModel() {

    private val _teamUiState = MutableStateFlow(TeamUiState())
    val teamUiState = _teamUiState.asStateFlow()

    fun updateUiState(teamDetails: TeamDetails) {
        _teamUiState.update {
            it.copy(
                teamDetails = teamDetails,
                isEntryValid = validateInput(teamDetails)
            )
        }
    }

    suspend fun saveTeam() {
        if (validateInput()) {
            teamsRepository.insertTeam(teamUiState.value.teamDetails.toTeam())
        }
    }

    private fun validateInput(uiState: TeamDetails = teamUiState.value.teamDetails): Boolean {
        return with(uiState) {
            name.isNotBlank()
        }
    }
}