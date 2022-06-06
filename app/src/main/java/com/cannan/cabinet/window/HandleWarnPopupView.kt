package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.widget.EditText
import com.cannan.cabinet.R

class HandleWarnPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numberEdit: EditText
    lateinit var timeEdit: EditText
    lateinit var contentEdit: EditText
    lateinit var suggestEdit: EditText
    override fun getImplLayoutId(): Int {
        return R.layout.layout_handle_warn
    }

    override fun getTitle(): String {
        return "处理报警"
    }

    override fun initView() {
        numberEdit = findViewById(R.id.handle_warn_number)
        timeEdit = findViewById(R.id.handle_warn_time)
        contentEdit = findViewById(R.id.handle_warn_content)
        suggestEdit = findViewById(R.id.handle_warn_suggest)
    }

    override fun saveEditInfo() {
    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(suggestEdit.text)
    }
}