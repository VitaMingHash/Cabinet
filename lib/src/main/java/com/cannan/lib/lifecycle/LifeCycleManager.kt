package com.cannan.lib.lifecycle

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager

/**
 * @author Ming
 * 2022/4/29
 * 生命周期管理类
 */
class LifeCycleManager {
    val TAG = "com.cannan.lib.lifecycle.LifeCycleManager"

    companion object {
        private var lifeCycleMap = mutableMapOf<Int, MutableList<LifecycleCallBack>>()
    }

    /**
     * 默认声明周期监听用于清空Map
     */
    private val defaultLifecycleCallBack = object : LifecycleCallBack {
        override fun onStart() {
        }

        override fun onPause() {
        }

        override fun onDestory(code: Int) {
            lifeCycleMap.remove(code)
        }
    }


    /**
     * 设置生命周期监听
     */
    fun createEmptyFragment(activity: FragmentActivity, callBack: LifecycleCallBack) {
        if (lifeCycleMap[activity.hashCode()] == null) {
            lifeCycleMap[activity.hashCode()] = mutableListOf(callBack)
            activity.supportFragmentManager.beginTransaction()
                .add(EmptyFragment(activity.hashCode(), callBack), TAG).commit()
        } else {
            if (lifeCycleMap[activity.hashCode()]!!.contains(callBack)) {
                return
            }
            lifeCycleMap[activity.hashCode()]!!.add(callBack)
            setLifecycleCallBack(
                activity.supportFragmentManager.fragments,
                lifeCycleMap[activity.hashCode()]!!
            )
        }
    }

    /**
     * 设置生命周期监听
     */
    fun createEmptyFragment(fragment: Fragment, callBack: LifecycleCallBack) {
        if (lifeCycleMap[fragment.hashCode()] == null) {
            lifeCycleMap[fragment.hashCode()] = mutableListOf(callBack)
            fragment.childFragmentManager.beginTransaction()
                .add(EmptyFragment(fragment.hashCode(), callBack), TAG).commit()
        } else {
            if (lifeCycleMap[fragment.hashCode()]!!.contains(callBack)) {
                return
            }
            lifeCycleMap[fragment.hashCode()]!!.add(callBack)
            setLifecycleCallBack(
                fragment.childFragmentManager.fragments,
                lifeCycleMap[fragment.hashCode()]!!
            )
        }
    }

    private fun setLifecycleCallBack(
        fragments: List<Fragment>,
        lifecycleCallBackList: MutableList<LifecycleCallBack>
    ) {
        val iterator = fragments.iterator()
        while (iterator.hasNext()) {
            val it = iterator.next()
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

                    override fun onDestory(code: Int) {
                        lifecycleCallBackList.forEach {
                            it.onDestory(code)
                            defaultLifecycleCallBack.onDestory(code)
                        }
                    }
                }
            }
        }
    }

}