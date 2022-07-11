package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.pick.fragment.StartPickFragment
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
class StartPickVPresenter : BaseVPresenter<StartPickFragment>() {

    fun getList(billCode: String) {
        pool {
            val emptyNum = DataData().getEmptyNum()
            var bean: UnPickBillAll? = null
            var pickedBean: List<PickDetailBean>?
            val drugMap = DrugData().getDrugMap()
            val parMap = ParameterData().getValueToParameterMapIntMap()
            val dataMap = DataData().getDrawerToData()
            if (billCode != "") {
                bean = Bs.instance.getPickBillDao().getUnPickedByCode(billCode)
                pickedBean = Bs.instance.getPickDetailDao().getDetailByCode(billCode)
                bean.detailList.forEach { un ->
                    pickedBean.forEach {
                        if (un.drugCode == it.drugCode) {
                            un.pickedNum++
                        }
                    }
                }
                MainLooper.runOnUiThread {
                    (v as StartPickFragment).showDrugList(bean, drugMap, parMap)
                }
                bean.detailList[0].clicked = true
            }

            val cabinetData = CabinetData().getData()
            var cabinetList = mutableListOf<AddCabinetBean>()
            cabinetData.cabinetSet.forEach {
                val cabinetBean = AddCabinetBean()
                cabinetBean.cabinetCode = cabinetData.cabinetCodeToBean[it]!!.deviceCode
                cabinetBean.cabinetName = cabinetData.cabinetCodeToBean[it]!!.deviceName
                val drawerList = mutableListOf<DrawerBean>()
                cabinetData.cabinetToDrawerListMap[it]?.forEach {
                    val drawerBean = DrawerBean()
                    drawerBean.cabinetCode = it.paramCode
                    drawerBean.cabinetName = cabinetData.cabinetCodeToBean[it.paramCode]!!.deviceName
                    drawerBean.drawerCode = it.deviceCode
                    drawerBean.drawerName = it.deviceName
                    drawerBean.type = it.type
                    if (it.type == 2 || it.type == 3) {
                        drawerBean.drugCode = it.drugCode
                        var drugBean = drugMap[it.drugCode]
                        if (drugBean != null) {
                            drawerBean.drugName = drugBean.name
                            drawerBean.kind = drugBean.kind
                            drawerBean.unit = drugBean.unit
                            drawerBean.kindName = parMap.get(KIND)?.get(drugBean.kind)?.key.toString()
                            drawerBean.unitName = parMap.get(UNIT)?.get(drugBean.unit)?.key.toString()
                        }
                        drawerBean.paramCode = it.paramCode
                        drawerBean.allNum = it.width * it.height
                        drawerBean.width = it.width
                        drawerBean.height = it.height
                        val list = dataMap[it.deviceCode]
                        if (list != null) {
                            drawerBean.dataList = list
                        }
                        val num = dataMap[it.deviceCode]?.size
                        if (num != null) {
                            drawerBean.converNum = num.toInt()
                        } else {
                            drawerBean.converNum = 0
                        }
                        drawerBean.emptyNum = drawerBean.allNum - drawerBean.converNum
                    }
                    drawerList.add(drawerBean)
                }
                cabinetBean.drawerList = drawerList
                cabinetList.add(cabinetBean)
            }
            if (billCode != "") {
                cabinetList = refreshList(bean!!.detailList[0], cabinetList)
                cabinetList[0].clicked = true
            }
            MainLooper.runOnUiThread {
                (v as StartPickFragment).showCabinet(emptyNum, cabinetList)
            }
        }
    }

    fun refreshList(bean: UnPickBillBean, list: MutableList<AddCabinetBean>): MutableList<AddCabinetBean> {
        list.forEach {
            it.drawerList.forEach {
                if (it.converNum == 0) {
                    return@forEach
                }
                it.checked = it.drugCode == bean.drugCode
            }
        }
        return list
    }

    fun complete(bean: UnPickBillAll?) {
        pool {
            if (bean != null) {
                bean.billBean.status = 1
                bean.billBean.pickTime = System.currentTimeMillis()
                bean.detailList.forEach {
                    it.status = 1
                    it.realNum = it.pickedNum
                }
                Bs.instance.getPickBillDao().update(bean.billBean)
                Bs.instance.getUnPickBillDao().update(bean.detailList)
                MainLooper.runOnUiThread {
                    (v as StartPickFragment).activity?.onBackPressed()
                }
            }
        }
    }

}