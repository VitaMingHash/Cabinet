package com.cannan.cabinet.window

import android.content.Context
import android.graphics.Color
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.*
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.InfoRecordEvent
import com.cannan.cabinet.event.UpdateUserListEvent
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus

class EditPersonPopupView(context: Context, user: UserBean?) : BaseEditPopupView(context),
    View.OnClickListener {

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
    var faceTokenStr = ""
    var fingerTokenStr = faceTokenStr
    var headerUrl = ""
    var paramsList: List<ParameterBean>? = null
    var paramItems = arrayListOf<String>()
    var postPosition = 0
    var maxCodeName = ""

    init {
        mUserInfo = user
        if (mUserInfo == null) {
            Pool.instance.schedule {
                val maxCode = Bs.instance.getUserDao().getMaxCode() + 1
                if (maxCode < 10) {
                    maxCodeName = "00${maxCode}"
                } else if (maxCode < 100) {
                    maxCodeName = "0${maxCode}"
                } else {
                    maxCodeName = maxCode.toString()
                }
            }
        } else {
            maxCodeName = mUserInfo?.codeName.toString()
        }
    }


    fun setFaceInfo(faceTokenStr: String, headerUrl: String) {
        this.faceTokenStr = faceTokenStr
        this.headerUrl = headerUrl
        LogUtil.e("1111", headerUrl)
        setRecordUserInfo(!TextUtils.isEmpty(faceTokenStr), faceTv, faceAddBtn)
    }

    fun setFingerInfo(fingerToken: String) {
        fingerTokenStr = fingerToken
        setRecordUserInfo(!TextUtils.isEmpty(fingerToken), fingerTv, fingerAddBtn)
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
        val pd = ParameterData()
        mUserInfo?.let {
            title_tv.setText("修改信息")
            userNameEdit.setText(it.userName)
            nameEdit.setText(it.name)
            pswEdit.setText(it.pwd)
            roleEdit.setText(if (it.role == 1) "管理员" else "用户")
            setRecordUserInfo(!TextUtils.isEmpty(it.fingerToken), fingerTv, fingerAddBtn)
            setRecordUserInfo(!TextUtils.isEmpty(it.faceToken), faceTv, faceAddBtn)
            faceTokenStr = it.faceToken
            fingerTokenStr = it.fingerToken
            submit {
                val map = pd.getValueToParameterMapIntMap()
                val postStr = map[POSITION]?.get(it.post)!!.key

                MainLooper.runOnUiThread {
                    officeEdit.setText(postStr)
                }


            }


        }
        save_tv?.isEnabled = isSaveEnable()

        submit {
            paramItems.clear()
            val keyParam = pd.getKeyToParameterMapStringMap()
            paramsList = keyParam[POSITION]
            paramsList?.let {
                for (param in it.withIndex()) {
                    if (param.value.status) {
                        if (param.value.v == mUserInfo?.post) {
                            postPosition = param.index
                        }
                        if (!paramItems.contains(param.value.key)) {
                            paramItems.add(param.value.key)
                        }
                    }
                }

            }

        }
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
        var isRepeat: Boolean = false
        //判断用户名是否存在
        (context as BaseActivity).pool{
            var userDao = Bs.instance.getUserDao()
            if(userDao.getAllUser().stream().anyMatch { drawit -> drawit.userName == userNameEdit.text.toString() }){
                isRepeat = true
            }
            MainLooper.runOnUiThread{
                if(isRepeat){
                    AlertUtil.Builder(context)
                        .setTitle("保存确认")
                        .setContent("用户「" + userNameEdit.text.toString() + "」已存在")
                        .setCenter("确定")
                        .setCenterClickListener {
                            it.dismiss()
                        }.build().show()
                }else{
                    if(mUserInfo != null){//编辑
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
                    else{
                        saveUserData()
                    }
                }
            }
        }
    }

    private fun saveUserData() {
        dismiss()
        (context as BaseActivity).pool {
            var userDao = Bs.instance.getUserDao()
            val roleInt = if ("管理员".equals(roleEdit.text.toString())) 1 else 0
            val userAcountName = "123";
            //            officeEdit.text.toString()
            val userNameStr = userNameEdit.text.toString()
            val nameStr = nameEdit.text.toString()
            val pswStr = pswEdit.text.toString()
            var postInt = 1
            paramsList?.let {
                if (paramsList?.size!! > postPosition) {
                    postInt = paramsList!![postPosition].v
                }


            }
            var isAdd = true
            if (mUserInfo == null) {
                val user = UserBean(
                    userNameStr,
                    nameStr,
                    postInt,
                    roleInt,
                    pswStr,
                    true,
                    faceTokenStr,
                    fingerTokenStr,
                    System.currentTimeMillis(),
                    System.currentTimeMillis(),
                    userAcountName, userAcountName, headerUrl
                )
                user.codeName = maxCodeName
                userDao.insert(user)
            } else {
                isAdd = false
                mUserInfo?.apply {
                    userName = userNameEdit.text.toString()
                    name = nameEdit.text.toString()
                    role = roleInt
                    post = postInt
                    pwd = pswStr
                    faceToken = faceTokenStr
                    fingerToken = fingerTokenStr
                    headImg = headerUrl
                }
                userDao.update(mUserInfo!!)
            }
            EventBus.getDefault().post(UpdateUserListEvent(isAdd))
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
        when (v) {
            fingerAddBtn -> {

                EventBus.getDefault().post(InfoRecordEvent(this, true, maxCodeName))

            }
            faceAddBtn -> {
                EventBus.getDefault().post(InfoRecordEvent(this, false, maxCodeName))

            }

            roleContainer -> {


                val roleText = roleEdit.text.toString()
                val position = if ("管理员".equals(roleText)) 0 else 1
                AlertCheckUtil.Builder(context)
                    .addItem("管理员")
                    .addItem("用户")
                    .setSize(v.measuredWidth)
                    .hideDimAmount(true)
                    .setOnItemClickListener { s, _, dialog ->
                        roleEdit.setText(s)
                        dialog.dismiss()
                    }
                    .setCheckedPosition(position)
                    .build(v).show()
            }
            officeContainer -> {


                AlertCheckUtil.Builder(context)
                    .addItems(paramItems)
                    .setSize(v.measuredWidth)
                    .hideDimAmount(true)
                    .setOnItemClickListener { s, i, dialog ->
                        postPosition = i
                        officeEdit.setText(s)
                        dialog.dismiss()
                    }
                    .setCheckedPosition(postPosition)
                    .build(v).show()
            }

        }


    }


}