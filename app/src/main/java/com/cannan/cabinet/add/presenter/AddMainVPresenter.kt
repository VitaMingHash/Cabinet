package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMainVPresenter : BaseVPresenter<AddMainFragment>() {

    fun addBill() {
        pool {
            val drugList = Bs.instance.getDrugDao().getDrugAll()
            drugList.forEach {
                LogUtil.e("11111", it)
            }

            val addBillBean = AddBillBean(
                TimeUtil.getCurrentTime(),
                MainActivity.userCode,
                MainActivity.userName,
                MainActivity.userCode,
                0,
                0,
                0,
                1,
                0
            )
            Bs.instance.getAddBillDao().insert(addBillBean)

            val unList = mutableListOf<UnAddBillBean>()
            drugList.forEach {
                val unBillBean = UnAddBillBean(
                    addBillBean.addBillCode,
                    MainActivity.userCode,
                    it.drugCode,
                    it.name,
                    it.kind,
                    it.unit,
                    2,
                    0
                )
                unList.add(unBillBean)
            }
            Bs.instance.getUnAddBillDao().insert(unList)

        }
    }

    fun getAddBill() {
        pool {
            val list = Bs.instance.getAddBillDao().getUnAddedBill(MainActivity.userCode)
            val map = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                v?.let {
                    list.observe(it) {
                        v?.showAddBill(it, map)
                    }
                }
            }

            val addList = Bs.instance.getAddBillDao().getAddBill(MainActivity.userCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                v?.let {
                    addList.observe(it) {
                        v?.showAddedBill(it, addmap)
                    }
                }
            }
        }
    }
}