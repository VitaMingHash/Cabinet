package com.cannan.lib.utils

import android.app.ActivityManager
import android.content.Context

/**
 * @author Ming
 * 2022/7/11
 *
 */
class ServiceUtil {
    companion object {
        fun isServiceRunning(context: Context, className: String): Boolean {
            var isRunning = false
            var activityManager =
                context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
            var seviceList = activityManager.getRunningServices(200)
            if (seviceList.size <= 0) {
                return false
            }
            for (index in 0..seviceList.size) {
                LogUtil.e("0000", seviceList.size)
                if (seviceList[index].service.className == className) {
                    LogUtil.e("1111", seviceList[index].service.className)
                    isRunning = true
                    break
                }
            }
            return isRunning
        }
    }
}