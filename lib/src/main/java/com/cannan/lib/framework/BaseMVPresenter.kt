package com.cannan.lib.framework

import android.util.Log
import androidx.lifecycle.LifecycleOwner
import java.lang.ref.WeakReference
import java.lang.reflect.ParameterizedType

/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BaseMVPresenter<M : IModel> {
    var v: LifecycleOwner? = null
    var model: M? = null
    private var mViewRef: WeakReference<LifecycleOwner>? = null

    init {
        model = getInstanceM()
    }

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


    private fun getInstanceM(): M? {
        return try {
            val superclass = javaClass.genericSuperclass
            var parameterizedType: ParameterizedType? = null
            if (superclass is ParameterizedType) {
                parameterizedType = superclass
                val typeArray = parameterizedType!!.actualTypeArguments
                if (typeArray != null && typeArray.size > 0) {
                    val clazz = typeArray[0] as Class<M>
                    clazz.newInstance()
                } else {
                    null
                }
            } else {
                null
            }
        } catch (e: Exception) {
            Log.e("genericity error", e.toString())
            null
        }
    }

}