package com.example.torneoapp.ui.teams

import com.example.torneoapp.R
import com.example.torneoapp.ui.navigation.NavigationDestination

object TeamsDestination : NavigationDestination {
    override val route = "teams"
    override val titleRes = R.string.teams_title
}

object TeamEntryDestination : NavigationDestination {
    override val route = "team_entry"
    override val titleRes = R.string.add_team_title
}

object TeamEditDestination : NavigationDestination {
    override val route = "team_edit"
    override val titleRes = R.string.edit_team_title
    const val TEAM_ID_ARG = "teamId"
    val routeWithArgs = "$route/{$TEAM_ID_ARG}"
}
