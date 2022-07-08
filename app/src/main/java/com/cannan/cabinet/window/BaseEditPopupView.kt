package com.cannan.cabinet.window

import android.content.Context
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.util.Log
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.lxj.xpopup.core.DrawerPopupView

abstract class BaseEditPopupView(context: Context) : DrawerPopupView(context), TextWatcher {

    var save_tv: TextView? = null
    lateinit var title_tv: TextView

    fun getCheckPosition(types: List<String>, editText: EditText): Int {
        var checkPosition = 0
        if (!TextUtils.isEmpty(editText.text)) {
            checkPosition = types.indexOf(editText.text.toString())
        }
        if (checkPosition < 0) {
            checkPosition = 0
        }
        return checkPosition
    }

    override fun onCreate() {
        super.onCreate()
        val close_img: ImageView = findViewById(R.id.edit_close_img)
        title_tv = findViewById(R.id.edit_title_tv)
        title_tv.setText(getTitle())
        save_tv = findViewById(R.id.edit_save_btn)
        close_img.clickSingle {
            dialog.dismiss()
        }
        save_tv?.clickSingle {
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

    interface DataUpdateListener {

        fun update()
    }


}