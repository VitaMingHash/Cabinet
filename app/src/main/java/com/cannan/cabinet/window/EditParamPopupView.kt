package com.cannan.cabinet.window

import android.content.Context
import android.text.InputType
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.WARNING_TEM_UP
import com.cannan.cabinet.event.ParamEvent
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.room.bean.ParameterBean
import org.greenrobot.eventbus.EventBus

class EditParamPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numberEdit: TextView
    lateinit var paramKeyEdit: EditText
    lateinit var paramValueEdit: EditText
    lateinit var configTypeEdit: EditText
    lateinit var configWrapEdit: View
    lateinit var remarkEdit: EditText
    var mParamConfig: ArgumentBean? = null
    var mDictionaryConfig: ParameterBean? = null
    var isParamType = true
    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_param
    }


    fun setArgumentBean(param: ArgumentBean?) {
        mParamConfig = param
        isParamType = true
    }

    fun setDictionary(dictionary: ParameterBean?) {
        mDictionaryConfig = dictionary
        isParamType = false
    }


    override fun getTitle(): String {
        return if (isParamType) {
            (if (mParamConfig != null) "编辑参数" else "新增参数")
        } else {
            if (mDictionaryConfig != null) "编辑字段" else "新增字典"
        }

    }

    override fun initView() {
        numberEdit = findViewById(R.id.edit_param_number)
        paramKeyEdit = findViewById(R.id.edit_param_key)
        paramValueEdit = findViewById(R.id.edit_param_value)
        configTypeEdit = findViewById(R.id.edit_param_config)
        configWrapEdit = findViewById(R.id.edit_param_config_wrap)
        remarkEdit = findViewById(R.id.edit_param_remark)
        configWrapEdit.setOnClickListener {
            PopManager.showOptionsPop(it, arrayOf("ddd")) { position, text -> }
        }
        if (isParamType) {
            mParamConfig?.let {
                paramKeyEdit.setText(it.key)
                paramValueEdit.setText(it.value)
                remarkEdit.setText(it.description)
            }
            paramValueEdit.inputType = InputType.TYPE_CLASS_NUMBER

        } else {
            mDictionaryConfig?.let {
                paramKeyEdit.setText(it.key)
                paramValueEdit.setText(it.v.toString())
                remarkEdit.setText(it.descrip)
                paramKeyEdit.isEnabled = false
            }
            paramValueEdit.inputType = InputType.TYPE_CLASS_TEXT
        }


    }

    override fun saveEditInfo() {

        submit {
            val editKey = paramKeyEdit.text.toString()
            val editValue = paramValueEdit.text.toString()
            val editDescription = remarkEdit.text.toString()


            if (isParamType) {
                if (mParamConfig != null) {
                    mParamConfig?.apply {
                        key = editKey
                        value = editValue
                        description = editDescription
                    }
                    Bs.instance.getArgumentDao().update(mParamConfig!!)

                } else {
                    mParamConfig = ArgumentBean(editKey, 1, editValue).apply {
                        description = editDescription
                    }
                    Bs.instance.getArgumentDao().insert(mParamConfig!!)
                }
//                EventBus.getDefault().post(ParamEvent())
            } else {
                if (mDictionaryConfig != null) {
                    mDictionaryConfig?.apply {
                        key = editKey
                        v = editValue.toInt()
                        descrip = editDescription
                    }
                    Bs.instance.getParameterDao().update(mDictionaryConfig!!)
                } else {
                    mDictionaryConfig = ParameterBean(editKey, 1, editValue, 3, 1, true)
                    Bs.instance.getParameterDao().insert(mDictionaryConfig!!)
                }
            }
        }
    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(paramKeyEdit.text)
                && !TextUtils.isEmpty(paramValueEdit.text)
                && !TextUtils.isEmpty(configTypeEdit.text)
                && !TextUtils.isEmpty(remarkEdit.text)
    }
}