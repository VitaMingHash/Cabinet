package com.cannan.lib.utils

import android.content.Context
import android.content.res.Resources.NotFoundException
import android.widget.Toast
import androidx.annotation.StringRes

/**
 * @author Ming
 * 2022/5/7
 *
 */
class ToastCommonUtil {
    private var toast: Toast? = null

    fun shortToast(context: Context, any: Any) {
        toastInternal(context, any, Toast.LENGTH_SHORT)
    }

    fun longToast(context: Context, any: Any) {
        toastInternal(context, any, Toast.LENGTH_LONG)
    }


    private fun toastInternal(context: Context, any: Any, toastType: Int) {
        MainLooper.runOnUiThread {
            if (toast != null) {
                toast?.cancel()
            }
            toast = Toast.makeText(context, DtUtil.converToString(any), toastType)
            toast?.show()
        }
    }

}