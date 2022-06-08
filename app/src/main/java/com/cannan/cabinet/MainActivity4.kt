package com.cannan.cabinet

import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Base64
import com.arcsoft.face.FaceInfo
import com.arcsoft.face.enums.DetectFaceOrientPriority
import com.cannan.cabinet.utils.aop.BitmapUtil
import com.cannan.lib.utils.LogUtil
import com.wbliot.arcface.activity.FaceActiveActivity
import com.wbliot.arcface.callback.OnErrorCallback
import com.wbliot.arcface.callback.OnRecognizeCallback
import com.wbliot.arcface.configuration.*
import com.wbliot.arcface.constant.FaceErrorType
import com.wbliot.arcface.face.FaceActive
import com.wbliot.arcface.face.FaceServerManager
import com.wbliot.arcface.model.RecognizeInfo
import com.wbliot.arcface.widget.ViewfinderView
import kotlinx.android.synthetic.main.activity_face_register.*
import kotlinx.android.synthetic.main.activity_main4.*
import kotlinx.android.synthetic.main.activity_main4.faceCameraView
import java.io.File

class MainActivity4 : AppCompatActivity(), OnRecognizeCallback {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main4)

        btn.setOnClickListener{
            FaceServerManager.getInstance().initFaceServer(this)
            faceCameraView.setLifecycleOwner(this)

            faceCameraView.stop()
            val faceConfiguration = FaceServerManager.getInstance().createFaceConfiguration(this, true, this)
            faceCameraView.setConfiguration(faceConfiguration, FaceActive.isActivated(this), true)
            faceCameraView.start()
        }
    }


    /**
     * 返回一个FaceFeatureDataBean集合用于人脸比对
     */
    override fun faceFeatureList(): List<FaceFeatureDataBean> {
        //返回一个FaceFeatureDataBean集合 可自行组合此集合 数据为用于比对的人脸库信息
        return FaceServerManager.getInstance().faceFeatureDataBeanList
    }

    override fun onRecognized(bean: FaceFeatureDataBean, similar: Float, recognizeInfo: RecognizeInfo, nv21: ByteArray, width: Int, height: Int): String {
        LogUtil.e("0000",  bean.getData<Any>().toString())
        LogUtil.e("1111", bean.dataClass.toString())
        return bean.getData()
    }

}