package com.cannan.cabinet.add.bean

import com.cannan.cabinet.room.bean.DataBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/24
 *
 */
class DrawerBean : Serializable {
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
    var checked = false
    var dataList = mutableListOf<DataBean>()
    override fun toString(): String {
        return "DrawerBean(drawerCode='$drawerCode', drawerName='$drawerName', drugCode='$drugCode', drugName='$drugName', paramCode='$paramCode', kind=$kind, kindName='$kindName', unit=$unit, unitName='$unitName', allNum=$allNum, converNum=$converNum, emptyNum=$emptyNum, checked=$checked)"
    }


}