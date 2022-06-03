package com.cannan.cabinet.login.activity

import android.content.Intent
import android.util.Base64
import android.view.Gravity
import android.view.WindowManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.FINGER_CODE
import com.cannan.cabinet.R
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
import kotlinx.android.synthetic.main.activity_drugmsg.*
import kotlinx.android.synthetic.main.activity_finger_register.*

/**
 * @author Ming
 * 2022/6/2
 *
 */
class FingerRegisterActivity : BaseActivity() {
    var time = 1
    var code = ""
    var byte1 = ByteArray(1024 * 3)
    var byte2 = ByteArray(1024 * 3)
    var byte3 = ByteArray(1024 * 3)

    override fun getLayoutId(): Int? {
        return R.layout.activity_finger_register
    }

    override fun initView() {
        code = intent.getStringExtra(DATA) as String
    }

    override fun initData() {
        initFinger()
        changeWindow()
    }

    private fun changeWindow() {
        var win = this.window
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 440
        lp.height = 382
        lp.gravity = Gravity.CENTER
        win.setAttributes(lp)
    }

    private fun initFinger() {
        ZKFingerEntrance.getInstance().init(this)
        ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
            if (time == 1) {
                byte1 = it
                time++
                MainLooper.runOnUiThread {
                    tv.text = "再录入两次"
                }
            } else if (time == 2) {
                byte2 = it
                time++
                MainLooper.runOnUiThread {
                    tv.text = "再录入一次"
                }
            } else if (time == 3) {
                byte3 = it
                var byte = ByteArray(1024 * 3)
                var mergeNum = ZKFingerService.merge(byte1, byte2, byte3, byte)
                var result = ZKFingerService.save(byte, code)
                if (result == 0) {
                    val strFeature = Base64.encodeToString(byte, 0, mergeNum, Base64.NO_WRAP)
                    saveFingerToken(strFeature)
                }
                MainLooper.runOnUiThread {
                    tv.text = "录入成功"
                }
            }
        }
    }

    private fun saveFingerToken(token: String) {
        var intent = Intent()
        intent.putExtra(DATA, token)
        setResult(FINGER_CODE, intent)
        finish()
    }

}