package com.cannan.cabinet.reback.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class RebackMainPresenter : BasePresenter() {

    fun addBill() {
        pool {
            val drugList = Bs.instance.getDrugDao().getDrugAll()
            drugList.forEach {
                LogUtil.e("11111", it)
            }

            val addBillBean = AddBillBean(TimeUtil.getCurrentTime(), MainActivity.personCode, MainActivity.personName, MainActivity.personCode, 0, 0, 0, 1, 0)
            Bs.instance.getAddBillDao().insert(addBillBean)

            val unList = mutableListOf<UnAddBillBean>()
            drugList.forEach {
                val unBillBean = UnAddBillBean(addBillBean.addBillCode, MainActivity.personCode, it.drugCode, it.name, it.kind, it.unit, 2, 0)
                unList.add(unBillBean)
            }
            Bs.instance.getUnAddBillDao().insert(unList)

        }
    }

    fun getAddBill() {
        pool {
            val list = Bs.instance.getAddBillDao().getUnAddedBill(MainActivity.personCode)
            val map = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                list.observe(v as RebackMainFragment){
                    (v as RebackMainFragment).showAddBill(it, map)
                }
            }

            val addList = Bs.instance.getAddBillDao().getAddBill(MainActivity.personCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                addList.observe(v as RebackMainFragment){
                    (v as RebackMainFragment).showAddedBill(it, addmap)
                }
            }
        }
    }
}