package com.cannan.cabinet.pick.activity

import android.content.Intent
import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.room.Ignore
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.VerifyAdapter
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil
import kotlinx.android.synthetic.main.activity_verify_pick.*
import org.greenrobot.eventbus.EventBus

class VerifyPickActivity : BaseActivity() {
    lateinit var adapter: VerifyAdapter
    lateinit var gridBeanList: GridBeanList
    lateinit var drawerBean: DrawerBean
    var position: Int = -1
    var unPickBillBean: UnPickBillBean? = null
    var unPickAll: UnPickBillAll? = null

    override fun getLayoutId(): Int {
        return R.layout.activity_verify_pick
    }

    override fun initView() {
        err.clickSingle {
            fail()
        }
        close.clickSingle {
            fail()
        }
        success.clickSingle {
            success()
            finish()
        }
    }

    override fun initData() {
        changeWindow()
        gridBeanList = intent.getSerializableExtra(DATA) as GridBeanList
        drawerBean = intent.getSerializableExtra(DATA2) as DrawerBean
        unPickBillBean = intent.getSerializableExtra(DATA3) as UnPickBillBean?
        unPickAll = intent.getSerializableExtra(DATA5) as UnPickBillAll?
        position = intent.getIntExtra(DATA4, -1)
        code.text = drawerBean.drugCode
        kind.text = drawerBean.kindName
        unit.text = drawerBean.unitName

        if (unPickBillBean != null) {
            need_add_num.text = (unPickBillBean!!.num - unPickBillBean!!.pickedNum).toString()
        }
        added_num.text = gridBeanList.list.size.toString()

        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = VerifyAdapter()
        recyclerview.adapter = adapter

        var list = mutableListOf<VerifyBean>()
        gridBeanList.list.forEach { gridbean ->
            list.fc({
                gridbean.batch == it.batch && gridbean.validity == it.validity && gridbean.factory == it.factory
            }, {
                it.num++
            }, {
                var verifyBean = VerifyBean()
                verifyBean.batch = gridbean.batch
                verifyBean.validity = gridbean.validity
                verifyBean.factory = gridbean.factory
                it.add(verifyBean)
            })
        }
        adapter.setData(list)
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


    private fun success() {
        pool {
            if (unPickBillBean != null) {
                var dataList = mutableListOf<DataBean>()
                var pickDetailList = mutableListOf<PickDetailBean>()

                gridBeanList.list.forEach {
//                    var dataBean = DataBean(unPickBillBean!!.pickBillCode, drawerBean.cabinetCode, drawerBean.drawerCode, it.code, drawerBean.drugCode, "1", 1, "", it.batch, it.validity, it.factory, System.currentTimeMillis(), MainActivity.personCode)
//                    dataList.add(dataBean)

                    var dataBean = it.dataBean
                    if (dataBean != null) {
                        dataBean?.type = "2"
                        dataList.add(dataBean)
                    }

                    var pickDetail = PickDetailBean()
                    pickDetail.pickBillCode = unPickBillBean!!.pickBillCode
                    pickDetail.cabinetCode = drawerBean.cabinetCode
                    pickDetail.cabinetName = drawerBean.cabinetName
                    pickDetail.drawerCode = drawerBean.drawerCode
                    pickDetail.drawerName = drawerBean.drawerName
                    pickDetail.gridCode = it.code.toString()
                    pickDetail.gridName = it.code.toString()
                    pickDetail.drugCode = drawerBean.drugCode
                    pickDetail.createTime = System.currentTimeMillis()
                    pickDetail.num = 1
                    pickDetail.batch = it.batch
                    pickDetail.validity = it.validity
                    pickDetail.factory = it.factory
                    pickDetailList.add(pickDetail)
                }
                Bs.instance.getDataDao().updateList(dataList)
                Bs.instance.getPickDetailDao().insertList(pickDetailList)
            } else if (unPickAll != null) {
                var addNum = 0
                gridBeanList.list.forEach {
                    if (it.finish) {
                        addNum++
                    }
                }
                var unPickBillBean = UnPickBillBean(
                    unPickAll?.billBean?.pickBillCode.toString(),
                    MainActivity.userCode,
                    drawerBean.drugCode,
                    drawerBean.drugName,
                    drawerBean.kind,
                    drawerBean.unit,
                    addNum,
                    addNum,
                    1
                )
                Bs.instance.getUnPickBillDao().insert(unPickBillBean)

                var dataList = mutableListOf<DataBean>()
                gridBeanList.list.forEach {
                    var bean = it.dataBean
                    if (bean != null) {
                        bean.type = "2"
                        dataList.add(bean)
                    }
                }
                Bs.instance.getDataDao().updateList(dataList)

                var pickDetail = mutableListOf<PickDetailBean>()
                gridBeanList.list.forEach {
                    var pickDetailBean = PickDetailBean()
                    pickDetailBean.pickBillCode = unPickAll?.billBean?.pickBillCode.toString()
                    pickDetailBean.cabinetCode = drawerBean.cabinetCode
                    pickDetailBean.cabinetName = drawerBean.cabinetName
                    pickDetailBean.drawerCode = drawerBean.drawerCode
                    pickDetailBean.drawerName = drawerBean.drawerName
                    pickDetailBean.gridCode = it.dataBean?.gridCode.toString()
                    pickDetailBean.gridName = ""
                    pickDetailBean.drugCode = it.dataBean?.drugCode.toString()
                    pickDetailBean.createTime = System.currentTimeMillis()
                    pickDetailBean.num = 1
                    pickDetailBean.batch = it.dataBean?.batch.toString()
                    pickDetailBean.validity = it.dataBean?.validity.toString()
                    pickDetailBean.factory = it.dataBean?.factory.toString()
                    pickDetailBean.qrcode = ""
                    pickDetail.add(pickDetailBean)
                }
                Bs.instance.getPickDetailDao().insertList(pickDetail)
                EventBus.getDefault().post(unPickAll?.billBean)
            } else {
                var pickBillBean = PickBillBean(
                    TimeUtil.getCurrentTime(),
                    MainActivity.userCode,
                    MainActivity.userName,
                    MainActivity.userName,
                    System.currentTimeMillis(),
                    0,
                    System.currentTimeMillis(),
                    1,
                    0
                )
                Bs.instance.getPickBillDao().insert(pickBillBean)
                var addNum = 0
                gridBeanList.list.forEach {
                    if (it.finish) {
                        addNum++
                    }
                }
                var unPickBillBean = UnPickBillBean(
                    pickBillBean.pickBillCode,
                    MainActivity.userCode,
                    drawerBean.drugCode,
                    drawerBean.drugName,
                    drawerBean.kind,
                    drawerBean.unit,
                    addNum,
                    addNum,
                    1
                )
                Bs.instance.getUnPickBillDao().insert(unPickBillBean)

                var dataList = mutableListOf<DataBean>()
                gridBeanList.list.forEach {
                    var bean = it.dataBean
                    if (bean != null) {
                        bean.type = "2"
                        dataList.add(bean)
                    }
                }
                Bs.instance.getDataDao().updateList(dataList)


                var pickDetail = mutableListOf<PickDetailBean>()
                gridBeanList.list.forEach {
                    var pickDetailBean = PickDetailBean()
                    pickDetailBean.pickBillCode = pickBillBean.pickBillCode
                    pickDetailBean.cabinetCode = drawerBean.cabinetCode
                    pickDetailBean.cabinetName = drawerBean.cabinetName
                    pickDetailBean.drawerCode = drawerBean.drawerCode
                    pickDetailBean.drawerName = drawerBean.drawerName
                    pickDetailBean.gridCode = it.dataBean?.gridCode.toString()
                    pickDetailBean.gridName = ""
                    pickDetailBean.drugCode = it.dataBean?.drugCode.toString()
                    pickDetailBean.createTime = System.currentTimeMillis()
                    pickDetailBean.num = 1
                    pickDetailBean.batch = it.dataBean?.batch.toString()
                    pickDetailBean.validity = it.dataBean?.validity.toString()
                    pickDetailBean.factory = it.dataBean?.factory.toString()
                    pickDetailBean.qrcode = ""
                    pickDetail.add(pickDetailBean)
                }
                Bs.instance.getPickDetailDao().insertList(pickDetail)
                EventBus.getDefault().post(pickBillBean)
            }


            MainLooper.runOnUiThread {
                var removeBean = RemoveBean()
                if (position != -1) {
                    removeBean.position = position
                }
                EventBus.getDefault().post(removeBean)
            }
        }

    }

    private fun fail() {
        var intent = Intent()
        setResult(OPEN_DRAWER, intent)
        finish()
    }

}