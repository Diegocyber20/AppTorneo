package com.example.torneoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.torneoapp.data.model.Team
import com.example.torneoapp.data.repository.TeamsRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@OptIn(FlowPreview::class)
class TeamsViewModel(private val teamsRepository: TeamsRepository) : ViewModel() {

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching = _isSearching.asStateFlow()

    private val _teams = teamsRepository.getAllTeamsStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val teamsUiState: StateFlow<TeamsUiState> = searchText
        .debounce(500)
        .combine(_teams) { text, teams ->
            if (text.isBlank()) {
                TeamsUiState(teamList = teams)
            } else {
                TeamsUiState(teamList = teams.filter {
                    it.name.contains(text, ignoreCase = true)
                })
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = TeamsUiState()
        )

    fun onSearchTextChange(text: String) {
        _searchText.value = text
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}

data class TeamsUiState(
    val teamList: List<Team> = listOf()
)
