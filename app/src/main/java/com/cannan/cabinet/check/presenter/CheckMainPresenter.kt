package com.cannan.cabinet.check.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.check.fragment.CheckMainFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class CheckMainPresenter : BasePresenter() {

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

    fun getCheckedBill() {
        Bs.instance.getCabinetDao().getAllCabinet().observe(v as CheckMainFragment) {
            (v as CheckMainFragment).showCabinet(it)
        }



        Bs.instance.getCheckDrugDao().getCheckedBill(MainActivity.personCode).observe(v as CheckMainFragment) {
            (v as CheckMainFragment).showCheckedList(it)
        }
    }
}