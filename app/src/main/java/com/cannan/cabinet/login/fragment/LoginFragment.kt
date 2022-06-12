package com.cannan.cabinet.login.fragment

import android.content.BroadcastReceiver
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Base64
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.aop.monitor.Monitor
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.tencent.mmkv.MMKV
import com.wbliot.arcface.activity.FaceActiveActivity
import com.wbliot.arcface.callback.OnRecognizeCallback
import com.wbliot.arcface.configuration.*
import com.wbliot.arcface.face.FaceActive
import com.wbliot.arcface.face.FaceServerManager
import com.wbliot.arcface.model.RecognizeInfo
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
import kotlinx.android.synthetic.main.activity_face_register.*
import kotlinx.android.synthetic.main.login_fragment.*
import kotlinx.android.synthetic.main.login_fragment.faceCameraView
import kotlinx.android.synthetic.main.login_fragment.trl
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/19
 *
 */
class LoginFragment(
    var fragment: MainFragment,
    var list: MutableList<Int>,
    var loginSuccess: (UserBean?) -> Unit
) : BaseFragment(), OnRecognizeCallback {
    lateinit var future: ScheduledFuture<*>
    lateinit var future2: ScheduledFuture<*>
    var fingerUserBean: UserBean? = null
    var faceUserBean: UserBean? = null
    var passwordUserBean: UserBean? = null
    var fingerClick = true
    var pwdLogin = false
    lateinit var back: LinearLayout

    override fun getLayoutId(): Int {
        return R.layout.login_fragment
    }


    override fun initView(view: View, savedInstanceState: Bundle?) {
        back = view.findViewById(R.id.back)
        back.clickSingle {
            parentFragmentManager.popBackStack()
        }
        trl.clickSingle {
            reloadFinger()
            fingerClick = true
        }
        tr2.clickSingle {
            reloadFace()
        }

        see_pwd.clickSingle {
            if (pwd_edit.inputType == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD) {
                pwd_edit.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                see_pwd.setImageDrawable(
                    ContextCompat.getDrawable(
                        activity as MainActivity,
                        R.mipmap.unsee
                    )
                )
            } else if (pwd_edit.inputType == InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD) {
                pwd_edit.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                see_pwd.setImageDrawable(
                    ContextCompat.getDrawable(
                        activity as MainActivity,
                        R.mipmap.see
                    )
                )
            }
            pwd_edit.setSelection(pwd_edit.text.toString().length)
        }

        if (!list.contains(1)) {
            finger_pl.visibility = View.GONE
            finger_view.visibility = View.GONE
        }

        if (!list.contains(2)) {
            face_pl.visibility = View.GONE
            face_view.visibility = View.GONE
        }

        if (!list.contains(0)) {
            pwd_pl.visibility = View.GONE
        }

        login_btn.clickSingle {
//            pool {
//                passwordUserBean = Bs.instance.getUserDao().getUser(username_edit.text.toString(), pwd_edit.text.toString())
//                MainLooper.runOnUiThread {
//                    if (passwordUserBean == null) {
//                        pwd_success.visibility = View.GONE
//                        pwd_err.visibility = View.VISIBLE
//                    } else {
//                        pwd_success.visibility = View.VISIBLE
//                        pwd_err.visibility = View.GONE
//                    }
//                    login()
//                }
//            }
            loginSuccess(null)
        }
    }

    /**
     * 初始化指纹解锁
     */
    @Monitor
    private fun initFinger() {
        ZKFingerEntrance.getInstance().init(context)
        pool(500) {
            ZKFingerEntrance.getInstance().startCapture()
            //指纹解锁
            saveFingerMsg()
            if (!list.contains(2)) {
                ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
                    LogUtil.e("1111", fingerClick)
                    if (fingerClick) {
                        fingerClick = false
                        MainLooper.runOnUiThread {
                            startFinger()
                        }
                        val bufids = ByteArray(256)
                        var identifyNum = ZKFingerService.identify(it, bufids, 70, 1)
                        if (identifyNum > 0) {
                            val strRes = String(bufids).split("\t".toRegex()).toTypedArray()
                            fingerUserBean = Bs.instance.getUserDao().getUser(strRes[0])
                            poolMain(1900) {
                                successFinger()
                                if (!pwdLogin && username_edit.text.toString() == "") {
                                    username_edit.setText(fingerUserBean?.userName)
                                }
                                login()
                            }
                        } else {
                            poolMain(1900) {
                                errFinger()
                            }
                        }
                    }
                }
            }
        }
    }

    @Monitor
    private fun initFace() {
        FaceServerManager.getInstance().initFaceServer(activity)
        faceCameraView.setLifecycleOwner(activity)
        saveFaceMsg()
        if (list.contains(2)) {
            startFace()
            if (!FaceActive.isActivated(activity as MainActivity)) {
                activity?.startActivity(Intent(activity, FaceActiveActivity::class.java))
            }
            faceCameraView.stop()
            val faceConfiguration =
                FaceServerManager.getInstance().createFaceConfiguration(activity, true, this)
            faceCameraView.setConfiguration(faceConfiguration, true, true)
            faceCameraView.start()
        }
    }

    /**
     * 识别到匹配的人脸信息会有此回调
     */
    override fun onRecognized(
        bean: FaceFeatureDataBean,
        similar: Float,
        recognizeInfo: RecognizeInfo,
        nv21: ByteArray,
        width: Int,
        height: Int
    ): String {
        poolMain(1900) {
            successFace()
            pool {
                faceUserBean = Bs.instance.getUserDao().getUser(bean.getData())
                MainLooper.runOnUiThread {
                    stopFace()
                    if (!pwdLogin && username_edit.text.toString() == "") {
                        username_edit.setText(faceUserBean?.userName)
                    }
                    login()
                }
            }
        }
        return bean.getData()
    }


    /**
     * 登录
     */
    fun login() {
        if (passwordUserBean?.userName == "admin" || passwordUserBean?.name == "管理员") {
            loginSuccess(passwordUserBean)
            return
        }
        if (fingerUserBean != null && passwordUserBean != null) {
            poolMain(500) {
                stopFace()
                ZKFingerEntrance.getInstance().stopCapture()
                ZKFingerEntrance.getInstance().close()
                ZKFingerEntrance.getInstance().close()
            }
            if (fingerUserBean.toString() == passwordUserBean.toString()) {
                loginSuccess(fingerUserBean)
            } else {
                loginFailed()
            }
        }
        if (fingerUserBean != null && faceUserBean != null) {
            poolMain(500) {
                stopFace()
                ZKFingerEntrance.getInstance().stopCapture()
                ZKFingerEntrance.getInstance().close()
                ZKFingerEntrance.getInstance().close()
            }
            if (fingerUserBean.toString() == faceUserBean.toString()) {
                loginSuccess(fingerUserBean)
            } else {
                loginFailed()
            }
        }
        if (passwordUserBean != null && faceUserBean != null) {
            poolMain(500) {
                stopFace()
                ZKFingerEntrance.getInstance().stopCapture()
                ZKFingerEntrance.getInstance().close()
                ZKFingerEntrance.getInstance().close()
            }
            if (passwordUserBean.toString() == faceUserBean.toString()) {
                loginSuccess(passwordUserBean)
            } else {
                loginFailed()
            }
        }


    }


    /**
     * 登录成功
     */
    fun loginSuccess(userBean: UserBean?) {
        loginSuccess.invoke(userBean)
        (activity as MainActivity).removeFragment(fragment)
        (activity as MainActivity).removeFragment(this)

    }

    /**
     * 登录失败
     */
    fun loginFailed() {
        LogUtil.e("1111", "失败")
    }


    fun saveFingerMsg() {
        pool {
            var list = Bs.instance.getUserDao().getAllUser()
            list.forEach {
                val blobFeature: ByteArray = Base64.decode(it.fingerToken, Base64.NO_WRAP)
                ZKFingerService.save(blobFeature, it.codeName)
            }
        }
    }

    fun saveFaceMsg() {
        pool {
            var list = Bs.instance.getUserDao().getAllUser()
            list.forEach {
                val blobFeature: ByteArray = Base64.decode(it.faceToken, Base64.NO_WRAP)
                FaceServerManager.getInstance().addFaceFeatureDataBean(
                    it.codeName,
                    FaceFeatureDataBean(it.codeName, blobFeature)
                )
            }
        }
    }

    override fun initData() {
        var vto = back.viewTreeObserver
        vto.addOnGlobalLayoutListener(object : OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                initFinger()
                initFace()
                vto.removeOnGlobalLayoutListener(this)
            }
        })
    }


    private fun startFinger() {
        trl.isClickable = false
        finger_fl.animate().translationY(120f).setDuration(2000).start()
        finger_tv.visibility = View.GONE
        finger_err.visibility = View.GONE
        finger_reload.visibility = View.GONE
        finger_loading.visibility = View.VISIBLE
        finger_success.visibility = View.GONE
    }

    private fun errFinger() {
        trl.isClickable = true
        finger_reload.visibility = View.VISIBLE
        finger_tv.visibility = View.GONE
        finger_err.visibility = View.VISIBLE
        finger_loading.visibility = View.GONE
        finger_success.visibility = View.GONE
//        fingerClick = true
    }

    private fun successFinger() {
        trl.isClickable = true
        finger_reload.visibility = View.VISIBLE
        finger_tv.visibility = View.GONE
        finger_err.visibility = View.GONE
        finger_loading.visibility = View.GONE
        finger_success.visibility = View.VISIBLE
//        fingerClick = true
    }

    private fun reloadFinger() {
        trl.isClickable = false
        finger_reload.visibility = View.GONE
        finger_fl.animate().translationY(0f).setDuration(0).start()
        finger_tv.visibility = View.VISIBLE
        finger_err.visibility = View.GONE
        finger_loading.visibility = View.GONE
        finger_success.visibility = View.GONE
    }

    private fun startFace() {
        tr2.isClickable = false
        face_reload.visibility = View.GONE
        face_tv.visibility = View.GONE
        face_err.visibility = View.GONE
        face_loading.visibility = View.VISIBLE
        face_success.visibility = View.GONE
        future = poolMainWith(0, 4000) {
            face_fl.animate().translationY(170f).setDuration(2000).start()
            future2 = poolMain(2000) {
                face_fl.animate().translationY(0f).setDuration(2000).start()
            }
        }
    }

    private fun errFace() {
        stopFace()
        tr2.isClickable = true
        face_reload.visibility = View.VISIBLE
        face_tv.visibility = View.GONE
        face_err.visibility = View.VISIBLE
        face_loading.visibility = View.GONE
        face_success.visibility = View.GONE
    }

    private fun reloadFace() {
        tr2.isClickable = false
        face_reload.visibility = View.GONE
        face_fl.animate().translationY(0f).setDuration(0).start()
        face_tv.visibility = View.VISIBLE
        face_err.visibility = View.GONE
        face_loading.visibility = View.GONE
        face_success.visibility = View.GONE
    }

    private fun successFace() {
        tr2.isClickable = true
        face_reload.visibility = View.VISIBLE
        face_tv.visibility = View.GONE
        face_err.visibility = View.GONE
        face_loading.visibility = View.GONE
        face_success.visibility = View.VISIBLE
        fingerClick = true
    }


    override fun onDestroy() {
        super.onDestroy()
        stopFace()
        ZKFingerEntrance.getInstance()?.stopCapture()
        ZKFingerEntrance.getInstance()?.close()
        ZKFingerEntrance.getInstance()?.close()
        unRegister()
        faceCameraView?.destroy()
    }

    private fun stopFace() {
        if (::future.isInitialized) {
            future.cancel(false)
        }
        if (::future2.isInitialized) {
            future2.cancel(false)
        }
    }

    private fun unRegister() {
        var field = ZKFingerEntrance::class.java.getDeclaredField("mUsbReceiver")
        field.isAccessible = true
        var mUsbReceiver = field.get(ZKFingerEntrance.getInstance()) as BroadcastReceiver
        activity?.unregisterReceiver(mUsbReceiver)
    }

    override fun faceFeatureList(): List<FaceFeatureDataBean> {
        return FaceServerManager.getInstance().faceFeatureDataBeanList
    }

}