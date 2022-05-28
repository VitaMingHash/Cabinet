package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.CabinetBean
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
class StartAddPresenter : BasePresenter() {

    fun getList(billCode: String) {
        pool {
            var emptyNum = DataData().getEmptyNum()
            var bean = Bs.instance.getAddBillDao().getUnAddedByCode(billCode)
            var addedBean = Bs.instance.getAddDetailDao().getDetailByCode(billCode)
            bean.detailList.forEach { un ->
                addedBean.forEach {
                    if (un.drugCode == it.drugCode) {
                        un.addedNum++
                    }
                }
            }

            var drugMap = DrugData().getDrugMap()
            var parMap = ParameterData().getValueToParameterMapIntMap()
            var dataMap = DataData().getDrawerToData()
            MainLooper.runOnUiThread {
                (v as StartAddFragment).showDrugList(bean, drugMap, parMap)
            }
            bean.detailList[0].clicked = true

            var cabinetData = CabinetData().getData()
            var cabinetList = mutableListOf<CabinetBean>()
            cabinetData.cabinetSet.forEach {
                var cabinetBean = CabinetBean()
                cabinetBean.cabinetCode = cabinetData.cabinetCodeToBean[it]!!.deviceCode
                cabinetBean.cabinetName = cabinetData.cabinetCodeToBean[it]!!.deviceName
                var drawerList = mutableListOf<DrawerBean>()
                cabinetData.cabinetToDrawerListMap[it]?.forEach {
                    var drawerBean = DrawerBean()
                    drawerBean.cabinetCode = it.paramCode
                    drawerBean.type = it.type
                    drawerBean.cabinetName = cabinetData.cabinetCodeToBean[it.paramCode]!!.deviceName
                    drawerBean.drugCode = it.drugCode
                    drawerBean.drugName = drugMap[it.drugCode]!!.name
                    drawerBean.paramCode = it.paramCode
                    drawerBean.drawerCode = it.deviceCode
                    drawerBean.drawerName = it.deviceName
                    drawerBean.kind = drugMap[it.drugCode]!!.kind
                    drawerBean.unit = drugMap[it.drugCode]!!.unit
                    drawerBean.kindName = parMap.get(KIND)?.get(drugMap[it.drugCode]!!.kind)?.key.toString()
                    drawerBean.unitName = parMap.get(UNIT)?.get(drugMap[it.drugCode]!!.unit)?.key.toString()
                    drawerBean.allNum = it.width * it.height
                    drawerBean.width = it.width
                    drawerBean.height = it.height
                    var list = dataMap[it.deviceCode]
                    if (list != null) {
                        drawerBean.dataList = list
                    }
                    var num = dataMap[it.deviceCode]?.size
                    if (num != null) {
                        drawerBean.converNum = num.toInt()
                    } else {
                        drawerBean.converNum = 0
                    }
                    drawerBean.emptyNum = drawerBean.allNum - drawerBean.converNum
                    drawerList.add(drawerBean)
                }
                cabinetBean.drawerList = drawerList
                cabinetList.add(cabinetBean)
            }
            cabinetList = refreshList(bean.detailList[0], cabinetList)
            cabinetList[0].clicked = true
            MainLooper.runOnUiThread {
                (v as StartAddFragment).showCabinet(emptyNum, cabinetList)
            }
        }
    }

    fun refreshList(bean: UnAddBillBean, list: MutableList<CabinetBean>): MutableList<CabinetBean> {
        list.forEach {
            it.drawerList.forEach {
                it.checked = it.drugCode == bean.drugCode
            }
        }
        return list
    }

    fun complete(bean: UnAddBillAll) {
        pool {
            bean.billBean.status = 1
            bean.billBean.addTime = System.currentTimeMillis()
            bean.detailList.forEach {
                it.status = 1
                it.realNum = it.addedNum
            }
            Bs.instance.getAddBillDao().update(bean.billBean)
            Bs.instance.getUnAddBillDao().update(bean.detailList)
            MainLooper.runOnUiThread {
                (v as StartAddFragment).activity?.onBackPressed()
            }
        }
    }

}