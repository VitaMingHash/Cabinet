package com.cannan.cabinet.add.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddBillRecordDetailListAdapter
import com.cannan.cabinet.add.bean.AddBillDetailBean
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.lib.*
import com.cannan.lib.framework.BaseActivity
import kotlinx.android.synthetic.main.activity_add_bill_record_detail.*

class AddBillRecordDetailActivity : BaseActivity() {
    lateinit var bean: AddBillAll
    lateinit var adapter: AddBillRecordDetailListAdapter

    companion object {
        val data = "DATA"
        fun start(activity: Activity, bean: AddBillAll) {
            var bundle = Bundle()
            bundle.putSerializable(data, bean)
            var intent = Intent(activity, AddBillRecordDetailActivity::class.java)
            intent.putExtra(data, bundle)
            activity.startActivity(intent)
        }
    }

    override fun getLayoutId(): Int {
        return R.layout.activity_add_bill_record_detail
    }

    override fun initView() {
        add_bill_record_back.setOnClickListener {
            finish()
        }
    }

    override fun initData() {
        bean = intent.getBundleExtra(data)?.getSerializable(data) as AddBillAll
        add_bill_record_recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = AddBillRecordDetailListAdapter()
        add_bill_record_recyclerview.adapter = adapter
        createList(bean.detailList.toMutableList())
    }

    private fun createList(oldList: MutableList<AddDetailBean>) {
        var list: MutableList<AddBillDetailBean> = mutableListOf()
        oldList.forEach {
            var oldBean = toBill(it)
            if (list.size == 0) {
                list.add(oldBean)
            } else {
                list.fc({
                    it.toString() == oldBean.toString()
                }, {
                    it.num++
                }, {
                    it.add(oldBean)
                })

//                var sample =false
//                list.forEachIndexed { index, addBillDetailBean ->
//                    if (addBillDetailBean.toString() == oldBean.toString()) {
//                        addBillDetailBean.num++
//                        sample = true
//                        return@forEachIndexed
//                    }
//                }
//                if(!sample){
//                    list.add(oldBean)
//                }
            }

        }
        adapter.setData(list.toMutableList())
    }

    private fun toBill(oldBean: AddDetailBean): AddBillDetailBean {
        var newBean = AddBillDetailBean()
        newBean.drugCode = oldBean.drugCode
        newBean.name = oldBean.drugBean!!.name
        newBean.kind = oldBean.drugBean!!.kind.toKind()
        newBean.unit = oldBean.drugBean!!.unit.toUnit()
        newBean.num = 1
        newBean.batch = oldBean.batch
        newBean.validity = oldBean.validity
        newBean.factory = oldBean.factory
        newBean.location = oldBean.cabinetName + " " + oldBean.drawerName
        return newBean
    }
}