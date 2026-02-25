package com.example.torneoapp.data

import android.content.Context
import com.example.torneoapp.data.repository.OfflinePlayersRepository
import com.example.torneoapp.data.repository.OfflineTeamsRepository
import com.example.torneoapp.data.repository.PlayersRepository
import com.example.torneoapp.data.repository.TeamsRepository

interface AppContainer {
    val teamsRepository: TeamsRepository
    val playersRepository: PlayersRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val teamsRepository: TeamsRepository by lazy {
        OfflineTeamsRepository(TorneoDatabase.getDatabase(context).teamDao())
    }

    override val playersRepository: PlayersRepository by lazy {
        OfflinePlayersRepository(TorneoDatabase.getDatabase(context).playerDao())
    }
}
