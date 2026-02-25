package com.example.torneoapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.torneoapp.ui.player.PlayerEntryDestination
import com.example.torneoapp.ui.player.PlayerEntryScreen
import com.example.torneoapp.ui.teams.TeamDetailsDestination
import com.example.torneoapp.ui.teams.TeamDetailsScreen
import com.example.torneoapp.ui.teams.TeamEditDestination
import com.example.torneoapp.ui.teams.TeamEditScreen
import com.example.torneoapp.ui.teams.TeamEntryDestination
import com.example.torneoapp.ui.teams.TeamEntryScreen
import com.example.torneoapp.ui.teams.TeamsDestination
import com.example.torneoapp.ui.teams.TeamsScreen

@Composable
fun TorneoNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = TeamsDestination.route,
        modifier = modifier
    ) {
        composable(route = TeamsDestination.route) {
            TeamsScreen(
                navigateToTeamDetails = { navController.navigate("${TeamDetailsDestination.route}/$it") },
                navigateToTeamEntry = { navController.navigate(TeamEntryDestination.route) }
            )
        }
        composable(route = TeamEntryDestination.route) {
            TeamEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = TeamDetailsDestination.routeWithArgs,
            arguments = listOf(navArgument(TeamDetailsDestination.TEAM_ID_ARG) {
                type = NavType.IntType
            })
        ) {
            TeamDetailsScreen(
                navigateToEditTeam = { navController.navigate("${TeamEditDestination.route}/$it") },
                navigateToAddPlayer = { navController.navigate("${PlayerEntryDestination.route}/$it") },
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = TeamEditDestination.routeWithArgs,
            arguments = listOf(navArgument(TeamEditDestination.TEAM_ID_ARG) {
                type = NavType.IntType
            })
        ) {
            TeamEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(
            route = PlayerEntryDestination.routeWithArgs,
            arguments = listOf(navArgument(PlayerEntryDestination.TEAM_ID_ARG) {
                type = NavType.IntType
            })
        ) {
            PlayerEntryScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
