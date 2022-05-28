package com.cannan.cabinet.add.bean

import java.io.Serializable

/**
 * @author Ming
 * 2022/5/11
 *
 */
class AddBillDetailBean :Serializable{
    /**
     * 药品代码
     */
    var drugCode: String = ""

    /**
     * 品名
     */
    var name: String = ""

    /**
     * 规格 1西林瓶 2安瓿瓶 3盒装
     */
    var kind: String = ""

    /**
     * 单位
     */
    var unit: String = ""

    /**
     * 数量
     */
    var num: Int = 1

    /**
     * 批号
     */
    var batch: String = ""

    /**
     * 效期
     */
    var validity: String = ""

    /**
     * 生产厂家
     */
    var factory: String = ""

    /**
     * 位置
     */
    var location: String = ""

    override fun toString(): String {
        return "AddBillDetailBean(drugCode='$drugCode', name='$name', kind=$kind, unit=$unit, batch='$batch', validity='$validity', factory='$factory', location='$location')"
    }

}