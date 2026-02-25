package com.example.torneoapp.ui.player

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.torneoapp.R
import com.example.torneoapp.ui.navigation.NavigationDestination
import com.example.torneoapp.ui.viewmodel.AppViewModelProvider
import com.example.torneoapp.ui.viewmodel.PlayerDetails
import com.example.torneoapp.ui.viewmodel.PlayerEntryViewModel
import kotlinx.coroutines.launch

object PlayerEntryDestination : NavigationDestination {
    override val route = "player_entry"
    override val titleRes = R.string.add_player_title
    const val TEAM_ID_ARG = "teamId"
    val routeWithArgs = "$route/{$TEAM_ID_ARG}"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerEntryScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    canNavigateBack: Boolean = true,
    viewModel: PlayerEntryViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val playerUiState by viewModel.playerUiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(PlayerEntryDestination.titleRes)) },
            )
        }
    ) {
        PlayerEntryBody(
            playerUiState = playerUiState,
            onPlayerValueChange = viewModel::updateUiState,
            onSaveClick = {
                coroutineScope.launch {
                    viewModel.savePlayer()
                    navigateBack()
                }
            },
            modifier = Modifier.padding(it)
        )
    }
}

@Composable
fun PlayerEntryBody(
    playerUiState: com.example.torneoapp.ui.viewmodel.PlayerUiState,
    onPlayerValueChange: (PlayerDetails) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = playerUiState.playerDetails.name,
            onValueChange = { onPlayerValueChange(playerUiState.playerDetails.copy(name = it)) },
            label = { Text(stringResource(R.string.player_name_req)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Button(
            onClick = onSaveClick,
            shape = MaterialTheme.shapes.small,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.save_action))
        }
    }
}