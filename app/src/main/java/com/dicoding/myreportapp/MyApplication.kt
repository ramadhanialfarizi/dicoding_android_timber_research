package com.dicoding.myreportapp

import android.app.Application
import timber.log.Timber

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        if(BuildConfig.DEBUG) {

            // initiate Timber log
            Timber.plant(Timber.DebugTree())
        } else {

            // initiate Timber log for Release
            Timber.plant(ReleaseTree())
        }
    }
}