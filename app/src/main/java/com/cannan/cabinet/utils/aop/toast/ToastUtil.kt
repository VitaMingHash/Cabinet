package com.cannan.cabinet.utils.aop.toast

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.core.content.ContextCompat
import com.cannan.cabinet.R
import com.google.android.material.snackbar.Snackbar

/**
 * @author Ming
 * 2022/6/9
 *
 */
object ToastUtil {
    lateinit var toast: Toast

    fun create(type: ToastType, content: String, context: Context) {
        if (::toast.isInitialized) {
            toast.cancel()
        }
        toast = Toast(context)
        var view = View.inflate(context, R.layout.toast_layout, null)
        var dialog_ll = view.findViewById<LinearLayout>(R.id.dialog_ll)
        var toast_img = view.findViewById<ImageView>(R.id.toast_img)
        var toast_tv = view.findViewById<TextView>(R.id.toast_tv)
        when (type) {
            ToastType.COMMON -> {
                toast_img.visibility = View.GONE
            }
            ToastType.TRUE -> {
                toast_img.visibility = View.VISIBLE
                toast_img.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.mipmap.success_icon
                    )
                )
            }
            ToastType.FALSE -> {
                toast_img.visibility = View.VISIBLE
                toast_img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.err_icon))
            }
        }
        var lp = dialog_ll.layoutParams as LinearLayout.LayoutParams
        lp.height = 80
        dialog_ll.layoutParams = lp
        toast_tv.text = content
        toast.view = view
        toast.duration = Toast.LENGTH_LONG
        toast.setGravity(Gravity.BOTTOM or Gravity.RIGHT, 0, 80)
        toast.show()

    }
}