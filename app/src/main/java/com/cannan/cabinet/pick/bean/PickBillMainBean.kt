package com.cannan.cabinet.pick.bean

import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.cabinet.view.multisteList.BaseMultisteBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PickBillMainBean<UnPickBillBean> : BaseMultisteBean<UnPickBillBean>(), Serializable {

    /**
     * 单号
     */
    var addBillCode: String = ""

    /**
     * 执行人
     */
    var personName: String = ""

    /**
     * 加药简介
     */
    var drug: String = ""

    /**
     * 发单人
     */
    var billCreatePerson: String = ""

    /**
     * 开单时间
     */
    var billCreateTime: Long = 0

    /**
     * 加药时间
     */
    var addTime: Long = 0

    /**
     * 创建时间
     */
    var createTime: Long = System.currentTimeMillis()

    /**
     * 类型(1.加药 0.周转药)
     */
    var type: Int = 0
    override fun toString(): String {
        return "PickBillMainBean(addBillCode='$addBillCode', personName='$personName', drug='$drug', billCreatePerson='$billCreatePerson', billCreateTime=$billCreateTime, addTime=$addTime, createTime=$createTime, type=$type )" + super.toString()
    }


}

