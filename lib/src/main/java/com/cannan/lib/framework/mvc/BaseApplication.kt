package com.cannan.lib.framework.mvc

import android.app.Application
import com.cannan.lib.utils.DefActivityLifecycleCallback
import com.tencent.mmkv.MMKV

/**
 * @author Ming
 * 2022/5/6
 * Application基类
 */
open class BaseApplication : Application() {


    override fun onCreate() {
        super.onCreate()
        MMKV.initialize(this)
        registerActivityLifecycleCallbacks(DefActivityLifecycleCallback())
    }


    override fun registerActivityLifecycleCallbacks(callback: ActivityLifecycleCallbacks) {
        try {
            val field = javaClass.superclass.superclass.getDeclaredField("mActivityLifecycleCallbacks")
            field.isAccessible = true
            val activityLifecycleCallbacks = field[this] as ArrayList<ActivityLifecycleCallbacks>
            var contain = false
            for (activityLifecycleCallback in activityLifecycleCallbacks) {
                if (activityLifecycleCallback.javaClass == callback.javaClass) {
                    contain = true
                }
            }
            if (!contain) {
                super.registerActivityLifecycleCallbacks(callback)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}