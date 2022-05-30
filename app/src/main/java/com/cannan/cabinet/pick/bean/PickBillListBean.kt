package com.cannan.cabinet.pick.bean

/**
 * @author Ming
 * 2022/5/24
 *
 */
class PickBillListBean {

    var drugCode: String = ""

    var name: String = ""

    var kind: Int = 0

    var kindName: String = ""

    var unit: Int = 0

    var unitName: String = ""

    var num = 0

    var allNum = 0

    var clicked: Boolean = false
    override fun toString(): String {
        return "AddBillBean(drugCode='$drugCode', name='$name', kind=$kind, kindName='$kindName', unit=$unit, unitName='$unitName', clicked=$clicked)"
    }


}