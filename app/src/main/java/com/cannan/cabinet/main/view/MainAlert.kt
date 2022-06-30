package com.cannan.cabinet.main.view

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Environment
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.cannan.cabinet.R
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.main.activity.ChangePwdActivity
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_main.*
import java.io.File

/**
 * @author Ming
 * 2022/6/9
 *
 */
object MainAlert {
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout

    fun showInner(context: MainActivity): MainAlert {
        var builder = AlertDialog.Builder(context, R.style.dialog_style2)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_main_check_util_layout, null)
        dialog_ll = view.findViewById<LinearLayout>(R.id.dialog_ll)
        var change = view.findViewById<LinearLayout>(R.id.change)
        var head_img = view.findViewById<ImageView>(R.id.head_img)
        var back = view.findViewById<LinearLayout>(R.id.back)
        var name = view.findViewById<TextView>(R.id.name)
        var position_img = view.findViewById<ImageView>(R.id.position_img)
        var username = view.findViewById<TextView>(R.id.username)
        name.text = MainActivity.userBean?.name
        username.text = "用户名 ${MainActivity.userBean?.userName}"
        if (MainActivity.userBean?.role == 1) {
            position_img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.admin_icon))
        } else {
            position_img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.user_icon))
        }

        val appDir = File(
            context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
                .toString() + "/" + MainActivity.userBean?.headImg
        )
        if (appDir.exists()) {
            Glide.with(context).load(appDir).into(head_img)
        }

        change.clickSingle {
            context.startActivity(Intent(context, ChangePwdActivity::class.java))
            dialog.dismiss()
        }
        back.clickSingle {
            dialog.dismiss()
            AlertUtil.Builder(context)
                .setTitle("提示")
                .setContent("退出系统后将需要重新验证登录，是否确认退出？")
                .setLeft("取消")
                .setRight("退出")
                .setLeftClickListener {
                    it.dismiss()
                }
                .setRightClickListener {
                    it.dismiss()
                    MainActivity.userBean = null
                    context.mainHint()
                    context.login()
                }
                .build()
                .show()

        }
        dialog.setView(view)
        return this
    }

    fun show() {
        val window = dialog.window
        window!!.setGravity(Gravity.TOP or Gravity.LEFT)
        val attr = window.attributes
        attr.x = 764
        attr.y = 75
        window.setDimAmount(0f)
        window.setAttributes(attr)
        dialog.show()
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 240
        lp.height = 212
        dialog_ll.layoutParams = lp
    }
}