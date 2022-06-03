package com.cannan.cabinet.main

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.AddActivityListAdapter
import com.cannan.cabinet.add.adapter.AddBillGridAdapter
import com.cannan.cabinet.add.adapter.VerifyAdapter
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.adapter.WarningListAdapter
import com.cannan.cabinet.main.presneter.WarnPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_add.*
import kotlinx.android.synthetic.main.activity_warn.*

class WarnActivity : BaseMVPActivity<WarnPresenter>() {
    lateinit var adapter: WarningListAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_warn
    }

    override fun initView() {
        close.setOnClickListener {
            finish()
        }
        add.setOnClickListener {
            pool {
                var list = mutableListOf<WarnBillBean>()
                var bean1 = WarnBillBean(MainActivity.personCode, "测试内容测试内容11111", 1, 1, "测试", 0, System.currentTimeMillis())
                list.add(bean1)
                Bs.instance.getWarningDao().insert(list)
            }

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