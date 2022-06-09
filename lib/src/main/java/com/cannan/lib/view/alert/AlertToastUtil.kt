package com.cannan.lib.view.alert

import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import com.cannan.lib.R
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/7
 *
 */
class AlertToastUtil {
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

    /**
     * 布局Toast
     */
    fun alert(context: Context){
        if (toast != null) {
            toast?.cancel()
        }
        toast = Toast(context)
        val view = LayoutInflater.from(context).inflate(R.layout.toast_layout, null)
        val toast_rl = view.findViewById<View>(R.id.toast_rl) as RelativeLayout
        val lp = toast_rl.getLayoutParams()
        lp.width = 400
        lp.height = 400
        toast_rl.setLayoutParams(lp)
        toast?.setView(view)
        toast?.setGravity(Gravity.CENTER, 0, 0)
        toast?.show()
    }

}