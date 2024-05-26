/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount

import android.app.Application
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.HiltAndroidApp

private const val TAG = "XbeeAccountApplication"

@HiltAndroidApp
class XbeeAccountApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        XbeeAccountLog.i(TAG, "onCreate")
    }
}

/*
Hilt application class

All apps that use Hilt must contain an Application class that is annotated with @HiltAndroidApp.

@HiltAndroidApp triggers Hilt's code generation, including a base class for your application that
serves as the application-level dependency container.

Ref. https://developer.android.com/training/dependency-injection/hilt-android
*/