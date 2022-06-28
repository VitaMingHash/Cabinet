package com.cannan.cabinet.check.presenter

import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.check.bean.CheckBean
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.bean.CheckGridBean
import com.cannan.cabinet.check.fragment.DirectCheckFragment
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.cabinet.utils.aop.MergeCheckResult
import com.cannan.cabinet.utils.aop.QueueMutableList
import com.cannan.cabinet.utils.aop.loading.LoadingUtil
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/20
 *
 */
class DirectCheckPresenter : BasePresenter() {
    var gridTask: ScheduledFuture<*>? = null
    var isGetingStatus = true

    var timeMap = mutableMapOf<Int, Int>().apply {
        this[1] = 1
        this[2] = 1
        this[3] = 1
        this[4] = 1
        this[5] = 1
        this[6] = 1
    }


    fun complete(bean: UnAddBillAll?) {
        pool {
            if (bean != null) {
                bean.billBean.status = 1
                bean.billBean.addTime = System.currentTimeMillis()
                Bs.instance.getAddBillDao().update(bean.billBean)
                MainLooper.runOnUiThread {
                    (v as DirectCheckFragment).activity?.onBackPressed()
                }
            }
        }
    }


    fun check(cabinetBean: CabinetBean) {
        val activity = (v as DirectCheckFragment)?.activity as MainActivity
        val drugMap = DrugData().getDrugMap()
        val map = DataData().getDrawerToDataMap()
        val dataMap = DataData().getDrawerToData()
        val parMap = ParameterData().getValueToParameterMapIntMap()
        val cabinetData = CabinetData().getData()
        var checkBeanList = mutableListOf<CheckBean>()
        var drawerRoomList = cabinetData.cabinetToDrawerListMap[cabinetBean.deviceCode]
        if (drawerRoomList == null || drawerRoomList.isEmpty()) {
            return
        }
        var queueMutableList = QueueMutableList(drawerRoomList) {
            isGetingStatus = false
            gridTask?.cancel(false)
            LogUtil.e("1111")
            MainLooper.runOnUiThread {
                LoadingUtil.dismiss()
                (v as DirectCheckFragment).showCabinet(0, checkBeanList)
            }
        }
        LogUtil.e("1111")
        queueMutableList.execute {
            createBean(
                queueMutableList,
                it,
                cabinetData.cabinetCodeToBean,
                activity,
                map,
                drugMap,
                parMap,
                dataMap,
                checkBeanList
            )
        }
    }

    fun createBean(
        queueMutableList: QueueMutableList<CabinetBean>,
        cabinetBean: CabinetBean,
        cabinetmap: MutableMap<String, CabinetBean>,
        activity: MainActivity,
        map: MutableMap<String, MutableMap<Int, DataBean>>,
        drugMap: MutableMap<String, DrugBean>,
        parMap: MutableMap<String, MutableMap<Int, ParameterBean>>,
        dataMap: MutableMap<String, MutableList<DataBean>>,
        checkBeanList: MutableList<CheckBean>
    ) {
        var resultList = mutableListOf<CheckGridBean>()
        var checkBean = CheckBean()
        checkBean.cabinetCode = cabinetBean.paramCode
        checkBean.cabinetName = cabinetmap[cabinetBean.paramCode]!!.deviceName
        checkBean.drawerCode = cabinetBean.deviceCode
        checkBean.drawerName = cabinetBean.deviceName
        checkBean.type = cabinetBean.type
        LogUtil.e("1111")
        val deviceNum =
            cabinetBean.deviceCode?.substring(
                cabinetBean.deviceCode.length - 3,
                cabinetBean.deviceCode.length - 2
            )
                ?.toInt()
        var merge = MergeCheckResult()
        LogUtil.e("1111")
        getGridStatus(merge, activity, deviceNum, cabinetBean) {
            it.forEachIndexed { index, b ->
                var checkGridBean = CheckGridBean()
                LogUtil.e("1111")
                val dataBean = map[cabinetBean.deviceCode]?.get(index + 1)
                if (dataBean != null && b) {
                    checkGridBean.result = 0
                } else if (dataBean == null && b) {
                    checkGridBean.result = 1
                    checkBean.err = true
                } else if (dataBean != null && !b) {
                    checkGridBean.result = 2
                    checkBean.err = true
                } else if (dataBean == null && !b) {
                    checkGridBean.result = 0
                }
                LogUtil.e("1111")
                if (dataBean != null) {
                    checkGridBean.factory = dataBean.factory
                    checkGridBean.validity = dataBean.validity
                    checkGridBean.batch = dataBean.batch
                    checkGridBean.code = index + 1
                    checkGridBean.dataBean = dataBean
                }
                LogUtil.e("1111")
                resultList.add(checkGridBean)
            }
            if (cabinetBean.type == 2 || cabinetBean.type == 3) {
                checkBean.drugCode = cabinetBean.drugCode
                var drugBean = drugMap[cabinetBean.drugCode]
                LogUtil.e("1111")
                if (drugBean != null) {
                    checkBean.drugName = drugBean.name
                    checkBean.kind = drugBean.kind
                    checkBean.unit = drugBean.unit
                    checkBean.kindName = parMap.get(KIND)?.get(drugBean.kind)?.key.toString()
                    checkBean.unitName = parMap.get(UNIT)?.get(drugBean.unit)?.key.toString()
                }
                LogUtil.e("1111")
                checkBean.paramCode = cabinetBean.paramCode
                checkBean.allNum = cabinetBean.width * cabinetBean.height
                checkBean.width = cabinetBean.width
                checkBean.height = cabinetBean.height
                if (resultList.isNotEmpty()) {
                    checkBean.dataList = resultList
                }
                LogUtil.e("1111")
                val num = dataMap[cabinetBean.deviceCode]?.size
                if (num != null) {
                    checkBean.converNum = num.toInt()
                } else {
                    checkBean.converNum = 0
                }
                LogUtil.e("1111")
                checkBean.emptyNum = checkBean.allNum - checkBean.converNum
            }
            LogUtil.e("1111")
            checkBeanList.add(checkBean)
            queueMutableList.execute {
                createBean(
                    queueMutableList,
                    it,
                    cabinetmap,
                    activity,
                    map,
                    drugMap,
                    parMap,
                    dataMap,
                    checkBeanList
                )
            }
//            }

        }
    }

    fun getGridStatus(
        merge: MergeCheckResult,
        activity: MainActivity,
        deviceNum: Int,
        cabinetBean: CabinetBean,
        resultUnit: (ArrayList<Boolean>) -> Unit
    ) {
        activity.getGridStatusDrawerCode(deviceNum) { code, it ->
            if (!isGetingStatus) {
                return@getGridStatusDrawerCode
            }
            LogUtil.e("1111")
            var calculateList: MutableList<Boolean>
            if (cabinetBean.width == 2 && cabinetBean.height == 9) {
                calculateList = CabinetConversion(CabinetConversion.Type.A).calculate(it)
            } else {
                calculateList = it
            }
            if (deviceNum == code) {
                var num = timeMap.get(deviceNum)!!.toInt()
                if (num >= 6) {
                    resultUnit.invoke(merge.getResult())
                    LogUtil.e("1111")
                    return@getGridStatusDrawerCode
                } else {
                    timeMap[deviceNum] = num + 1
                    merge.merge(calculateList)
                    gridTask = pool(100) {
                        getGridStatus(merge, activity, deviceNum, cabinetBean, resultUnit)
                    }
                }
            }
//            else {
//                gridTask = pool(100) {
//                    getGridStatus(merge, activity, deviceNum, cabinetBean, resultUnit)
//                }
//            }
        }
    }

}