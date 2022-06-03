package com.cannan.cabinet.login.activity

import android.view.Gravity
import android.view.WindowManager
import com.cannan.cabinet.R
import com.cannan.lib.framework.BaseActivity

/**
 * @author Ming
 * 2022/6/2
 *
 */
class FingerRegisterActivity :BaseActivity(){
    override fun getLayoutId(): Int? {
        return R.layout.activity_finger_register
    }

    override fun initView() {

    }

    override fun initData() {
        changeWindow()
    }

    private fun changeWindow() {
        var win = this.window
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 440
        lp.height = 382
        lp.gravity = Gravity.RIGHT
        win.setAttributes(lp)
    }
}