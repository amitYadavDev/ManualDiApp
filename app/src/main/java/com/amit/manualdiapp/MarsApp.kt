package com.amit.manualdiapp

import android.app.Application
import com.amit.manualdiapp.di.AppContainer
import com.amit.manualdiapp.di.DefaultAppContainer

class MarsApp: Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}