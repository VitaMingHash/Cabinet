package com.cannan.cabinet.window

import android.content.Context

class EditDrawerPoupView(context: Context) : BaseEditPopupView(context) {
    override fun getTitle(): String {

        return "1号抽屉"
    }

    override fun initView() {
    }

    override fun saveEditInfo() {
    }

    override fun isSaveEnable(): Boolean {
        return false
    }
}