package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.widget.EditText
import com.cannan.cabinet.R
import com.lxj.xpopup.interfaces.OnSelectListener

class EditParamPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numberEdit: EditText
    lateinit var paramKeyEdit: EditText
    lateinit var paramValueEdit: EditText
    lateinit var configTypeEdit: EditText
    lateinit var configWrapEdit: EditText
    lateinit var remarkEdit: EditText
    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_param
    }

    override fun getTitle(): String {
        return "编辑参数"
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


    }

    override fun saveEditInfo() {
    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(numberEdit.text)
                && !TextUtils.isEmpty(paramKeyEdit.text)
                && !TextUtils.isEmpty(paramValueEdit.text)
                && !TextUtils.isEmpty(configTypeEdit.text)
                && !TextUtils.isEmpty(remarkEdit.text)
    }
}