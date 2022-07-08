package com.cannan.cabinet.main

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.main.adapter.WarningListAdapter
import com.cannan.cabinet.main.presneter.WarnVPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.window.HandleWarnPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.vp.BaseVPActivity
import kotlinx.android.synthetic.main.activity_warn.*

class WarnActivity : BaseVPActivity<WarnVPresenter>() {
    lateinit var alert: AlertCheckUtil
    lateinit var adapter: WarningListAdapter
    var list = listOf<WarnBillBean>()

    override fun getLayoutId(): Int {
        return R.layout.activity_warn
    }

    override fun initView() {
        alert = AlertCheckUtil.Builder(this)
            .addItem("未处置")
            .addItem("已处置")
            .addItem("全部")
            .setSize(172)
            .hideDimAmount(true)
            .setOnItemClickListener { s, i, dialog ->
                getType(i)
                add.text = s
                dialog.dismiss()
            }
            .setCheckedPosition(0)
            .build(add)

        close.clickSingle {
            finish()
        }
        add.clickSingle {
            alert.show()
        }
        clear_all.clickSingle {
            PopManager.showEditPop(HandleWarnPopupView(this, "", null))
        }
    }

    override fun initData() {
        changeWindow()
        p?.getWarningNum()
        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = WarningListAdapter {
            PopManager.showEditPop(HandleWarnPopupView(this, "", it))
        }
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
        this.list = list
        var num = 0
        list.forEach {
            if (it.status == 0) {
                num++
            }
        }
        getType(alert.checkPosition)
    }

    fun getType(type: Int) {
        var showList = mutableListOf<WarnBillBean>()
        when (type) {
            0 -> {
                list.forEach {
                    if (it.status == 0) {
                        showList.add(it)
                    }
                }
            }

            1 -> {
                list.forEach {
                    if (it.status == 1) {
                        showList.add(it)
                    }
                }
            }

            2 -> {
                showList.addAll(list)
            }
        }
        adapter.setData(showList)
    }
}