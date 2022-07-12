package com.cannan.cabinet.login.fragment

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Base64
import android.view.View
import android.view.ViewTreeObserver
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.monitor.Monitor
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseFragment
import com.cannan.lib.utils.MainLooper
import com.wbliot.arcface.activity.FaceActiveActivity
import com.wbliot.arcface.callback.OnRecognizeCallback
import com.wbliot.arcface.configuration.*
import com.wbliot.arcface.face.FaceActive
import com.wbliot.arcface.face.FaceServerManager
import com.wbliot.arcface.model.RecognizeInfo
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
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
    var type: String,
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
    lateinit var fingerPool1: ScheduledFuture<*>
    lateinit var fingerPool2: ScheduledFuture<*>
    lateinit var alertUtil: AlertUtil
    var finish = false
    override fun getLayoutId(): Int {
        return R.layout.login_fragment
    }

    override fun onAttach(activity: Activity) {
        super.onAttach(activity)
    }

    override fun onResume() {
        finish = false
        super.onResume()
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
            if (username_edit.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入用户名", activity as Context)
                return@clickSingle
            }
            if (pwd_edit.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入密码", activity as Context)
                return@clickSingle
            }
            pool {
                val passwordUserBean = Bs.instance.getUserDao()
                    .getUser(username_edit.text.toString(), pwd_edit.text.toString())
                if (passwordUserBean == null) {
                    MainLooper.runOnUiThread {
                        pwd_success.visibility = View.GONE
                        pwd_err.visibility = View.VISIBLE
                        SplashActivity.mTts?.startSpeaking("权限无效", null)
                    }
                } else if (MainActivity.userBean == null || passwordUserBean.userName == "admin" || MainActivity.userBean?.userName ==
                    "admin" || (MainActivity.userBean.toString() != passwordUserBean.toString())
                ) {
                    MainLooper.runOnUiThread {
                        pwd_success.visibility = View.VISIBLE
                        pwd_err.visibility = View.GONE
                        this.passwordUserBean = passwordUserBean
                        login()
                    }
                } else {
                    MainLooper.runOnUiThread {
                        pwd_success.visibility = View.GONE
                        pwd_err.visibility = View.VISIBLE
                        SplashActivity.mTts?.startSpeaking("权限无效", null)
                    }
                }

            }

//            loginSuccess(null)


//            CameraManager().login(activity as MainActivity) {
//
//            }
//            CameraManager().login2(activity as MainActivity)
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
            if (list.contains(1)) {
                ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
                    if (finish) {
                        return@setOnFingerPrintInputListener
                    }
                    if (fingerClick) {
                        fingerClick = false
                        MainLooper.runOnUiThread {
                            startFinger()
                        }
                        val bufids = ByteArray(256)
                        var identifyNum = ZKFingerService.identify(it, bufids, 70, 1)
                        if (identifyNum > 0) {
                            val strRes = String(bufids).split("\t".toRegex()).toTypedArray()
                            val fingerUserBean = Bs.instance.getUserDao().getUser(strRes[0])
                            if (MainActivity.userBean == null || fingerUserBean?.userName == "admin" || MainActivity.userBean?.userName ==
                                "admin" || (MainActivity.userBean.toString() != fingerUserBean.toString())
                            ) {
                                fingerPool1 = poolMain(1900) {
                                    successFinger()
                                    if (!pwdLogin && username_edit.text.toString() == "") {
                                        username_edit.setText(fingerUserBean?.userName)
                                    }
                                    SplashActivity.mTts?.startSpeaking("指纹通过", null)
                                    this.fingerUserBean = fingerUserBean
                                    login()
                                }
                            } else {
                                fingerPool2 = poolMain(1900) {
                                    errFinger()
                                }
                            }
                        } else {
                            fingerPool2 = poolMain(1900) {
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
        if (finish) {
            return bean.getData()
        }
        pool {
            val faceUserBean = Bs.instance.getUserDao().getUser(bean.getData())
            if (MainActivity.userBean == null || faceUserBean?.userName == "admin" || MainActivity.userBean?.userName ==
                "admin" || (MainActivity.userBean.toString() != faceUserBean.toString())
            ) {
                poolMain(1900) {
                    successFace()
                    stopFace()
                    if (!pwdLogin && username_edit.text.toString() == "") {
                        username_edit.setText(faceUserBean?.userName)
                    }
                    SplashActivity.mTts?.startSpeaking("刷脸通过", null)
                    this.faceUserBean = faceUserBean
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
                SplashActivity.mTts?.startSpeaking("密码通过", null)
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
        pool {
            var logBean = LogBean(
                userBean?.userName.toString(),
                userBean?.codeName.toString(),
                type,
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
        SplashActivity.mTts?.startSpeaking(userBean?.name + "登录成功", null)
        loginSuccess.invoke(userBean)
        (activity as MainActivity).removeFragment(fragment)
        (activity as MainActivity).removeFragment(this)
        if (MainActivity.userBean?.role == 1) {
            (activity as MainActivity).showSystemIcon()
        }
    }

    /**
     * 登录失败
     */
    fun loginFailed() {
        SplashActivity.mTts?.startSpeaking("权限无效", null)
        AlertUtil.Builder(activity as MainActivity)
            .setTitle("提示")
            .setContent("登录失败")
            .setCenter("确认")
            .setCenterClickListener {
                it.dismiss()
            }
            .build()
            .show()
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
        initFace()
        var vto = faceCameraView.viewTreeObserver
        vto.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                (activity as MainActivity).stopLoading()
                initFinger()
                vto.removeOnGlobalLayoutListener(this)
            }
        })
    }


    private fun startFinger() {
        trl.isClickable = false
        finger_fl.animate().translationY(120f).setDuration(1000).start()
        finger_tv.visibility = View.GONE
        finger_err.visibility = View.GONE
        finger_reload.visibility = View.GONE
        finger_loading.visibility = View.VISIBLE
        finger_success.visibility = View.GONE
    }

    private fun errFinger() {
        if (trl != null && finger_reload != null && finger_tv != null && finger_err != null && finger_loading != null && finger_success != null) {
            trl.isClickable = true
            finger_reload.visibility = View.VISIBLE
            finger_tv.visibility = View.GONE
            finger_err.visibility = View.VISIBLE
            finger_loading.visibility = View.GONE
            finger_success.visibility = View.GONE
        }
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
        future = poolMainWith(0, 2000) {
            face_fl?.animate()?.translationY(170f)?.setDuration(1000)?.start()
            future2 = poolMain(1000) {
                face_fl?.animate()?.translationY(0f)?.setDuration(1000)?.start()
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

    override fun onPause() {
        super.onPause()
        finish = true
    }

    private fun stopFace() {
        if (::future.isInitialized) {
            future.cancel(false)
        }
        if (::future2.isInitialized) {
            future2.cancel(false)
        }
        if (::fingerPool1.isInitialized) {
            fingerPool1.cancel(false)
        }
        if (::fingerPool2.isInitialized) {
            fingerPool2.cancel(false)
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