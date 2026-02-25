package com.example.torneoapp.data.repository

import com.example.torneoapp.data.dao.PlayerDao
import com.example.torneoapp.data.model.Player
import kotlinx.coroutines.flow.Flow

class OfflinePlayersRepository(private val playerDao: PlayerDao) : PlayersRepository {
    override fun getPlayersForTeamStream(teamId: Int): Flow<List<Player>> {
        return playerDao.getPlayersForTeam(teamId)
    }

    override suspend fun insertPlayer(player: Player) = playerDao.insert(player)

    override suspend fun deletePlayer(player: Player) = playerDao.delete(player)

    override suspend fun updatePlayer(player: Player) = playerDao.update(player)
}
