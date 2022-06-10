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
class EmptyFragment(var code: Int, var callBack: LifecycleCallBack) : Fragment() {
    override fun onResume() {
        super.onResume()
        LogUtil.e("onResume")
        callBack.onStart()
    }

    override fun onPause() {
        super.onPause()
        LogUtil.e("onPause")
        callBack.onPause()
    }


    override fun onDestroy() {
        callBack.onDestory(code)
        super.onDestroy()
        LogUtil.e("onDestroy")

    }
}