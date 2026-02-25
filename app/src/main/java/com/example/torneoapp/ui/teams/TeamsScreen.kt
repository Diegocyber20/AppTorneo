package com.example.torneoapp.ui.teams

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.torneoapp.R
import com.example.torneoapp.data.model.Team
import com.example.torneoapp.ui.viewmodel.AppViewModelProvider
import com.example.torneoapp.ui.viewmodel.TeamsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamsScreen(
    navigateToTeamDetails: (Int) -> Unit,
    navigateToTeamEntry: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TeamsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val teamsUiState by viewModel.teamsUiState.collectAsState()
    val searchText by viewModel.searchText.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(TeamsDestination.titleRes)) },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToTeamEntry
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_team_title))
            }
        }
    ) { innerPadding ->
        Column(modifier = modifier.padding(innerPadding)) {
            OutlinedTextField(
                value = searchText,
                onValueChange = viewModel::onSearchTextChange,
                label = { Text("Buscar") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
            TeamList(
                teamList = teamsUiState.teamList,
                onTeamClick = { navigateToTeamDetails(it.id) },
            )
        }
    }
}

@Composable
private fun TeamList(
    teamList: List<Team>,
    onTeamClick: (Team) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier, contentPadding = PaddingValues(top = 8.dp, bottom = 8.dp)) {
        items(items = teamList, key = { it.id }) {
            TeamItem(team = it, modifier = Modifier.clickable { onTeamClick(it) })
        }
    }
}

@Composable
private fun TeamItem(team: Team, modifier: Modifier = Modifier) {
    Card(modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = team.name,
                style = MaterialTheme.typography.titleLarge,
            )
        }
    }
}
