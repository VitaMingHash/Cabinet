package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.*
import com.cannan.cabinet.room.bean.ArgumentBean

class EditParamPopupView(context: Context, param: ArgumentBean?) : BaseEditPopupView(context) {
    var isTemp = false
    val mParam: ArgumentBean?
    var mDataUpdateListener: DataUpdateListener? = null

    init {
        mParam = param
    }

    lateinit var mTempDownEdit: EditText
    lateinit var mTempUpEdit: EditText
    lateinit var mTimePointEdit: EditText
    lateinit var mTimeAheadEdit: EditText
    lateinit var mCompanyEdit: EditText
    lateinit var mCallEdit: EditText
    lateinit var mParamEdit: EditText

    var mCurrentEdit: EditText? = null

    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_param
    }


    override fun saveEditInfo() {
        dialog.dismiss()
        mParam?.let {
            if (mCurrentEdit != null) {
                it.value = mCurrentEdit?.text.toString()
            }
            submit {
//                if (isTemp) {
//                    val tmpList = Bs.instance.getArgumentDao().getTemList()
//                    var tmpUpBean: ArgumentBean? = null
//                    var tmpDownBean: ArgumentBean? = null
//                    for (tmp in tmpList) {
//                        if (WARNING_TEM_UP.equals(tmp.key)) {
//                            tmpUpBean = tmp
//                        } else if (WARNING_TEM_DOWN.equals(tmp.key)) {
//                            tmpDownBean = tmp
//                        }
//
//                    }
//                    if (tmpUpBean != null) {
//                        if (!TextUtils.isEmpty(mTempUpEdit.text)) {
//                            tmpUpBean.value = mTempUpEdit.text.toString()
//                            Bs.instance.getArgumentDao().update(tmpUpBean)
//                        }
//
//                    }
//                    if (tmpDownBean != null) {
//                        if (!TextUtils.isEmpty(mTempDownEdit.text)) {
//                            tmpDownBean.value = mTempDownEdit.text.toString()
//                            Bs.instance.getArgumentDao().update(tmpDownBean)
//                        }
//
//                    }
//                }
                Bs.instance.getArgumentDao().update(mParam)
                mDataUpdateListener?.update()
            }
        }
    }

    override fun getTitle(): String {
        return "编辑参数"
    }

    override fun isSaveEnable(): Boolean {

        if (mCurrentEdit == null) {
            return false
        }
        return !isEmpty(mCurrentEdit!!)
    }


    fun isEmpty(edit: EditText): Boolean {
        return TextUtils.isEmpty(edit.text)

    }

    override fun initView() {
        val paramContainer: View = findViewById(R.id.edit_param_container)
        mParamEdit = findViewById(R.id.edit_param)
        val tempContainer: View = findViewById(R.id.param_temp_container)
        mTempUpEdit = findViewById(R.id.edit_temp_up)
        mTempDownEdit = findViewById(R.id.edit_temp_down)
        val timePointCotainer: View = findViewById(R.id.param_time_point_container)
        mTimePointEdit = findViewById(R.id.edit_time_point)
        val timeAheadCotainer: View = findViewById(R.id.param_time_adhead_container)
        mTimeAheadEdit = findViewById(R.id.edit_time_ahead)
        val companyContainer: View = findViewById(R.id.param_company_container)
        mCompanyEdit = findViewById(R.id.edit_company)
        val callContainer: View = findViewById(R.id.param_aftersale_call_container)
        mCallEdit = findViewById(R.id.edit_aftersale_call)
        mParam?.let {
            when (it.key) {
                WARNING_TEM_UP, WARNING_TEM_DOWN
                -> {
                    isTemp = true
                    if (it.key == WARNING_TEM_UP) {
                        mCurrentEdit = mTempUpEdit
//                        mTempUpEdit.isEnabled = true
//                        mTempDownEdit.isEnabled = false
                    } else {
                        mCurrentEdit = mTempDownEdit
//                        mTempDownEdit.isEnabled = true
//                        mTempUpEdit.isEnabled = false
                    }
                    tempContainer.visibility = View.VISIBLE
                }
                TIME_POINT -> {
                    mCurrentEdit = mTimePointEdit
                    timePointCotainer.visibility = View.VISIBLE
                }

                TIME_AHEAD -> {
                    mCurrentEdit = mTimeAheadEdit
                    timeAheadCotainer.visibility = View.VISIBLE
                }
                COMPANAY -> {
                    mCurrentEdit = mCompanyEdit
                    companyContainer.visibility = View.VISIBLE
                }
                AFTER_SALE_CALL -> {
                    mCurrentEdit = mCallEdit
                    callContainer.visibility = View.VISIBLE
                }
                else -> {
                    mCurrentEdit = mParamEdit
                    paramContainer.visibility = View.VISIBLE
                }
            }
        }
        mCurrentEdit?.setText(mParam?.value ?: "")
        mCurrentEdit?.addTextChangedListener(this)
    }
}