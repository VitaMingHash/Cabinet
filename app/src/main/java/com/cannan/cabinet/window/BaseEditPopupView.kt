package com.cannan.cabinet.window

import android.app.AlertDialog
import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.lib.framework.BaseActivity
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.core.DrawerPopupView
import kotlin.math.log

abstract class BaseEditPopupView(context: Context) : DrawerPopupView(context), TextWatcher {

    var save_tv: TextView? = null
    lateinit var title_tv: TextView

    override fun onCreate() {
        super.onCreate()
        val close_img: ImageView = findViewById(R.id.edit_close_img)
        title_tv = findViewById(R.id.edit_title_tv)
        title_tv.setText(getTitle())
        save_tv = findViewById(R.id.edit_save_btn)
        close_img.setOnClickListener {
            dialog.dismiss()
        }
        save_tv?.setOnClickListener {
            saveEditInfo()
        }
        initView()
    }

    fun submit(runnable: Runnable) {
        (context as BaseActivity).pool(runnable)
    }

    abstract fun getTitle(): String

    abstract fun initView()

    open fun saveEditInfo() {

    }

    open fun isSaveEnable(): Boolean {
        return false
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {


    }


    override fun afterTextChanged(s: Editable?) {

        printDebug("afterTextChange__");
        save_tv?.isEnabled = isSaveEnable()


    }

    fun printDebug(message: String) {
        Log.d("BasePop", message)
    }


}