package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.event.WarnEvent
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil
import org.greenrobot.eventbus.EventBus

class HandleWarnPopupView(context: Context, number: String, warnBillBean: WarnBillBean?) :
    BaseEditPopupView(context) {

    lateinit var numberTv: TextView
    lateinit var timeTv: TextView
    lateinit var contentEdit: EditText
    lateinit var suggestEdit1: EditText
    lateinit var suggestEdit2: EditText
    val mWarnBillBean: WarnBillBean?
    val mNumberStr: String
    var isHandled = false
    var currentTime = 0L
    var unDispose = mutableListOf<WarnBillBean>()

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
        contentEdit = findViewById(R.id.handle_warn_content)
        suggestEdit1 = findViewById(R.id.handle_warn_suggest_1)
        suggestEdit2 = findViewById(R.id.handle_warn_suggest_2)
//        suggestEdit.addTextChangedListener(this)
        numberTv.setText(mNumberStr)
        currentTime = System.currentTimeMillis()
        timeTv.setText(TimeUtil.getYMDHm(currentTime))

        if (mWarnBillBean == null) {
            Pool.instance.schedule {
                unDispose = Bs.instance.getWarningDao().getUndisposeAll().toMutableList()
                if (unDispose.isEmpty()) {
                    return@schedule
                }
                MainLooper.runOnUiThread {
                    contentEdit.setText(Constant.getWarningType(unDispose[0].type))
                    suggestEdit1.setText(unDispose[0].remark)
                    suggestEdit2.setText(unDispose[0].remark)
                }
            }
        } else {
            contentEdit.setText(Constant.getWarningType(mWarnBillBean.type))
            suggestEdit1.setText(mWarnBillBean.remark)
            suggestEdit2.setText(mWarnBillBean.remark)
        }



        save_tv?.isEnabled = isSaveEnable()
        if (isHandled) {
            suggestEdit2.visibility = View.VISIBLE
            suggestEdit1.visibility = View.GONE

            save_tv?.apply {
                setText("关闭")
                clickSingle {
                    dialog.dismiss()
                }
            }
        } else {
            suggestEdit2.visibility = View.GONE
            suggestEdit1.visibility = VISIBLE
        }
    }

    override fun saveEditInfo() {
        dialog.dismiss()
        submit {
            if (mWarnBillBean != null) {
                mWarnBillBean.apply {
                    updateTime = currentTime
                    detail = contentEdit.text.toString()
                    remark = suggestEdit1.text.toString()
                    status = 1
                }
                Bs.instance.getWarningDao().update(mWarnBillBean)
            } else {
                if (unDispose.isEmpty()) {
                    return@submit
                }
                unDispose.apply {
                    forEach {
                        it.status = 1
                        it.updateTime = System.currentTimeMillis()
                    }
                }
                Bs.instance.getWarningDao().update(unDispose)
            }

            EventBus.getDefault().post(WarnEvent())
        }


    }

    override fun isSaveEnable(): Boolean {
        return true
    }
}