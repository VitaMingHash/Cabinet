package com.cannan.cabinet.check.bean

import com.cannan.cabinet.room.bean.DataBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/24
 *
 */
class CheckDrawerBean : Serializable {
    var cabinetCode = ""

    /**
     * 设备类型(0主柜 1负柜 2光感瓶子抽屉 3光感盒子抽屉 4回收抽屉)
     */
    var type = 0
    var cabinetName = ""
    var drawerCode = ""
    var drawerName = ""
    var drugCode = ""
    var drugName = ""
    var paramCode = ""
    var kind = 0
    var kindName = ""
    var unit = 0
    var unitName = ""
    var allNum = 0
    var converNum = 0
    var emptyNum = 0
    var width = 0
    var height = 0
    var result = -1
    var dataList = mutableListOf<DataBean>()

    /**
     * 1 为光感有药 data无药  2 为光感无药 data有药  3 修改为无药 4修改为有药 5修改为光感异常
     */
    var errdatamap: MutableMap<Int, Int>? = null
    override fun toString(): String {
        return "DrawerBean(drawerCode='$drawerCode', drawerName='$drawerName', drugCode='$drugCode', drugName='$drugName', paramCode='$paramCode', kind=$kind, kindName='$kindName', unit=$unit, unitName='$unitName', allNum=$allNum, converNum=$converNum, emptyNum=$emptyNum, result=$result)"
    }
}