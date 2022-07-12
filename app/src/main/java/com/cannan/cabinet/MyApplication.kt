package com.cannan.cabinet

import com.cannan.cabinet.tracking.TrackManager
import com.cannan.cabinet.utils.aop.CrashHandler
import com.cannan.lib.framework.mvc.BaseApplication
import com.tencent.mmkv.MMKV
import kotlin.properties.Delegates

/**
 * @author Ming
 * 2022/5/6
 *
 */
class MyApplication : BaseApplication() {

    companion object {
        var instance: MyApplication by Delegates.notNull()
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        Bs.instance
        MMKV.initialize(this)
        TrackManager.initTrackService()
//        Thread.setDefaultUncaughtExceptionHandler(CrashHandler.getInstance())
    }

}