package com.example.torneoapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.torneoapp.data.model.Team
import com.example.torneoapp.data.model.TeamWithPlayers
import kotlinx.coroutines.flow.Flow

@Dao
interface TeamDao {
    @Query("SELECT * FROM teams WHERE id = :id")
    fun getTeam(id: Int): Flow<Team>

    @Query("SELECT * FROM teams ORDER BY name ASC")
    fun getAllTeams(): Flow<List<Team>>

    @Transaction
    @Query("SELECT * FROM teams WHERE id = :teamId")
    fun getTeamWithPlayers(teamId: Int): Flow<TeamWithPlayers>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(team: Team)

    @Update
    suspend fun update(team: Team)

    @Delete
    suspend fun delete(team: Team)
}
