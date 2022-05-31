package com.cannan.cabinet.add.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddBillDetailGridAdapter
import com.cannan.cabinet.add.adapter.AddBillRecordDetailListAdapter
import com.cannan.cabinet.add.bean.AddBillDetailBean
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.*
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.activity_add_bill_record_detail.*
import org.greenrobot.eventbus.EventBus

class AddBillRecordDetailActivity : BaseActivity() {
    var bean: UnAddBillAll? = null

    lateinit var adapter: AddBillRecordDetailListAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_add_bill_record_detail
    }

    override fun initView() {
        changeSize()
        close.setOnClickListener {
            finish()
        }

    }

    override fun initData() {
        bean = intent.getSerializableExtra(DATA) as UnAddBillAll
        LogUtil.e("1111", bean.toString())
        var drugNum = 0
        var drugAll = 0
        bean?.detailList?.forEach {
            drugAll += it.num
        }
        drugNumTV.text = bean?.detailList?.size.toString()
        drugAllTV.text = drugAll.toString()
        showList(bean)
        recycler.layoutManager = GridLayoutManager(this, 4)
        adapter = AddBillRecordDetailListAdapter()
        recycler.adapter = adapter
    }

    private fun changeSize() {
        var win = this.window
        win.getDecorView().setPadding(0, 0, 0, 0);
        var lp: WindowManager.LayoutParams = win.getAttributes();
        lp.width = 1024
        lp.height = 768
        lp.gravity = Gravity.RIGHT;
        win.setAttributes(lp);
    }


    fun showList(bean: UnAddBillAll?) {
        pool {
            var map = DrugData().getDrugMap()
            var parMap = ParameterData().getValueToParameterMapIntMap()
            MainLooper.runOnUiThread {
                adapter.setData(bean?.detailList!!.toMutableList(), map, parMap)
            }
        }

    }

}