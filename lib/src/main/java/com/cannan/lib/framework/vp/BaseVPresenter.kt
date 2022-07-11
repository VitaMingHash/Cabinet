package com.cannan.lib.framework.vp

import android.util.Log
import androidx.lifecycle.LifecycleOwner
import java.lang.ref.WeakReference
import java.lang.reflect.ParameterizedType

/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BaseVPresenter<V : LifecycleOwner> {
    var v: V? = null
    private var mViewRef: WeakReference<LifecycleOwner>? = null

    fun attachView(owner: LifecycleOwner) {
        mViewRef = WeakReference(owner)
        v = mViewRef?.get() as V
    }

    fun detachView() {
        if (mViewRef != null) {
            mViewRef?.clear()
        }
        mViewRef = null
        v = null
    }
}