package com.cannan.cabinet.window

import android.content.Context
import android.text.InputType
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.event.UpdateDictionEvent
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.lib.clickSingle
import kotlinx.android.synthetic.main.activity_warn.view.*
import org.greenrobot.eventbus.EventBus

class EditDictionaryPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var paramKeyEdit: EditText
    lateinit var paramValueEdit: EditText
    lateinit var configTypeEdit: EditText
    lateinit var configWrapEdit: View
    lateinit var remarkEdit: EditText
    var mDictionaryConfig: ParameterBean? = null
    var mConfigType = arrayListOf<String>()
    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_dictionary
    }


    override fun getTitle(): String {
        return if (mDictionaryConfig != null) "编辑字段" else "新增字典"

    }

    override fun initView() {
        paramKeyEdit = findViewById(R.id.edit_param_key)
        paramValueEdit = findViewById(R.id.edit_param_value)
        configTypeEdit = findViewById(R.id.edit_param_config)
        configWrapEdit = findViewById(R.id.edit_param_config_wrap)
        remarkEdit = findViewById(R.id.edit_param_remark)
        paramKeyEdit.addTextChangedListener(this)
        paramValueEdit.addTextChangedListener(this)
        configTypeEdit.addTextChangedListener(this)
        remarkEdit.addTextChangedListener(this)
        val paramKey = Constant.getPostKey()
        mConfigType.clear()
        for ((_, v) in paramKey) {
            mConfigType.add(v)
        }


        configWrapEdit.clickSingle {
            PopManager.showOption(configWrapEdit,
                mConfigType, object : PopManager.OnItemSelectListener {
                    override fun onItemSelected(position: Int, content: String) {
                        configTypeEdit.setText(content)

                    }

                })
        }
        mDictionaryConfig?.let {
            paramKeyEdit.setText(it.key)
            paramValueEdit.setText(it.v.toString())
            configTypeEdit.setText(Constant.getPostKey()[it.keyValue])
            remarkEdit.setText(it.descrip)
        }
        paramValueEdit.inputType = InputType.TYPE_CLASS_TEXT


    }

    override fun saveEditInfo() {
        dialog.dismiss()
        submit {
            val editKey = paramKeyEdit.text.toString()
            val editValue = paramValueEdit.text.toString()
            val editDescription = remarkEdit.text.toString()
            val configType = configTypeEdit.text.toString()
            val configValue = Constant.getPostType().get(configType)!!
            if (mDictionaryConfig != null) {
                mDictionaryConfig?.apply {
                    key = editKey
                    v = editValue.toInt()
                    keyValue = configValue
                    descrip = editDescription
                }
                Bs.instance.getParameterDao().update(mDictionaryConfig!!)
            } else {
                mDictionaryConfig =
                    ParameterBean(editKey, editValue.toInt(), editDescription, configValue, 1, true)
                Bs.instance.getParameterDao().insert(mDictionaryConfig!!)
            }
            EventBus.getDefault().post(UpdateDictionEvent(null))
        }
    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(paramKeyEdit.text)
                && !TextUtils.isEmpty(paramValueEdit.text)
                && !TextUtils.isEmpty(configTypeEdit.text)
    }


}