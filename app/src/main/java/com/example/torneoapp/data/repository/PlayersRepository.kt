package com.example.torneoapp.data.repository

import com.example.torneoapp.data.model.Player
import kotlinx.coroutines.flow.Flow

interface PlayersRepository {
    fun getPlayersForTeamStream(teamId: Int): Flow<List<Player>>

    suspend fun insertPlayer(player: Player)

    suspend fun deletePlayer(player: Player)

    suspend fun updatePlayer(player: Player)
}
