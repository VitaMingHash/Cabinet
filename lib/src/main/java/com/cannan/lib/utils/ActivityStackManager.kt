package com.cannan.lib.utils

import android.app.Activity
import com.cannan.lib.threadpool.Pool
import java.util.*

/**
 * @author Ming
 * 2022/5/6
 * Activity管理类
 */
class ActivityStackManager {
    companion object {
        private var activityStack: Stack<Activity> = Stack()
        val instance: ActivityStackManager by lazy(mode = LazyThreadSafetyMode.SYNCHRONIZED) {
            ActivityStackManager()
        }
    }

    /**
     * 压入
     */
    fun addActivity(activity: Activity) {
        activityStack.apply {
            if (!this.contains(activity)) this.add(activity)
        }
    }

    /**
     * 销毁顶部Activity
     */
    fun removeActivity() {
        removeActivity(activityStack.lastElement())
    }

    /**
     * 销毁指定Activity
     */
    fun removeActivity(activity: Activity) {
        if (activity == null) return
        activityStack.remove(activity)
        if (activity.isFinishing) return
        activity.finish()
    }

    /**
     * 销毁指定Activity
     */
    fun removeActivity(clazz: Class<*>) {
        if (clazz == null) return
        activityStack.forEach {
            if (it.javaClass == clazz) {
                it.finish()
            }
        }
    }

    /**
     * 返回顶部Activity
     */
    fun currentActivity(): Activity? {
        if (activityStack == null || activityStack.empty()) return null
        return activityStack.lastElement()
    }

    /**
     * 是否包含Activity
     */
    fun containActivity(activity: Activity): Boolean {
        if (activityStack == null || activityStack.empty()) return false
        activityStack.forEach {
            if (it == activity) return true
        }
        return false
    }

    /**
     * 是否包含Activity
     */
    fun containActivity(clazz: Class<*>): Boolean {
        if (activityStack == null || activityStack.empty()) return false
        activityStack.forEach {
            if (it.javaClass == clazz) return true
        }
        return false
    }

    /**
     * 除了该Activity移除所有
     */
    fun removeAllActivity(activity: Activity) {
        var list = mutableListOf<Activity>()
        activityStack.forEach {
            if (it != activity) {
                list.add(it)
            }
        }
        list.forEach {
            activityStack.remove(it)
        }
    }

    /**
     * 是否展示在前台
     */
    fun isShowing(): Activity? {
        if (activityStack == null || activityStack.empty()) return null
        activityStack.forEach {
            try {
                val isResumed = it.javaClass.getMethod("isResumed")
                val resumed = isResumed.invoke(it, *arrayOf()) as Boolean
                if (resumed) return it
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return null
    }

}