package com.cannan.cabinet.main

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.main.adapter.WarningListAdapter
import com.cannan.cabinet.main.presneter.WarnPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.lib.framework.BaseMVPActivity
import kotlinx.android.synthetic.main.activity_warn.*

class WarnActivity : BaseMVPActivity<WarnPresenter>() {
    lateinit var alert: AlertCheckUtil
    lateinit var adapter: WarningListAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_warn
    }

    override fun initView() {
        alert = AlertCheckUtil.Builder(this)
                .addItem("全部")
                .addItem("未处置")
                .addItem("已处置")
                .setSize(172)
                .hideDimAmount(true)
                .setOnItemClickListener { s, i ->
                    add.text = s
                }
                .setCheckedPosition(0)
                .build(add)

        close.setOnClickListener {
            finish()
        }
        add.setOnClickListener {
            alert.show()
        }
    }

    override fun initData() {
        changeWindow()
        p?.getWarningNum()
        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = WarningListAdapter()
        recyclerview.adapter = adapter
    }

    private fun changeWindow() {
        var win = this.window
        win.setDimAmount(0f)
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.RIGHT
        win.setAttributes(lp)
    }

    fun showList(list: List<WarnBillBean>) {
        var num = 0
        list.forEach {
            if (it.status == 0) {
                num++
            }
        }
        warning_num.text = num.toString()
        adapter.setData(list.toMutableList())
    }


}