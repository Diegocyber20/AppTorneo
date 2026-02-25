package com.example.torneoapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.torneoapp.data.dao.PlayerDao
import com.example.torneoapp.data.dao.TeamDao
import com.example.torneoapp.data.model.Player
import com.example.torneoapp.data.model.Team

@Database(entities = [Team::class, Player::class], version = 1, exportSchema = false)
abstract class TorneoDatabase : RoomDatabase() {

    abstract fun teamDao(): TeamDao
    abstract fun playerDao(): PlayerDao

    companion object {
        @Volatile
        private var Instance: TorneoDatabase? = null

        fun getDatabase(context: Context): TorneoDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, TorneoDatabase::class.java, "torneo_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
