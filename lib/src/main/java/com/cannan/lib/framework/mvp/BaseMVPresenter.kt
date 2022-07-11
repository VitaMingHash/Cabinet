package com.cannan.lib.framework.mvp

import android.util.Log
import androidx.lifecycle.LifecycleOwner
import com.cannan.lib.utils.LogUtil
import java.lang.ref.WeakReference
import java.lang.reflect.ParameterizedType

/**
 * @author Ming
 * 2022/5/6
 *
 */
open class BaseMVPresenter<V : LifecycleOwner, M : IModel> {
    var v: V? = null
    var m: M? = null
    private var mViewRef: WeakReference<LifecycleOwner>? = null

    fun attachView(owner: LifecycleOwner) {
        initVM()
        mViewRef = WeakReference(owner)
        v = mViewRef?.get() as V
        m?.v = v
    }

    fun detachView() {
        if (mViewRef != null) {
            mViewRef?.clear()
        }
        mViewRef = null
        v = null
        m = null
    }


    private fun initVM() {
        try {
            val superclass = javaClass.genericSuperclass
            var parameterizedType: ParameterizedType?
            if (superclass is ParameterizedType) {
                parameterizedType = superclass
                val typeArray = parameterizedType!!.actualTypeArguments
                if (typeArray.isNullOrEmpty()) {
                    return
                }
                m = (typeArray[1] as Class<M>).newInstance()
            } else {
                return
            }
        } catch (e: Exception) {
            Log.e("genericity error", e.toString())
            return
        }
    }

}