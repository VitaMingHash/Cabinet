package com.cannan.cabinet.utils.aop.toast

import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.widget.*
import androidx.core.content.ContextCompat
import com.cannan.cabinet.R
import com.cannan.lib.threadpool.Pool
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/6/9
 *
 */
object ToastUtil {
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout
    lateinit var dismissFuture: ScheduledFuture<*>
    var time: Long = 0


    fun create(type: ToastType, content: String, context: Context) {
        if (::dialog.isInitialized && dialog.isShowing) {
            if (::dismissFuture.isInitialized) {
                dismissFuture.cancel(false)
            }
            dialog.dismiss()
            Pool.instance.scheduleMain(800) {
                createInner(type, content, context)
            }
        } else {
            time = System.currentTimeMillis()
            createInner(type, content, context)
        }
    }

    private fun createInner(type: ToastType, content: String, context: Context) {
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.toast_layout, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        val toast_img = view.findViewById<ImageView>(R.id.toast_img)
        val toast_tv = view.findViewById<TextView>(R.id.toast_tv)
        when (type) {
            ToastType.COMMON -> {
                toast_img.visibility = View.VISIBLE
                toast_img.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.mipmap.toast_common
                    )
                )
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
        toast_tv.text = content
        dialog.setView(view)
        show()
    }

    private fun show() {
        if (dialog.isShowing) {
            return
        }
        val window = dialog.window
        window!!.setGravity(Gravity.BOTTOM or Gravity.RIGHT)
        window.setWindowAnimations(R.style.dialog_bottom_right)
        val attr = window.attributes
        window.setDimAmount(0f)
        attr.flags = WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
        window.setAttributes(attr)
        dialog.show()
        dismissFuture = Pool.instance.scheduleMain(2800) {
            if (dialog != null && dialog.isShowing) {
                dialog.dismiss()
            }
        }
    }


}