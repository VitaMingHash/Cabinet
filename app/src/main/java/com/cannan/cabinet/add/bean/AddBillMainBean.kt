package com.cannan.cabinet.add.bean

import com.cannan.cabinet.view.multisteList.BaseMultisteBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 *
 */
class AddBillMainBean<UnAddBillBean> : BaseMultisteBean<UnAddBillBean>(),Serializable {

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
        return "AddBillMainBean(addBillCode='$addBillCode', personCode='$personName', billCreatePerson='$billCreatePerson', billCreateTime=$billCreateTime, addTime=$addTime, createTime=$createTime, type=$type)"
    }

}

