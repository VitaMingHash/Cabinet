package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.pick.activity.PickActivity
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.lib.fa
import com.cannan.lib.framework.vp.BaseVPresenter


/**
 * @author Ming
 * 2022/5/10
 * 加药
 */
class PickVPresenter : BaseVPresenter<PickActivity>() {
    var putBeanList: MutableList<PutAddBean> = mutableListOf()

    fun measureDrawer(bean: PickBillMainBean<UnPickBillBean>) {
        pool {
            var drugCodeSet = mutableSetOf<String>()

            bean.list?.forEach {
                drugCodeSet.add(it.drugCode)
            }
            var dataList = Bs.instance.getDataDao().getDataByDrugCode(drugCodeSet.toList())
            var drugToDrawer = mutableMapOf<String, String>()
            var drawerToNumMap = mutableMapOf<String, MutableMap<String, Int>>()
            dataList.toMutableList().fa({
                drawerToNumMap[it.drawerCode] == null
            }, {
                drugToDrawer[it.drugCode] = it.drawerCode
                var map = mutableMapOf<String, Int>()
                map[it.drugCode] = 1
                drawerToNumMap[it.drawerCode] = map
            }, {
                drugToDrawer[it.drugCode] = it.drawerCode
                val num = drawerToNumMap[it.drawerCode]?.get(it.drugCode)
                drawerToNumMap[it.drawerCode]?.set(it.drugCode, num!! + 1)
            })

            drugCodeSet.forEach {
                drugToDrawer[it]
            }


        }
    }


    fun reload() {

    }
}