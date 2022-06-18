package com.cannan.cabinet.check.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.fragment.DirectCheckFragment
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
class DirectCheckPresenter : BasePresenter() {

    fun getList(cabinetCode: String) {
        pool {
            val emptyNum = DataData().getEmptyNum()
            val drugMap = DrugData().getDrugMap()
            val parMap = ParameterData().getValueToParameterMapIntMap()
            val dataMap = DataData().getDrawerToData()
            val cabinetData = CabinetData().getData()
            var drawerRoomList = cabinetData.cabinetToDrawerListMap[cabinetCode]
            val drawerList = mutableListOf<CheckDrawerBean>()
            drawerRoomList?.forEach {
                val drawerBean = CheckDrawerBean()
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

            MainLooper.runOnUiThread {
                (v as DirectCheckFragment).showCabinet(emptyNum, drawerList)
            }

            checkInner(drawerList, 1)
//            checkTest(drawerList)
        }
    }


    private fun checkTest(drawerBeanList: MutableList<CheckDrawerBean>) {
        var map = mutableMapOf<Int, Int>()
        map[1] = 2
        map[4] = 1
        map[6] = 1
        drawerBeanList[0].errdatamap = map
        MainLooper.runOnUiThread {
            (v as DirectCheckFragment).refresh(drawerBeanList)
        }
    }


    /**
     * 盘点
     */
    private fun checkInner(drawerBeanList: MutableList<CheckDrawerBean>, position: Int) {
        var drawerBean = drawerBeanList[position - 1]
        var dataList = drawerBean.dataList

        var map = mutableMapOf<Int, DataBean>()
        dataList.forEach {
            if (it.type == "1" || it.type == "0") {
                map[it.gridCode - 1] = it
            }
        }


        var dataArrayList = arrayListOf<Boolean>()
        (1..drawerBean.allNum).forEach {
            dataArrayList.add(false)
        }
        dataList.forEach {
            if (it.type == "1" || it.type == "0") {
                dataList.get(it.gridCode - 1)
            }
        }

        //1 为光感有药 data无药  2 为光感无药 data有药
        var errDataMap = mutableMapOf<Int, Int>()
        ((v as DirectCheckFragment).activity as MainActivity).getGridStatus(position) { arr ->
            var newArr = arr
            if (drawerBean.width == 2) {
                newArr = CabinetConversion(CabinetConversion.Type.A).calculate(arr)
            }
            (0 until drawerBean.allNum).forEach {
                //光感无药 data有药
                if (map[it] != null && !newArr[it]) {
                    errDataMap[it + 1] = 2
                }
                if (map[it] == null && newArr[it]) {
                    errDataMap[it + 1] = 1
                }
            }
            drawerBean.errdatamap = errDataMap

            if (position == 6) {
                MainLooper.runOnUiThread {
                    (v as DirectCheckFragment).refresh(drawerBeanList)
                }
            } else {
                var newPosition = position + 1
                checkInner(drawerBeanList, newPosition)
            }

        }
    }


    fun refreshList(bean: UnAddBillBean, list: MutableList<AddCabinetBean>): MutableList<AddCabinetBean> {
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
                LogUtil.e("1111", "111123112")
                bean.billBean.status = 1
                bean.billBean.addTime = System.currentTimeMillis()
                Bs.instance.getAddBillDao().update(bean.billBean)
                MainLooper.runOnUiThread {
                    (v as DirectCheckFragment).activity?.onBackPressed()
                }
            }
        }
    }

}