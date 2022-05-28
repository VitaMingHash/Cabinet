package com.cannan.lib.utils

import android.app.Activity
import android.app.Application
import android.os.Bundle
import android.util.Log

/**
 * @author Ming
 * 2022/5/6
 *
 */
class DefActivityLifecycleCallback :Application.ActivityLifecycleCallbacks{
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
        Log.v(activity.localClassName, "onCreated")
    }

    override fun onActivityStarted(activity: Activity) {
        Log.v(activity.localClassName, "onStarted")
    }

    override fun onActivityResumed(activity: Activity) {
        Log.v(activity.localClassName, "onResumed")
    }

    override fun onActivityPaused(activity: Activity) {
        Log.v(activity.localClassName, "onPaused")
    }

    override fun onActivityStopped(activity: Activity) {
        Log.v(activity.localClassName, "onStopped")
    }

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
        Log.v(activity.localClassName, "onSaveInstanceState")
    }

    override fun onActivityDestroyed(activity: Activity) {
        Log.v(activity.localClassName, "onDestroyed")
    }
}