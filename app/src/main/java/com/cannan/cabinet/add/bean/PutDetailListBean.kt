package com.cannan.cabinet.add.bean

import java.io.Serializable

/**
 * @author Ming
 * 2022/5/12
 *
 */
class PutDetailListBean(list: MutableList<PutBean>):Serializable {
    var list = list

    /**
     * 品名
     */
    var name: String = ""

    /**
     * 规格 1西林瓶 2安瓿瓶 3盒装
     */
    var kind: Int = 0

    /**
     * 单位
     */
    var unit: Int = 0

    /**
     * 药品代码
     */
    var drugCode: String = ""


    var addBillCode: String = ""

    /**
     * 所属柜子
     */
    var cabinetCode: String = ""

    /**
     * 所属柜子
     */
    var cabinetName: String = ""

    /**
     * 所属抽屉
     */
    var drawerCode: String = ""

    /**
     * 所属抽屉
     */
    var drawerName: String = ""
    override fun toString(): String {
        return "PutDetailListBean(list=$list, name='$name', kind=$kind, unit=$unit, drugCode='$drugCode', addBillCode='$addBillCode', cabinetCode='$cabinetCode', cabinetName='$cabinetName', drawerCode='$drawerCode', drawerName='$drawerName')"
    }
}