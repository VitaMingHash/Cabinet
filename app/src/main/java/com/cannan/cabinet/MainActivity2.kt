package com.cannan.cabinet

import android.content.Intent
import android.os.Bundle
import android.util.Base64
import androidx.appcompat.app.AppCompatActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.wbliot.arcface.activity.FaceActiveActivity
import com.wbliot.arcface.face.FaceActive
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
import kotlinx.android.synthetic.main.activity_main2.*

class MainActivity2 : AppCompatActivity() {
    var position = 1
    var byte1 = ByteArray(1024 * 3)
    var byte2 = ByteArray(1024 * 3)
    var byte3 = ByteArray(1024 * 3)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        //指纹
        ZKFingerEntrance.getInstance().init(this)
        ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
            //it为指纹字节信息 byte[] 自行处理保存
            LogUtil.e("成功${position}")
            if (position == 1) {
                byte1 = it
                position++
                MainLooper.runOnUiThread {
                    tv.text = "再录入两次"
                }
            } else if (position == 2) {
                byte2 = it
                position++
                MainLooper.runOnUiThread {
                    tv.text = "再录入一次"
                }
            } else if (position == 3) {
                byte3 = it
                var byte = ByteArray(1024 * 3)
                var mergeNum = ZKFingerService.merge(byte1, byte2, byte3, byte)
                var result = ZKFingerService.save(byte, "001")
                if (result == 0) {
                    val strFeature = Base64.encodeToString(byte, 0, mergeNum, Base64.NO_WRAP)
                    add(strFeature)
                }
                MainLooper.runOnUiThread {
                    tv.text = "录入成功"
                }
            } else if (position == 4) {
                val bufids = ByteArray(256)
                ZKFingerService.identify(it, bufids, 70, 1)
                val strRes = String(bufids).split("\t".toRegex()).toTypedArray()
                MainLooper.runOnUiThread {
//                    tv.text = DtUtil.converToString(strRes)
                }
                LogUtil.e("1111", strRes)
            }
        }

        //人脸


        btn.clickSingle() {
            position = 4
        }

        btn1.clickSingle {
            ZKFingerEntrance.getInstance().startCapture()
        }

        btn3.clickSingle {
            ZKFingerEntrance.getInstance().stopCapture()
            ZKFingerEntrance.getInstance().close()
            startActivity(Intent(this, SplashActivity::class.java))
        }
    }

    fun add(str: String) {
        var user = UserBean(username.text.toString(), "管理员", 1, 1, pwd.text.toString(), true, "123", str, System.currentTimeMillis(), System.currentTimeMillis(), "123", "123","")
        user.codeName = "001"
        var userDao = Bs.instance.getUserDao()
        userDao.insert(user)
    }
}