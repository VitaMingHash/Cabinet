package com.cannan.lib.utils

import android.os.Handler
import android.os.Looper

/**
 * @author Ming
 * 4/28/22
 * 切换到主线程
 */
class MainLooper (looper: Looper?) : Handler(looper!!) {
    companion object {
        private val instance: MainLooper by lazy(mode = LazyThreadSafetyMode.SYNCHRONIZED) {
            MainLooper(Looper.getMainLooper())
        }
        fun runOnUiThread(runnable: Runnable) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run()
            } else {
                instance.post(runnable)
            }
        }


    }
}