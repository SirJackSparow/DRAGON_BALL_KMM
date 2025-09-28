package com.dg.dragonball_kmp.android

import android.app.Application
import com.dg.dragonball_kmp.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import io.ktor.client.engine.okhttp.*

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule(OkHttp.create()))
        }
    }
}