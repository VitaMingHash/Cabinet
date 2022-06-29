package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.event.UpdateDictionEvent
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.activity_warn.view.*
import kotlinx.android.synthetic.main.layout_edit_dictionary.view.*
import org.greenrobot.eventbus.EventBus

class EditDictionaryPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var paramKeyEdit: EditText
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
        configTypeEdit = findViewById(R.id.edit_param_config)
        configWrapEdit = findViewById(R.id.edit_param_config_wrap)
        remarkEdit = findViewById(R.id.edit_param_remark)
        paramKeyEdit.addTextChangedListener(this)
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
                        getValue(content)
                    }

                })
        }
        mDictionaryConfig?.let {
            paramKeyEdit.setText(it.key)
            edit_param_value.text = it.v.toString()
            configTypeEdit.setText(Constant.getPostKey()[it.keyValue])
            remarkEdit.setText(it.descrip)
        }

    }

    fun getValue(content: String) {
        if (content == "") {
            return
        }
        Pool.instance.schedule {
            val value = Constant.getPostType()[content]
            var list = Bs.instance.getParameterDao().getMaxBeanList(value!!)
            MainLooper.runOnUiThread {
                edit_param_value.text = (list.size + 1).toString()
            }
        }
    }

    override fun saveEditInfo() {
        dialog.dismiss()
        submit {
            val editKey = paramKeyEdit.text.toString()
            val editValue = edit_param_value.text.toString()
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
                && !TextUtils.isEmpty(edit_param_value.text)
                && !TextUtils.isEmpty(configTypeEdit.text)
    }


}