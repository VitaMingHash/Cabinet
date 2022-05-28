package com.cannan.cabinet.add.bean

import com.cannan.cabinet.room.bean.CabinetBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/11
 *
 */
class PutAddBean : Serializable {
    /**
     * 药品代码
     */
    var drugCode: String = ""

    /**
     * 加药单
     */
    var addBillCode: String = ""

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
     * 数量
     */
    var num: Int = 0

    /**
     * 位置
     */
    var position: String = ""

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

    /**
     * 状态
     */
    var status: String = "未完成"

    /**
     * 是否选中
     */
    var checked = false


    lateinit var cabinetBean: CabinetBean
    override fun toString(): String {
        return "PutAddBean(drugCode='$drugCode', addBillCode='$addBillCode', name='$name', kind=$kind, unit=$unit, num=$num, position='$position', cabinetCode='$cabinetCode', cabinetName='$cabinetName', drawerCode='$drawerCode', drawerName='$drawerName', status='$status', checked=$checked, cabinetBean=$cabinetBean)"
    }


}