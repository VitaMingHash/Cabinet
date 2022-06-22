package com.cannan.cabinet.reback.activity

import android.content.Intent
import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.VerifyAdapter
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil
import kotlinx.android.synthetic.main.activity_verify.*
import kotlinx.android.synthetic.main.activity_verify_reback.*
import kotlinx.android.synthetic.main.activity_verify_reback.added_num
import kotlinx.android.synthetic.main.activity_verify_reback.close
import kotlinx.android.synthetic.main.activity_verify_reback.code
import kotlinx.android.synthetic.main.activity_verify_reback.err
import kotlinx.android.synthetic.main.activity_verify_reback.kind
import kotlinx.android.synthetic.main.activity_verify_reback.need_add_num
import kotlinx.android.synthetic.main.activity_verify_reback.recyclerview
import kotlinx.android.synthetic.main.activity_verify_reback.success
import kotlinx.android.synthetic.main.activity_verify_reback.unit
import org.greenrobot.eventbus.EventBus

class VerifyRebackActivity : BaseActivity() {
    lateinit var adapter: VerifyAdapter
    lateinit var gridBeanList: GridBeanList
    lateinit var drawerBean: DrawerBean
    var position: Int = -1
    var unAddBillBean: UnAddBillBean? = null
    var unAddBillAll: UnAddBillAll? = null

