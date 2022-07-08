package com.cannan.lib.framework.mvp

import android.app.Activity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.LifecycleOwner
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.utils.LogUtil
import java.lang.reflect.ParameterizedType

/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BaseMVPActivity<P : BaseMVPresenter<out LifecycleOwner, out IModel>> :
    BaseActivity() {
    protected var p: P? = null

    private fun initPresenter() {
        p = getInstanceP()
        p?.attachView(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        initPresenter()
        super.onCreate(savedInstanceState)
    }

    private fun getInstanceP(): P? {
        return try {
            val superclass = javaClass.genericSuperclass
            var parameterizedType: ParameterizedType?
            if (superclass is ParameterizedType) {
                parameterizedType = superclass
                val typeArray = parameterizedType.actualTypeArguments
                if (typeArray.isNullOrEmpty()) {
                    null
                }
                val clazz = typeArray[0] as Class<P>
                clazz.newInstance()
            } else {
                null
            }
        } catch (e: Exception) {
            Log.e("genericity error", e.toString())
            null
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        if (p != null) {
            p!!.detachView()
            p = null
        }
    }

}