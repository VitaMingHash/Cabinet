package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.WarnEvent
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.lib.utils.TimeUtil
import org.greenrobot.eventbus.EventBus

class HandleWarnPopupView(context: Context, number: String, warnBillBean: WarnBillBean) : BaseEditPopupView(context) {

    lateinit var numberTv: TextView
    lateinit var timeTv: TextView
    lateinit var contentTv: TextView
    lateinit var suggestEdit: EditText
    val mWarnBillBean: WarnBillBean
    val mNumberStr: String

    init {
        mWarnBillBean = warnBillBean
        mNumberStr = number

    }

    override fun getImplLayoutId(): Int {
        return R.layout.layout_handle_warn
    }

    override fun getTitle(): String {
        return "处理报警"
    }

    override fun initView() {
        numberTv = findViewById(R.id.handle_warn_number)
        timeTv = findViewById(R.id.handle_warn_time)
        contentTv = findViewById(R.id.handle_warn_content)
        suggestEdit = findViewById(R.id.handle_warn_suggest)
        numberTv.setText(mNumberStr)
        timeTv.setText(TimeUtil.getMainTime())
        contentTv.setText(mWarnBillBean.detail)
    }

    override fun saveEditInfo() {

        submit {
            mWarnBillBean.detail = suggestEdit.text.toString()
            Bs.instance.getWarningDao().update(mWarnBillBean)
            EventBus.getDefault().post(WarnEvent())
        }


    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(suggestEdit.text)
    }
}