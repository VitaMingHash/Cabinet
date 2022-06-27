package com.cannan.cabinet.login.activity

import android.content.BroadcastReceiver
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbManager
import android.util.Base64
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import com.cannan.cabinet.*
import com.cannan.cabinet.main.SplashActivity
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
    var unRegisted = false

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
        pool(500) {
            ZKFingerEntrance.getInstance().startCapture()
            ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
                if (time == 1) {
                    byte1 = it
                    time++
                    MainLooper.runOnUiThread {
                        finger1Move()
                        tv.text = "请继续放置手指以获取边缘指纹"
                    }
                    LogUtil.e("第一次指纹", it.size)
                } else if (time == 2) {
                    byte2 = it
                    time++
                    MainLooper.runOnUiThread {
                        finger2Move()
                        tv.text = "请继续放置手指以获取边缘指纹"
                    }
                    LogUtil.e("第二次指纹", it.size)
                } else if (time == 3) {
                    byte3 = it
                    var byte = ByteArray(1024 * 3)
                    var mergeNum = ZKFingerService.merge(byte1, byte2, byte3, byte)
                    var result = ZKFingerService.save(byte, code)
                    MainLooper.runOnUiThread {
                        finger3Move()
                    }
                    ZKFingerEntrance.getInstance().stopCapture()
                    ZKFingerEntrance.getInstance().close()
                    ZKFingerService.free()
                    unRegister()
                    pool(1000) {
                        if (result == 0) {
                            val strFeature =
                                Base64.encodeToString(byte, 0, mergeNum, Base64.NO_WRAP)
                            saveFingerToken(strFeature)
                        }
                    }
                    LogUtil.e("第三次指纹", it.size)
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
        finger_fl1.animate().translationY(120f).setDuration(1000).start()
        poolMain(1000) {
            fingerrl1.visibility = View.GONE
            fingerrl2.visibility = View.VISIBLE
            SplashActivity.mTts?.startSpeaking("录入第一次指纹",null)
        }
    }

    private fun finger2Move() {
        finger_fl2.animate().translationY(120f).setDuration(1000).start()
        poolMain(1000) {
            fingerrl2.visibility = View.GONE
            fingerrl3.visibility = View.VISIBLE
            SplashActivity.mTts?.startSpeaking("录入第二次指纹",null)
        }
    }

    private fun finger3Move() {
        finger_fl3.animate().translationY(120f).setDuration(1000).start()
        poolMain(1000) {
            fingerrl2.visibility = View.GONE
            fingerrl3.visibility = View.VISIBLE
            SplashActivity.mTts?.startSpeaking("录入第三次指纹",null)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unRegister()
    }

    private fun unRegister() {
        if (unRegisted) {
            return
        }
        unRegisted = true
        var field = ZKFingerEntrance::class.java.getDeclaredField("mUsbReceiver")
        field.isAccessible = true
        var mUsbReceiver = field.get(ZKFingerEntrance.getInstance()) as BroadcastReceiver
        try {
            unregisterReceiver(mUsbReceiver)
        } catch (e: Exception) {
            LogUtil.e("1111", e)
        }
    }
}