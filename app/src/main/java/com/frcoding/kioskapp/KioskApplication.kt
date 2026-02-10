package com.frcoding.kioskapp

import android.app.Application
import com.frcoding.kioskapp.di.initKoin
import org.koin.android.ext.koin.androidContext

class KioskApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@KioskApplication)
        }
    }
}