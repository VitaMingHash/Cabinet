package com.cannan.cabinet.login.fragment

import android.app.Activity
import android.app.Activity.RESULT_OK
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.Base64
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.login.activity.FingerRegisterActivity
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.ToastUtil
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import com.wbliot.finger.ZKFingerEntrance
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService
import kotlinx.android.synthetic.main.activity_main2.*
import kotlinx.android.synthetic.main.login_fragment.*
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/19
 *
 */
class LoginFragment(var list: MutableList<Int>) : BaseFragment() {
    lateinit var future: ScheduledFuture<*>
    lateinit var future2: ScheduledFuture<*>
    var fingerUserBean: UserBean? = null
    var faceUserBean: UserBean? = null
    var passwordUserBean: UserBean? = null
    var fingerClick = true
    var pwdLogin = false

    override fun getLayoutId(): Int {
        return R.layout.login_fragment
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        trl.setOnClickListener {
            reloadFinger()
        }
        tr2.setOnClickListener {
            reloadFace()
        }

        see_pwd.setOnClickListener {
            if (pwd_edit.inputType == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD) {
                pwd_edit.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                see_pwd.setImageDrawable(ContextCompat.getDrawable(activity as MainActivity, R.mipmap.unsee))
            } else if (pwd_edit.inputType == InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD) {
                pwd_edit.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                see_pwd.setImageDrawable(ContextCompat.getDrawable(activity as MainActivity, R.mipmap.see))
            }
            pwd_edit.setSelection(pwd_edit.text.toString().length)
        }

        if (!list.contains(1)) {
            finger_pl.visibility = View.GONE
            finger_view.visibility = View.GONE
        } else {
            ZKFingerEntrance.getInstance().init(context)
            pool(500) {
                ZKFingerEntrance.getInstance().startCapture()
                //指纹解锁
                saveFingerMsg()
                ZKFingerEntrance.getInstance().setOnFingerPrintInputListener {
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
        if (!list.contains(2)) {
            face_pl.visibility = View.GONE
            face_view.visibility = View.GONE
        }
        if (!list.contains(0)) {
            pwd_pl.visibility = View.GONE
        }

        login_btn.setOnClickListener {
//            pool {
//                passwordUserBean = Bs.instance.getUserDao().getUser(username_edit.text.toString(), pwd_edit.text.toString())
//                MainLooper.runOnUiThread {
//                    login()
//                }
//            }

//            loginSuccess()
            var intent = Intent(activity, FingerRegisterActivity::class.java)
            intent.putExtra(DATA, "1112")
            requestDataLauncher.launch(intent)

        }
    }

    private val requestDataLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == FINGER_CODE) {
            val data = result.data?.getStringExtra(DATA)
            ToastUtil().longToast(activity as Activity, data.toString())
        }
    }


    /**
     * 登录
     */
    fun login() {
        if (fingerUserBean != null && passwordUserBean != null) {
            if (fingerUserBean.toString() == passwordUserBean.toString()) {
                loginSuccess()
            } else {
                loginFailed()
            }
        }
        if (fingerUserBean != null && faceUserBean != null) {
            if (fingerUserBean.toString() == faceUserBean.toString()) {
                loginSuccess()
            } else {
                loginFailed()
            }
        }
        if (passwordUserBean != null && faceUserBean != null) {
            if (passwordUserBean.toString() == faceUserBean.toString()) {
                loginSuccess()
            } else {
                loginFailed()
            }
        }
    }


    /**
     * 登录成功
     */
    fun loginSuccess() {
        LogUtil.e("00000")
        (activity as MainActivity).showFragment(HomeFragment())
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
                ZKFingerService.save(blobFeature, it.codeName);
            }
        }


    }


    override fun initData() {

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
        fingerClick = true
    }

    private fun successFinger() {
        trl.isClickable = true
        finger_reload.visibility = View.VISIBLE
        finger_tv.visibility = View.GONE
        finger_err.visibility = View.GONE
        finger_loading.visibility = View.GONE
        finger_success.visibility = View.VISIBLE
        fingerClick = true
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
    }

    private fun reloadFace() {
        tr2.isClickable = false
        face_reload.visibility = View.GONE
        face_fl.animate().translationY(0f).setDuration(0).start()
        face_tv.visibility = View.VISIBLE
        face_err.visibility = View.GONE
        face_loading.visibility = View.GONE
    }


    override fun onDestroy() {
        super.onDestroy()
        stopFace()
        ZKFingerEntrance.getInstance().stopCapture()
        ZKFingerEntrance.getInstance().close()
    }

    private fun stopFace() {
        if (::future.isInitialized) {
            future.cancel(true)
        }
        if (::future2.isInitialized) {
            future2.cancel(true)
        }
    }

}