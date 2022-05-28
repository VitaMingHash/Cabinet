package com.cannan.lib.framework

import androidx.lifecycle.LifecycleOwner
import java.lang.ref.WeakReference

/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BasePresenter {
    var v: LifecycleOwner? = null
    private var mViewRef: WeakReference<LifecycleOwner>? = null

    fun attachView(view: LifecycleOwner) {
        mViewRef = WeakReference(view)
        v = if (mViewRef != null) mViewRef!!.get() else null
    }

    fun detachView() {
        if (mViewRef != null) {
            mViewRef?.clear()
        }
        mViewRef = null
        v = null
    }

}