package com.example.torneoapp

import android.app.Application
import com.example.torneoapp.data.AppContainer
import com.example.torneoapp.data.AppDataContainer

class TorneoApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
