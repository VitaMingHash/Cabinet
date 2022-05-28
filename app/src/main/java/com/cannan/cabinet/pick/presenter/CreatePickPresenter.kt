package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.pick.activity.CreatePickActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/16
 *
 */
class CreatePickPresenter : BasePresenter() {


    fun getDrugList() {
        pool {
            var drugToBeanMap = mutableMapOf<String, DrugBean>()
            var drugList = Bs.instance.getDrugDao().getDrugAll()
            drugList.forEach {
                drugToBeanMap[it.drugCode] = it
            }

            var dataList = Bs.instance.getDataDao().getAllDrug()
            var drugToNumMap = mutableMapOf<String, Int>()
            var drugSet = mutableSetOf<String>()
            dataList.forEach { dataBean ->
                drugSet.add(dataBean.drugCode)
                var dataNum = drugToNumMap[dataBean.drugCode]
                if (dataNum == null) {
                    drugToNumMap[dataBean.drugCode] = 1
                } else {
                    drugToNumMap[dataBean.drugCode] = dataNum + 1
                }
            }
            (v as CreatePickActivity).initList(drugSet, drugToBeanMap, drugToNumMap)
        }
    }

    fun createUnPickBill() {
        pool {
            if ((v as CreatePickActivity).adapter.list.size == 0) {
                (v as CreatePickActivity).finish()
            }
            var bean = PickBillBean(TimeUtil.getCurrentTime(), "00001", "张三","张三", System.currentTimeMillis(), 0, System.currentTimeMillis())
            Bs.instance.getPickBillDao().insert(bean)
            var unPickBillList: MutableList<UnPickBillBean> = mutableListOf()
            (v as CreatePickActivity).adapter.list.forEach {
                var unbean = UnPickBillBean(bean.pickBillCode, bean.personCode, it.drugCode, it.name, it.kind, it.unit, it.num, 0)
                unPickBillList.add(unbean)
            }
            Bs.instance.getUnPickBillDao().insert(unPickBillList.toMutableList())
            (v as CreatePickActivity).finish()
        }
    }
}