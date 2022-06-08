package com.cannan.cabinet.login.activity

import android.content.Intent
import android.graphics.BitmapFactory
import android.util.Base64
import com.arcsoft.face.FaceInfo
import com.cannan.cabinet.*
import com.cannan.cabinet.utils.aop.BitmapUtil
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.wbliot.arcface.activity.FaceActiveActivity
import com.wbliot.arcface.callback.OnRecognizeCallback
import com.wbliot.arcface.configuration.FaceFeatureDataBean
import com.wbliot.arcface.databinding.ActivityFaceActiveBinding
import com.wbliot.arcface.face.FaceActive
import com.wbliot.arcface.face.FaceServerManager
import com.wbliot.arcface.model.RecognizeInfo
import kotlinx.android.synthetic.main.activity_face_register.*
import kotlinx.android.synthetic.main.activity_face_register.faceCameraView
import kotlinx.android.synthetic.main.activity_main4.*
import java.io.File

/**
 * @author Ming
 * 2022/6/6
 *
 */
class FaceRegisterActivity : BaseActivity(), OnRecognizeCallback {
    var code = ""

    override fun getLayoutId(): Int? {
        return R.layout.activity_face_register
    }

    override fun initView() {
        code = intent.getStringExtra(DATA) as String
    }

    override fun initData() {
        FaceServerManager.getInstance().initFaceServer(this)
        faceCameraView.setLifecycleOwner(this)
        if (!FaceActive.isActivated(this)) {
            startActivity(Intent(this, FaceActiveActivity::class.java))
        }
        faceCameraView.stop()
        val faceConfiguration = FaceServerManager.getInstance().createFaceConfiguration(this, false, this)
        faceCameraView.setConfiguration(faceConfiguration, FaceActive.isActivated(this), true)
        faceCameraView.start()
    }


    /**
     * 获取到人脸信息时会有此回调 通常用于人脸录入 捕捉到人脸进行特征的保存和图片保存
     */
    override fun onGetFaceFeature(faceId: Int, faceInfo: FaceInfo, feature: ByteArray, recognizeInfo: RecognizeInfo, nv21: ByteArray, width: Int, height: Int) {
        super.onGetFaceFeature(faceId, faceInfo, feature, recognizeInfo, nv21, width, height)
        //捕捉到人脸  进行特征和照片保存 在进行保存操作时自行标记该回调不要一直执行 注意此回调在子线程
        //bitmap拍照得到的图片 自行保存上传
        val bitmap = FaceServerManager.getInstance().getHeaderBitmap(nv21, width, height, faceInfo)
        val fileName = BitmapUtil.saveImageToGallery(this, bitmap)
        val strFeature = Base64.encodeToString(feature, 0, feature.size, Base64.NO_WRAP)

        var bean = Bs.instance.getUserDao().getUser()
        bean.faceToken = strFeature
        Bs.instance.getUserDao().update(bean)

        faceCameraView.stop()
        saveFaceToken(strFeature, fileName)
        //添加到人脸特征集合用于比对 此集合和数据可自行维护
        FaceServerManager.getInstance().addFaceFeatureDataBean(code, FaceFeatureDataBean(code, feature))
    }

    override fun faceFeatureList(): List<FaceFeatureDataBean> {
        return FaceServerManager.getInstance().faceFeatureDataBeanList
    }

    private fun saveFaceToken(token: String, fileName: String) {
        var intent = Intent()
        intent.putExtra(DATA, token)
        intent.putExtra(DATA2, fileName)
        setResult(FINGER_CODE, intent)
        finish()
    }


    override fun onDestroy() {
        super.onDestroy()
        faceCameraView.destroy()
    }

}