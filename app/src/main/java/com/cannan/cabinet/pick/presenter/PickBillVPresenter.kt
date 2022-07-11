package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.KIND
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.activity.PickBillActivity
import com.cannan.cabinet.pick.bean.PickBillListBean
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class PickBillVPresenter : BaseVPresenter<PickBillActivity>() {

    fun getDrugList() {
        pool {
            var list = Bs.instance.getDrugDao().getDrugAll()

            var datslist = Bs.instance.getDataDao().getAllDrug()
            var drugCodeSet = mutableSetOf<String>()
            var drugCodeMap = mutableMapOf<String, Int>()
            datslist.forEach {
                drugCodeSet.add(it.drugCode)
            }

            datslist.forEach {
                var i = drugCodeMap[it.drugCode]
                if (i == null) {
                    i = 1
                } else {
                    i++
                }
                drugCodeMap[it.drugCode] = i
            }

            var currentList = mutableListOf<DrugBean>()
            drugCodeSet.forEach { drugCode ->
                list.forEach {
                    if (drugCode == it.drugCode) {
                        currentList.add(it)
                        return@forEach
                    }
                }
            }

            var parameter = ParameterData()
            var map = parameter.getValueToParameterMapIntMap()
            var drugList = mutableListOf<PickBillListBean>()
            currentList.forEach {
                var bean = PickBillListBean()
                bean.drugCode = it.drugCode
                bean.kind = it.kind
                bean.kindName = map?.get(KIND)?.get(it.kind)!!.key
                bean.name = it.name
                bean.allNum = drugCodeMap[it.drugCode]!!
                bean.unit = it.unit
                bean.unitName = map?.get(UNIT)?.get(it.unit)!!.key
                drugList.add(bean)
            }
            MainLooper.runOnUiThread {
                (v as PickBillActivity).showList(drugList)
            }
        }
    }

    /**
     * 添加药单
     */
    fun addBill(list: MutableList<PickBillListBean>) {
        if (list.size == 0) {
            return
        }
        pool {
            var pickBillBean = PickBillBean(TimeUtil.getCurrentTime(), MainActivity.userCode, MainActivity.userName, MainActivity.userCode, System.currentTimeMillis(), 0, System.currentTimeMillis(), 0, 1)
            Bs.instance.getPickBillDao().insert(pickBillBean)

            var unpickList = mutableListOf<UnPickBillBean>()
            list.forEach {
                if (it.clicked) {
                    var bean = UnPickBillBean(pickBillBean.pickBillCode, MainActivity.userCode, it.drugCode, it.name, it.kind, it.unit, it.num, 0)
                    unpickList.add(bean)
                }
            }
            Bs.instance.getUnPickBillDao().insert(unpickList)
        }
        MainLooper.runOnUiThread {
            (v as PickBillActivity).finish()
        }
    }


}