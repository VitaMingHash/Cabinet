package com.cannan.cabinet.reback.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddBillDetailGridAdapter
import com.cannan.cabinet.add.adapter.AddBillRecordDetailListAdapter
import com.cannan.cabinet.add.bean.AddBillDetailBean
import com.cannan.cabinet.add.bean.AddRecordBean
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

class RebackBillRecordDetailActivity : BaseActivity() {
    var bean: UnAddBillAll? = null

    lateinit var adapter: AddBillRecordDetailListAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_reback_bill_record_detail
    }

    override fun initView() {
        changeSize()
        close.clickSingle {
            finish()
        }
    }

    override fun initData() {
        bean = intent.getSerializableExtra(DATA) as UnAddBillAll
        LogUtil.e("-------", bean.toString())
        recycler.layoutManager = GridLayoutManager(this, 4)
        adapter = AddBillRecordDetailListAdapter()
        recycler.adapter = adapter
        if (bean != null) {
            pool {
                getList(bean!!.billBean.addBillCode)
            }
        }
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

    fun getList(addBillCode: String) {
        var detailList = Bs.instance.getAddDetailDao().getDetailByCode(addBillCode)
        var recordBeanList = mutableListOf<AddRecordBean>()
        var map = DrugData().getDrugMap()
        var parMap = ParameterData().getValueToParameterMapIntMap()

        detailList.forEach { addDetailBean ->
            recordBeanList.fc({
                it.drugCode == addDetailBean.drugCode
            }, {
                it.realNum++
            }, {
                var addRecordBean = AddRecordBean()
                addRecordBean.drugCode = addDetailBean.drugCode
                addRecordBean.realNum = 1
                addRecordBean.name = map[addDetailBean.drugCode]?.name.toString()
                it.add(addRecordBean)

            })
        }
        MainLooper.runOnUiThread {
            adapter.setData(recordBeanList, map, parMap)

            drugNumTV.text = recordBeanList.size.toString()
            var allNum = 0
            recordBeanList.forEach {
                allNum += it.realNum
            }
            drugAllTV.text = allNum.toString()
        }
    }

}