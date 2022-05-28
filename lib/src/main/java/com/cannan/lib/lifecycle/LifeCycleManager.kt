package com.cannan.lib.lifecycle

import androidx.fragment.app.FragmentActivity
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/4/29
 * 生命周期管理类
 */
class LifeCycleManager {

    companion object {
        private var lifeCycleMap = mutableMapOf<Int, MutableList<LifecycleCallBack>>()
    }

    /**
     * 默认声明周期监听用于清空Map
     */
    private val defaultLifecycleCallBack = object :LifecycleCallBack{
        override fun onStart() {
        }

        override fun onPause() {
        }

        override fun onDestory(activity: FragmentActivity) {
            lifeCycleMap.remove(activity.hashCode())
        }
    }


    /**
     * 设置生命周期监听
     */
    fun createEmptyFragment(activity: FragmentActivity, callBack: LifecycleCallBack) {
        if (lifeCycleMap[activity.hashCode()] == null) {
            lifeCycleMap[activity.hashCode()] = mutableListOf(callBack)
            activity.supportFragmentManager.beginTransaction().replace(android.R.id.content, EmptyFragment(callBack)).commit()
        } else {
            if (lifeCycleMap[activity.hashCode()]!!.contains(callBack)) {
                return
            }
            lifeCycleMap[activity.hashCode()]!!.add(callBack)
            setLifecycleCallBack(activity, lifeCycleMap[activity.hashCode()]!!)
        }
    }

    private fun setLifecycleCallBack(activity: FragmentActivity, lifecycleCallBackList: MutableList<LifecycleCallBack>) {
        activity.supportFragmentManager.fragments.forEach {
            if (it is EmptyFragment) {
                it.callBack = object : LifecycleCallBack {
                    override fun onStart() {
                        lifecycleCallBackList.forEach {
                            it.onStart()
                        }
                    }
                    override fun onPause() {
                        lifecycleCallBackList.forEach {
                            it.onPause()
                        }
                    }
                    override fun onDestory(activity: FragmentActivity) {
                        lifecycleCallBackList.forEach {
                            it.onDestory(activity)
                            defaultLifecycleCallBack.onDestory(activity)
                        }
                    }
                }
                return@forEach
            }
        }
    }
}