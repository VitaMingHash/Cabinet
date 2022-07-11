package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
//class PickAddVPresenter : BaseVPresenter() {
//
//    fun getList(billCode: String) {
//        pool {
//            val emptyNum = DataData().getEmptyNum()
//            var bean: UnAddBillAll? = null
//            var addedBean: List<AddDetailBean>?
//            val drugMap = DrugData().getDrugMap()
//            val parMap = ParameterData().getValueToParameterMapIntMap()
//            val dataMap = DataData().getDrawerToData()
//            if (billCode != "") {
//                bean = Bs.instance.getAddBillDao().getUnAddedByCode(billCode)
//                addedBean = Bs.instance.getAddDetailDao().getDetailByCode(billCode)
//                bean.detailList.forEach { un ->
//                    addedBean.forEach {
//                        if (un.drugCode == it.drugCode) {
//                            un.addedNum++
//                        }
//                    }
//                }
//                MainLooper.runOnUiThread {
//                    (v as StartAddFragment).showDrugList(bean, drugMap, parMap)
//                }
//                bean.detailList[0].clicked = true
//            }
//
//            val cabinetData = CabinetData().getData()
//            var cabinetList = mutableListOf<AddCabinetBean>()
//            cabinetData.cabinetSet.forEach {
//                val cabinetBean = AddCabinetBean()
//                cabinetBean.cabinetCode = cabinetData.cabinetCodeToBean[it]!!.deviceCode
//                cabinetBean.cabinetName = cabinetData.cabinetCodeToBean[it]!!.deviceName
//                val drawerList = mutableListOf<DrawerBean>()
//                cabinetData.cabinetToDrawerListMap[it]?.forEach {
//                    val drawerBean = DrawerBean()
//                    drawerBean.cabinetCode = it.paramCode
//                    drawerBean.cabinetName = cabinetData.cabinetCodeToBean[it.paramCode]!!.deviceName
//                    drawerBean.drawerCode = it.deviceCode
//                    drawerBean.drawerName = it.deviceName
//                    drawerBean.type = it.type
//                    if (it.type == 2 || it.type == 3) {
//                        drawerBean.drugCode = it.drugCode
//                        drawerBean.drugName = drugMap[it.drugCode]!!.name
//                        drawerBean.paramCode = it.paramCode
//                        drawerBean.kind = drugMap[it.drugCode]!!.kind
//                        drawerBean.unit = drugMap[it.drugCode]!!.unit
//                        drawerBean.kindName = parMap.get(KIND)?.get(drugMap[it.drugCode]!!.kind)?.key.toString()
//                        drawerBean.unitName = parMap.get(UNIT)?.get(drugMap[it.drugCode]!!.unit)?.key.toString()
//                        drawerBean.allNum = it.width * it.height
//                        drawerBean.width = it.width
//                        drawerBean.height = it.height
//                        val list = dataMap[it.deviceCode]
//                        if (list != null) {
//                            drawerBean.dataList = list
//                        }
//                        val num = dataMap[it.deviceCode]?.size
//                        if (num != null) {
//                            drawerBean.converNum = num.toInt()
//                        } else {
//                            drawerBean.converNum = 0
//                        }
//                        drawerBean.emptyNum = drawerBean.allNum - drawerBean.converNum
//                    }
//                    drawerList.add(drawerBean)
//                }
//                cabinetBean.drawerList = drawerList
//                cabinetList.add(cabinetBean)
//            }
//            if (billCode != "") {
//                cabinetList = refreshList(bean!!.detailList[0], cabinetList)
//                cabinetList[0].clicked = true
//            }
//            MainLooper.runOnUiThread {
//                (v as StartAddFragment).showCabinet(emptyNum, cabinetList)
//            }
//        }
//    }
//
//    fun refreshList(bean: UnAddBillBean, list: MutableList<AddCabinetBean>): MutableList<AddCabinetBean> {
//        list.forEach {
//            it.drawerList.forEach {
//                if (it.emptyNum <= 0) {
//                    return@forEach
//                }
//                if(bean.addedNum>=bean.num){
//                    return@forEach
//                }
//
//
//                it.checked = it.drugCode == bean.drugCode
//            }
//        }
//        return list
//    }
//
//    fun complete(bean: UnAddBillAll?) {
//        pool {
//            if (bean != null) {
//                bean.billBean.status = 1
//                bean.billBean.addTime = System.currentTimeMillis()
//                bean.detailList.forEach {
//                    it.status = 1
//                    it.realNum = it.addedNum
//                }
//                Bs.instance.getAddBillDao().update(bean.billBean)
//                Bs.instance.getUnAddBillDao().update(bean.detailList)
//                MainLooper.runOnUiThread {
//                    (v as StartAddFragment).activity?.onBackPressed()
//                }
//            }
//        }
//    }
//
//}