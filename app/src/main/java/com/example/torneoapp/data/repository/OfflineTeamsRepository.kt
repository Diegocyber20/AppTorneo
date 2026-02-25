package com.example.torneoapp.data.repository

import com.example.torneoapp.data.dao.TeamDao
import com.example.torneoapp.data.model.Team
import com.example.torneoapp.data.model.TeamWithPlayers
import kotlinx.coroutines.flow.Flow

class OfflineTeamsRepository(private val teamDao: TeamDao) : TeamsRepository {
    override fun getAllTeamsStream(): Flow<List<Team>> = teamDao.getAllTeams()

    override fun getTeamStream(id: Int): Flow<Team?> = teamDao.getTeam(id)

    override fun getTeamWithPlayersStream(id: Int): Flow<TeamWithPlayers> {
        return teamDao.getTeamWithPlayers(id)
    }

    override suspend fun insertTeam(team: Team) = teamDao.insert(team)

    override suspend fun deleteTeam(team: Team) = teamDao.delete(team)

    override suspend fun updateTeam(team: Team) = teamDao.update(team)
}
