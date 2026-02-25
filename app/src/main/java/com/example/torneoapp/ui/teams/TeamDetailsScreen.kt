package com.example.torneoapp.ui.teams

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.torneoapp.R
import com.example.torneoapp.data.model.Player
import com.example.torneoapp.ui.navigation.NavigationDestination
import com.example.torneoapp.ui.viewmodel.AppViewModelProvider
import com.example.torneoapp.ui.viewmodel.TeamDetailsUiState
import com.example.torneoapp.ui.viewmodel.TeamDetailsViewModel
import kotlinx.coroutines.launch

object TeamDetailsDestination : NavigationDestination {
    override val route = "team_details"
    override val titleRes = R.string.team_details_title
    const val TEAM_ID_ARG = "teamId"
    val routeWithArgs = "$route/{$TEAM_ID_ARG}"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailsScreen(
    navigateToEditTeam: (Int) -> Unit,
    navigateToAddPlayer: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TeamDetailsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    val coroutineScope = rememberCoroutineScope()
    var showDeleteConfirmation by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(TeamDetailsDestination.titleRes)) },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { uiState.teamWithPlayers?.team?.id?.let { navigateToEditTeam(it) } }) {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "Edit Team",
                        )
                    }
                    IconButton(onClick = { showDeleteConfirmation = true }) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = "Delete Team"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { uiState.teamWithPlayers?.team?.id?.let { navigateToAddPlayer(it) } }
            ) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_player))
            }
        },
        modifier = modifier
    ) { innerPadding ->
        TeamDetailsBody(
            teamDetailsUiState = uiState,
            modifier = Modifier.padding(innerPadding)
        )

        if (showDeleteConfirmation) {
            DeleteConfirmationDialog(
                onDeleteConfirm = {
                    coroutineScope.launch {
                        viewModel.deleteTeam()
                        navigateBack()
                    }
                    showDeleteConfirmation = false
                },
                onDeleteCancel = { showDeleteConfirmation = false }
            )
        }
    }
}

@Composable
private fun TeamDetailsBody(
    teamDetailsUiState: TeamDetailsUiState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        teamDetailsUiState.teamWithPlayers?.let {
            Text(
                text = it.team.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = stringResource(R.string.players_title),
                style = MaterialTheme.typography.titleMedium
            )
            PlayerList(playerList = it.players)
        }
    }
}

@Composable
private fun PlayerList(playerList: List<Player>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = playerList, key = { it.id }) { player ->
            PlayerItem(player = player, modifier = Modifier.padding(vertical = 8.dp))
        }
    }
}

@Composable
private fun PlayerItem(player: Player, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = player.name, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun DeleteConfirmationDialog(
    onDeleteConfirm: () -> Unit,
    onDeleteCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        onDismissRequest = { /* Do nothing */ },
        title = { Text("Atención") },
        text = { Text("¿Estás seguro de que quieres eliminar?") },
        modifier = modifier,
        dismissButton = {
            TextButton(onClick = onDeleteCancel) {
                Text(text = "No")
            }
        },
        confirmButton = {
            TextButton(onClick = onDeleteConfirm) {
                Text(text = "Sí")
            }
        }
    )
}
