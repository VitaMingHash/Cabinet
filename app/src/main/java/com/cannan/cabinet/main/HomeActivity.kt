package com.cannan.cabinet.main

import android.app.AlertDialog
import android.content.Intent
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import kotlinx.android.synthetic.main.activity_home.*

class HomeActivity : BaseActivity() {
    override fun getLayoutId(): Int {
        return R.layout.activity_home
    }

    override fun initView() {


    }

    override fun initData() {
        btn.clickSingle {
            startActivity(Intent(this, VerifyActivity::class.java))
        }
    }


    fun dialogCreate() {
        var builder = AlertDialog.Builder(this, R.style.dialog_style)
        var dialog = builder.create()
        dialog?.window?.setGravity(Gravity.RIGHT or Gravity.TOP)
        var view = View.inflate(this, R.layout.dialog_common, null)
        var ll = view?.findViewById<LinearLayout>(R.id.dialog_ll)
        dialog.setView(view)
        dialog.show()
        var lp = ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 2920
        lp.height = 2920
        ll.layoutParams = lp
    }
}