    override fun getLayoutId(): Int {
        return R.layout.activity_verify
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
        unAddBillBean = intent.getSerializableExtra(DATA3) as UnAddBillBean?
        position = intent.getIntExtra(DATA4, -1)
        unAddBillAll = intent.getSerializableExtra(DATA5) as UnAddBillAll?

        code.text = drawerBean.drugCode
        kind.text = drawerBean.kindName
        unit.text = drawerBean.unitName

        if (unAddBillBean != null) {
            need_add_num.text = (unAddBillBean!!.num - unAddBillBean!!.addedNum).toString()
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

    private fun fail() {
        var intent = Intent()
        setResult(OPEN_DRAWER, intent)
        finish()
    }

    private fun success() {
        pool {
            var dataList = mutableListOf<DataBean>()
            var addDetailList = mutableListOf<AddDetailBean>()
            if (unAddBillBean != null) {
                //添加数据到Data表、AddDetail表
                gridBeanList.list.forEach {
                    var dataBean = DataBean(
                        unAddBillBean!!.addBillCode,
                        drawerBean.cabinetCode,
                        drawerBean.drawerCode,
                        it.code,
                        drawerBean.drugCode,
                        "1",
                        1,
                        "",
                        it.batch,
                        it.validity,
                        it.factory,
                        System.currentTimeMillis(),
                        MainActivity.userCode
                    )
                    dataList.add(dataBean)

                    var addDetail = AddDetailBean()
                    addDetail.addBillCode = unAddBillBean!!.addBillCode
                    addDetail.cabinetCode = drawerBean.cabinetCode
                    addDetail.cabinetName = drawerBean.cabinetName
                    addDetail.drawerCode = drawerBean.drawerCode
                    addDetail.drawerName = drawerBean.drawerName
                    addDetail.gridCode = it.code.toString()
                    addDetail.gridName = it.code.toString()
                    addDetail.drugCode = drawerBean.drugCode
                    addDetail.createTime = System.currentTimeMillis()
                    addDetail.num = 1
                    addDetail.batch = it.batch
                    addDetail.validity = it.validity
                    addDetail.factory = it.factory
                    addDetailList.add(addDetail)
                }
                Bs.instance.getDataDao().insertList(dataList)
                Bs.instance.getAddDetailDao().insertList(addDetailList)
            } else if (unAddBillAll != null) {
                var addNum = 0
                gridBeanList.list.forEach {
                    var dataBean = DataBean(
                        unAddBillAll?.billBean!!.addBillCode,
                        drawerBean.cabinetCode,
                        drawerBean.drawerCode,
                        it.code,
                        drawerBean.drugCode,
                        "1",
                        1,
                        "",
                        it.batch,
                        it.validity,
                        it.factory,
                        System.currentTimeMillis(),
                        MainActivity.userCode
                    )
                    dataList.add(dataBean)
                    addNum++
                    var addDetail = AddDetailBean()
                    addDetail.addBillCode = unAddBillAll?.billBean!!.addBillCode
                    addDetail.cabinetCode = drawerBean.cabinetCode
                    addDetail.cabinetName = drawerBean.cabinetName
                    addDetail.drawerCode = drawerBean.drawerCode
                    addDetail.drawerName = drawerBean.drawerName
                    addDetail.gridCode = it.code.toString()
                    addDetail.gridName = it.code.toString()
                    addDetail.drugCode = drawerBean.drugCode
                    addDetail.createTime = System.currentTimeMillis()
                    addDetail.num = 1
                    addDetail.batch = it.batch
                    addDetail.validity = it.validity
                    addDetail.factory = it.factory
                    addDetailList.add(addDetail)
                }
                Bs.instance.getDataDao().insertList(dataList)
                var unAddBillBean = UnAddBillBean(
                    unAddBillAll?.billBean!!.addBillCode,
                    MainActivity.userCode,
                    drawerBean.drugCode,
                    drawerBean.drugName,
                    drawerBean.kind,
                    drawerBean.unit,
                    addNum,
                    addNum,
                    1
                )

                Bs.instance.getAddDetailDao().insertList(addDetailList)
                Bs.instance.getUnAddBillDao().insert(unAddBillBean)
                EventBus.getDefault().post(unAddBillAll?.billBean)
            } else {
                var addBillBean = AddBillBean(
                    TimeUtil.getCurrentTime(),
                    MainActivity.userCode,
                    MainActivity.userName,
                    MainActivity.userName,
                    System.currentTimeMillis(),
                    0,
                    System.currentTimeMillis(),
                    2,
                    0
                )
                Bs.instance.getAddBillDao().insert(addBillBean)
                var addNum = 0
                gridBeanList.list.forEach {
                    var dataBean = DataBean(
                        addBillBean.addBillCode,
                        drawerBean.cabinetCode,
                        drawerBean.drawerCode,
                        it.code,
                        drawerBean.drugCode,
                        "1",
                        1,
                        "",
                        it.batch,
                        it.validity,
                        it.factory,
                        System.currentTimeMillis(),
                        MainActivity.userCode
                    )
                    dataList.add(dataBean)
                    addNum++
                    var addDetail = AddDetailBean()
                    addDetail.addBillCode = addBillBean.addBillCode
                    addDetail.cabinetCode = drawerBean.cabinetCode
                    addDetail.cabinetName = drawerBean.cabinetName
                    addDetail.drawerCode = drawerBean.drawerCode
                    addDetail.drawerName = drawerBean.drawerName
                    addDetail.gridCode = it.code.toString()
                    addDetail.gridName = it.code.toString()
                    addDetail.drugCode = drawerBean.drugCode
                    addDetail.createTime = System.currentTimeMillis()
                    addDetail.num = 1
                    addDetail.batch = it.batch
                    addDetail.validity = it.validity
                    addDetail.factory = it.factory
                    addDetailList.add(addDetail)
                }
                Bs.instance.getDataDao().insertList(dataList)
                var unAddBillBean = UnAddBillBean(
                    addBillBean.addBillCode,
                    MainActivity.userCode,
                    drawerBean.drugCode,
                    drawerBean.drugName,
                    drawerBean.kind,
                    drawerBean.unit,
                    addNum,
                    addNum,
                    1
                )

                Bs.instance.getAddDetailDao().insertList(addDetailList)
                Bs.instance.getUnAddBillDao().insert(unAddBillBean)
                EventBus.getDefault().post(addBillBean)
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
}