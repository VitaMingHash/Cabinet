package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.pick.activity.PickMainActivity
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/16
 *
 */
class PickMainPresenter : BasePresenter() {

    fun getUnPickList() {
        pool {
            val list = Bs.instance.getPickBillDao().getUnPickBill("00001")

            var mutList = mutableListOf<PickBillMainBean<UnPickBillBean>>()

            list.forEach {
                var hasCode = false
                it.detailList.forEach {
                    if (it.status == 0) {
                        hasCode = true
                        return@forEach
                    }
                }
                if (hasCode) {
                    var bean = PickBillMainBean<UnPickBillBean>()
                    bean.addBillCode = it.billBean.pickBillCode
                    bean.personName = it.billBean.personName
                    bean.billCreatePerson = it.billBean.billCreatePerson
                    bean.billCreateTime = it.billBean.createTime
                    bean.addTime = it.billBean.pickTime
                    bean.createTime = it.billBean.createTime
                    bean.type = it.billBean.type
                    var drugSet: MutableSet<String> = mutableSetOf()
                    it.detailList?.forEach {
                        drugSet.add(UnAddBillBean@ it.name)
                    }
                    bean.drug = DtUtil.converToString(drugSet)
                    bean.list = it.detailList.toMutableList()
                    mutList.add(bean)
                }
            }
            MainLooper.runOnUiThread {
                (v as PickMainActivity).showList(mutList)
            }

        }
    }

    fun getRecordList() {
        pool {
            val dao = Bs.instance.getPickBillDao()
            val drawerList = dao.getPickedBill("00001")

            val drugCodeSet = mutableSetOf<String>()
            drawerList.forEach {
                it.detailList.forEach {
                    drugCodeSet.add(it.drugCode)
                }
            }
            val drugDao = Bs.instance.getDrugDao()
            val drugList = drugDao.getDrugList(drugCodeSet)


            var drugMap = drugList.map {
                it.drugCode to it
            }.toMap()

            drawerList.forEach {
                it.detailList.forEach {
                    it.drugBean = drugMap.get(it.drugCode)!!
                }
            }
            MainLooper.runOnUiThread {
                (v as PickMainActivity).showRecordList(drawerList.toMutableList())
            }
        }

    }

}