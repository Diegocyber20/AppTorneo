package com.example.torneoapp.data.repository

import com.example.torneoapp.data.model.Team
import com.example.torneoapp.data.model.TeamWithPlayers
import kotlinx.coroutines.flow.Flow

interface TeamsRepository {
    fun getAllTeamsStream(): Flow<List<Team>>

    fun getTeamStream(id: Int): Flow<Team?>

    fun getTeamWithPlayersStream(id: Int): Flow<TeamWithPlayers>

    suspend fun insertTeam(team: Team)

    suspend fun deleteTeam(team: Team)

    suspend fun updateTeam(team: Team)
}
