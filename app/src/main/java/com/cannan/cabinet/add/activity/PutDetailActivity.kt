package com.cannan.cabinet.add.activity

import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.PutDetailListAdapter
import com.cannan.cabinet.add.bean.PutDetailBean
import com.cannan.cabinet.add.bean.PutDetailListBean
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.PutMsgBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.activity_put_detail.*

class PutDetailActivity : BaseActivity() {
    lateinit var putAddBean: PutDetailListBean
    lateinit var adapter: PutDetailListAdapter


    override fun getLayoutId(): Int {
        return R.layout.activity_put_detail
    }

    override fun initView() {
        back.clickSingle {
        }

        err.clickSingle {
            finish()
        }

        complete.clickSingle {
            pool {
                addData()
            }


//            ActivityStackManager().removeActivity(DrawerActivity::class.java)
//            finish()
        }
    }

    override fun initData() {
        putAddBean = intent?.getSerializableExtra(DATA) as PutDetailListBean
        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = PutDetailListAdapter(putAddBean)
        recyclerview.adapter = adapter

        getList()
    }

    private fun getList() {
        var list: MutableList<PutDetailBean> = mutableListOf()
        putAddBean.list.forEach {
            if (it.added) {
                if (list.size == 0) {
                    var bean = PutDetailBean()
                    bean.batch = it.batch
                    bean.validity = it.validity
                    bean.factory = it.factory
                    list.add(bean)
                } else {
                    var samp = false
                    list.forEachIndexed { index, putDetailBean ->
                        if (it.batch == putDetailBean.batch && it.validity == putDetailBean.validity && it.factory == putDetailBean.factory) {
                            putDetailBean.num++
                            samp = true
                            return@forEachIndexed
                        }
                    }
                    if(!samp){
                        var bean = PutDetailBean()
                        bean.batch = it.batch
                        bean.validity = it.validity
                        bean.factory = it.factory
                        list.add(bean)
                    }
                }
            }
        }
        LogUtil.e("111", list)

        adapter.setData(list)
    }

    private fun addData() {

        //生成药品记录
        adapter.list.forEach {
            var list = Bs.instance.getPutMsgDao().getPutMsgByPutMsg("00001", it.batch, it.validity, it.factory)
            if (list.isEmpty()) {
                var putMsgBean = PutMsgBean(it.batch, it.validity, it.factory, "00001", System.currentTimeMillis())
                LogUtil.e("putMsgBean", putMsgBean)
//                Bs.instance.getPutMsgDao().insert(putMsgBean)
            }
        }

        LogUtil.e("putAddBean", putAddBean)
        //生成加药记录 库存数据
        var addDetailList: MutableList<AddDetailBean> = mutableListOf()
        var datalList: MutableList<DataBean> = mutableListOf()

        putAddBean.list.forEach {
            if (it.added) {
                var addDetailBean = AddDetailBean(putAddBean.addBillCode, putAddBean.cabinetCode, putAddBean.cabinetName, putAddBean.drawerCode, putAddBean.drawerName, it.gridCode, it.gridCode, putAddBean.drugCode, System.currentTimeMillis(), 1, it.batch, it.validity, it.factory)
                addDetailList.add(addDetailBean)

//                var dataBean = DataBean(putAddBean.cabinetCode, putAddBean.drawerCode, it.gridCode.toString(), putAddBean.drugCode, "1", 1, "", it.batch, it.validity, it.factory, System.currentTimeMillis(), "00001")
//                datalList.add(dataBean)
            }
        }

        if (addDetailList.isNotEmpty()) {
            Bs.instance.getAddDetailDao().insertList(addDetailList)
        }

        if (datalList.isNotEmpty()) {
            Bs.instance.getDataDao().insertList(datalList)
        }

        var unaddList = Bs.instance.getUnAddBillDao().getAddBillCode(putAddBean.addBillCode)
        unaddList.forEach {
            if (it.kind == putAddBean.kind && it.drugCode == putAddBean.drugCode && it.unit == putAddBean.unit) {
                it.status = 1
                Bs.instance.getUnAddBillDao().update(it)
            }
        }


        var unaddList2 = Bs.instance.getUnAddBillDao().getAddBillCode(putAddBean.addBillCode)
        var hascode = false
        unaddList2.forEach {
            if (it.status == 0) {
                hascode = true
                return@forEach
            }
        }
        if (!hascode) {
            var addbillBean = Bs.instance.getAddBillDao().getAddedBillByCode(putAddBean.addBillCode)
            addbillBean.status = 1
            Bs.instance.getAddBillDao().update(addbillBean)
            MainLooper.runOnUiThread {
                finish()
                ActivityStackManager.instance.removeActivity(DrawerActivity::class.java)
                ActivityStackManager.instance.removeActivity(AddActivity::class.java)
            }
        } else {
            finish()
            ActivityStackManager.instance.removeActivity(DrawerActivity::class.java)
        }
    }
}