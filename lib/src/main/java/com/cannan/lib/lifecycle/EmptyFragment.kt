package com.cannan.lib.lifecycle

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/4/29
 * 空白Fragment
 *
 */
class EmptyFragment(var callBack: LifecycleCallBack) : Fragment() {
    override fun onResume() {
        super.onResume()
        callBack.onStart()
    }

    override fun onPause() {
        super.onPause()
        callBack.onPause()
    }


    override fun onDestroy() {
        super.onDestroy()
        callBack.onDestory(activity as FragmentActivity)
    }
}