package com.cannan.cabinet.window

import android.content.Context
import com.cannan.cabinet.R

class EditCabinetPopupView(context: Context) : BaseEditPopupView(context) {

    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_cabinet
    }

    override fun getTitle(): String {
        return "新增药柜"
    }

    override fun initView() {
    }

    override fun saveEditInfo() {
    }

    override fun isSaveEnable(): Boolean {
        return false
    }
}