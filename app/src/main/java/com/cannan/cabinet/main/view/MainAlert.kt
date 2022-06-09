package com.cannan.cabinet.main.view

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.activity.ChangePwdActivity
import com.cannan.lib.clickSingle

/**
 * @author Ming
 * 2022/6/9
 *
 */
object MainAlert {
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout

    fun showInner(context: Context): MainAlert {
        var builder = AlertDialog.Builder(context, R.style.dialog_style2)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_main_check_util_layout, null)
        dialog_ll = view.findViewById<LinearLayout>(R.id.dialog_ll)
        var change = view.findViewById<LinearLayout>(R.id.change)
        var back = view.findViewById<LinearLayout>(R.id.back)
        change.clickSingle {
            context.startActivity(Intent(context as MainActivity, ChangePwdActivity::class.java))
        }
        back.clickSingle {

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