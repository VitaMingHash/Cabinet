package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.add.fragments.DirectAddFragment
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.pick.bean.DirectBean
import com.cannan.cabinet.pick.fragment.DirectPickFragment
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.fc
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
class DirectAddPresenter : BasePresenter() {

    fun getList(billCode: String) {
        pool {
            val emptyNum = DataData().getEmptyNum()
            var bean: UnAddBillAll? = null
            var addedBean: List<AddDetailBean>?
            val drugMap = DrugData().getDrugMap()
            val parMap = ParameterData().getValueToParameterMapIntMap()
            val dataMap = DataData().getDrawerToData()
            if (billCode != "") {
                var directBeanList = mutableListOf<DirectBean>()
                addedBean = Bs.instance.getAddDetailDao().getDetailByCode(billCode)
                addedBean.forEach { pickDetailBean ->
                    directBeanList.fc(
                        {
                            pickDetailBean.drugCode == it.drugCode
                        }, {
                            it.pickedNum++
                        }, {
                            var bean = DirectBean()
                            bean.pickedNum = 1
                            bean.drugCode = pickDetailBean.drugCode
                            bean.name = pickDetailBean.drawerName
                            it.add(bean)
                        }
                    )
                }
                MainLooper.runOnUiThread {
                    (v as DirectAddFragment).showDrugList(directBeanList, drugMap, parMap)
                }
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
                    drawerBean.cabinetName =
                        cabinetData.cabinetCodeToBean[it.paramCode]!!.deviceName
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
                            drawerBean.kindName =
                                parMap.get(KIND)?.get(drugBean.kind)?.key.toString()
                            drawerBean.unitName =
                                parMap.get(UNIT)?.get(drugBean.unit)?.key.toString()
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
//            if (billCode != "") {
//                cabinetList = refreshList(bean!!.detailList[0], cabinetList)
//                cabinetList[0].clicked = true
//            }
            MainLooper.runOnUiThread {
                (v as DirectAddFragment).showCabinet(emptyNum, cabinetList)
            }
        }
    }

    fun refreshList(
        bean: UnAddBillBean,
        list: MutableList<AddCabinetBean>
    ): MutableList<AddCabinetBean> {
        list.forEach {
            it.drawerList.forEach {
                if (it.emptyNum <= 0) {
                    return@forEach
                }
                if (bean.addedNum >= bean.num) {
                    return@forEach
                }


                it.checked = it.drugCode == bean.drugCode
            }
        }
        return list
    }

    fun complete(bean: UnAddBillAll?) {
        pool {
            if (bean != null) {
                bean.billBean.status = 1
                bean.billBean.addTime = System.currentTimeMillis()
                Bs.instance.getAddBillDao().update(bean.billBean)
                MainLooper.runOnUiThread {
                    (v as DirectAddFragment).activity?.onBackPressed()
                }
            }
        }
    }

}