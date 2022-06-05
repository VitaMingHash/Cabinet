package com.cannan.cabinet.login.activity

import android.content.Intent
import android.util.Base64
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import com.cannan.cabinet.*
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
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
                finger1Move()
                byte1 = it
                time++
                MainLooper.runOnUiThread {
                    tv.text = "请继续放置手指以获取边缘指纹"
                }
            } else if (time == 2) {
                finger2Move()
                byte2 = it
                time++
                MainLooper.runOnUiThread {
                    tv.text = "请继续放置手指以获取边缘指纹"
                }
            } else if (time == 3) {
                finger3Move()
                byte3 = it
                var byte = ByteArray(1024 * 3)
                var mergeNum = ZKFingerService.merge(byte1, byte2, byte3, byte)
                var result = ZKFingerService.save(byte, code)
                if (result == 0) {
                    val strFeature = Base64.encodeToString(byte, 0, mergeNum, Base64.NO_WRAP)
                    saveFingerToken(strFeature)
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

    private fun finger1Move() {
        finger_fl1.animate().translationY(120f).setDuration(2000).start()
        poolMain(2000){
            fingerrl1.visibility = View.GONE
            fingerrl2.visibility = View.VISIBLE
        }
    }

    private fun finger2Move() {
        finger_fl2.animate().translationY(120f).setDuration(2000).start()
        poolMain(2000){
            fingerrl2.visibility = View.GONE
            fingerrl3.visibility = View.VISIBLE
        }
    }

    private fun finger3Move() {
        finger_fl3.animate().translationY(120f).setDuration(2000).start()
        poolMain(2000){
            fingerrl2.visibility = View.GONE
            fingerrl3.visibility = View.VISIBLE
        }
    }
}