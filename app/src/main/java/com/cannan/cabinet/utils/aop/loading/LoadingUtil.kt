package com.cannan.cabinet.utils.aop.loading

import android.app.AlertDialog
import android.content.Context
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.bumptech.glide.Glide
import com.cannan.cabinet.R
import com.cannan.lib.threadpool.Pool
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/6/15
 *
 */
object LoadingUtil {
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout
    lateinit var disTask: ScheduledFuture<*>

    fun create(type: LoadingType, context: Context): LoadingUtil {
//        dismissTask()
        if (LoadingUtil::dialog.isInitialized && dialog.isShowing) {
            dismiss()
        }
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.loading_util_layout, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        val gif_img = view.findViewById<ImageView>(R.id.gif_img)
        if (type == LoadingType.LOADING) {
            Glide.with(context).load(R.mipmap.loading).into(gif_img)
        } else if (type == LoadingType.COMMON) {
            Glide.with(context).load(R.mipmap.loading_img).into(gif_img)
        }
        dialog.setView(view)
        return this
    }

    fun create(type: LoadingType, context: Context, contentStr: String): LoadingUtil {
//        dismissTask()
        if (LoadingUtil::dialog.isInitialized && dialog.isShowing) {
            dismiss()
        }
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.loading_util_layout, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        val gif_img = view.findViewById<ImageView>(R.id.gif_img)
        val content = view.findViewById<TextView>(R.id.content)
        content.text = contentStr
        if (type == LoadingType.LOADING) {
            Glide.with(context).load(R.mipmap.loading).into(gif_img)
        } else if (type == LoadingType.COMMON) {
            Glide.with(context).load(R.mipmap.loading_img).into(gif_img)
        }
        dialog.setView(view)
        return this
    }


    fun show() {
        dialog.show()
        dialog.setCanceledOnTouchOutside(false)
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 240
        lp.height = 240
        dialog_ll.layoutParams = lp
    }


    fun timeShow() {
        dialog.show()
        dialog.setCanceledOnTouchOutside(false)
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 240
        lp.height = 240
        dialog_ll.layoutParams = lp
        dismissTask()
    }

    fun dismiss() {
        if (LoadingUtil::dialog.isInitialized) {
            dialog.dismiss()
        }
    }

    private fun dismissTask() {
        disTask = Pool.instance.scheduleMain(8000) {
            if (dialog.isShowing) {
                dialog.dismiss()
                disTask.cancel(false)
            }
        }
    }

}