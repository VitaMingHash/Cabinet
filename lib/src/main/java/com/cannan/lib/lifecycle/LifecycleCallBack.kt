package com.cannan.lib.lifecycle

import androidx.fragment.app.FragmentActivity

/**
 * @author Ming
 * 2022/4/29
 * 生命周期回调
 */
interface LifecycleCallBack {
    fun onStart()
    fun onPause()
    fun onDestory(activity: FragmentActivity)
}