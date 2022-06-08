package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.ParameterBean
import com.lxj.xpopup.interfaces.OnSelectListener

class EditParamPopupView(context: Context, param: ParameterBean?) : BaseEditPopupView(context) {

    lateinit var numberEdit: EditText
    lateinit var paramKeyEdit: EditText
    lateinit var paramValueEdit: EditText
    lateinit var configTypeEdit: EditText
    lateinit var configWrapEdit: View
    lateinit var remarkEdit: EditText
    var mParam: ParameterBean? = null
    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_param
    }

    init {
        mParam = param
    }


    override fun getTitle(): String {
        return if (mParam != null) "编辑参数" else "新增参数"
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
        mParam?.let {
            paramKeyEdit.setText(it.key)
//            paramValueEdit.setText(it.v)
            configTypeEdit.setText(it.descrip)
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