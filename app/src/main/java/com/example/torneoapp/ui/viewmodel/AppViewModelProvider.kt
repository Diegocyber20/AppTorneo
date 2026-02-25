package com.example.torneoapp.ui.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.torneoapp.TorneoApplication
import com.example.torneoapp.ui.teams.TeamEditViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            TeamsViewModel(torneoApplication().container.teamsRepository)
        }

        initializer {
            TeamEntryViewModel(torneoApplication().container.teamsRepository)
        }

        initializer {
            TeamEditViewModel(
                this.createSavedStateHandle(),
                torneoApplication().container.teamsRepository
            )
        }

        initializer {
            TeamDetailsViewModel(
                this.createSavedStateHandle(),
                torneoApplication().container.teamsRepository
            )
        }

        initializer {
            PlayerEntryViewModel(
                this.createSavedStateHandle(),
                torneoApplication().container.playersRepository
            )
        }
    }
}

fun CreationExtras.torneoApplication(): TorneoApplication = 
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TorneoApplication)
