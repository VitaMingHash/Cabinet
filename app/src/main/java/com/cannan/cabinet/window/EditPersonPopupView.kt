package com.cannan.cabinet.window

import android.content.Context
import android.graphics.Color
import android.text.TextUtils
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.UpdateUserListEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.room.dao.UserDao
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.ToastUtil
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition
import com.lxj.xpopup.interfaces.OnSelectListener
import kotlinx.android.synthetic.main.dialog_drug_add.view.*
import org.greenrobot.eventbus.EventBus

class EditPersonPopupView(context: Context, user: UserBean?) : BaseEditPopupView(context), View.OnClickListener {

    lateinit var userNameEdit: EditText
    lateinit var nameEdit: EditText
    lateinit var pswEdit: EditText
    lateinit var officeEdit: EditText
    lateinit var roleEdit: EditText
    lateinit var fingerTv: TextView
    lateinit var faceTv: TextView
    lateinit var fingerAddBtn: TextView
    lateinit var faceAddBtn: TextView
    lateinit var officeContainer: View
    lateinit var roleContainer: View
    private var mUserInfo: UserBean? = null
    var faceToken = ""
    var fingerToken = faceToken

    init {
        mUserInfo = user

    }

    override fun getTitle(): String {
        return if (mUserInfo != null) "编辑人员" else "新增人员"
    }

    override fun initView() {
        userNameEdit = findViewById(R.id.person_add_username)
        nameEdit = findViewById(R.id.person_add_name)
        pswEdit = findViewById(R.id.person_add_psw)
        officeEdit = findViewById(R.id.person_add_office)
        roleEdit = findViewById(R.id.person_add_role)
        fingerTv = findViewById(R.id.person_add_finger_tv)
        faceTv = findViewById(R.id.person_add_face_tv)
        fingerAddBtn = findViewById(R.id.person_addfinger_btn)
        faceAddBtn = findViewById(R.id.person_addface_btn)
        officeContainer = findViewById(R.id.person_add_office_container)
        roleContainer = findViewById(R.id.person_add_role_container)
        fingerAddBtn.setOnClickListener(this)
        faceAddBtn.setOnClickListener(this)
        officeContainer.setOnClickListener(this)
        roleContainer.setOnClickListener(this)
        userNameEdit.addTextChangedListener(this)
        nameEdit.addTextChangedListener(this)
        pswEdit.addTextChangedListener(this)
        officeEdit.addTextChangedListener(this)
        roleEdit.addTextChangedListener(this)
        mUserInfo?.let {
            title_tv.setText("修改信息")
            userNameEdit.setText(it.userName)
            nameEdit.setText(it.name)
            pswEdit.setText(it.pwd)
//            officeEdit.setText(it.post)
            roleEdit.setText(if (it.role == 1) "管理员" else "用户")
            setRecordUserInfo(!TextUtils.isEmpty(it.fingerToken), fingerTv, fingerAddBtn)
            setRecordUserInfo(!TextUtils.isEmpty(it.faceToken), faceTv, faceAddBtn)
            faceToken = it.faceToken
            fingerToken = it.fingerToken
        }
        save_tv.isEnabled = isSaveEnable()
    }

    fun setRecordUserInfo(isRecord: Boolean, textView: TextView, button: TextView) {
        if (isRecord) {
            textView.setText("已录入")
            textView.setTextColor(Color.parseColor("#297FF9"))
            button.setText("去重录")
        } else {
            textView.setText("未录入")
            textView.setTextColor(Color.parseColor("#ADB0B8"))
            button.setText("去录入")
        }


    }


    override fun saveEditInfo() {

        AlertUtil.Builder(context)
                .setTitle("保存确认")
                .setContent("用户「" + nameEdit.text.toString() + "」的信息将被保存覆盖，是否确定保存？")
                .setLeft("取消")
                .setLeftClickListener {
                    it.dismiss()
                }
                .setRight("确定")
                .setRightClickListener {
                    it.dismiss()

                    saveUserData()

                }.build().show()


    }

    private fun saveUserData() {
        (context as BaseActivity).pool {
            var userDao = Bs.instance.getUserDao()
            val role = if ("管理员".equals(roleEdit.text.toString())) 1 else 0
            val userAcountName = "123";
            //            officeEdit.text.toString()
            val user = UserBean(
                    userNameEdit.text.toString(),
                    nameEdit.text.toString(),
                    1,
                    role,
                    pswEdit.text.toString(),
                    mUserInfo?.status ?: true,
                    faceToken,
                    fingerToken,
                    mUserInfo?.createTime ?: System.currentTimeMillis(),
                    System.currentTimeMillis(),
                    mUserInfo?.createPerson ?: userAcountName, userAcountName, 0)
            userDao.updateUser(user)
            EventBus.getDefault().post(UpdateUserListEvent())
        }
    }

    override fun isSaveEnable(): Boolean {
        return (!TextUtils.isEmpty(
                userNameEdit.text
        ) && !TextUtils.isEmpty(
                nameEdit.text
        ) && !TextUtils.isEmpty(
                pswEdit.text
        ) && !TextUtils.isEmpty(
                officeEdit.text
        ) && !TextUtils.isEmpty(
                roleEdit.text
        ))
    }


    override fun getImplLayoutId(): Int {
        return R.layout.pop_person_add
    }

    override fun onClick(v: View?) {
        Log.d("popView", "editPop__")
        when (v) {
            fingerAddBtn -> {

            }

            roleContainer ->
                PopManager.showOptionsPop(v, arrayOf("管理员", "用户")) { _, text -> roleEdit.setText(text) }

            officeContainer ->
                PopManager.showOptionsPop(v, arrayOf("内科", "外科")) { _, text -> officeEdit.setText(text) }


        }


    }


}