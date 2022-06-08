package com.cannan.cabinet.add.bean

/**
 * @author Ming
 * 2022/5/24
 *
 */
class AddCabinetBean {
    var cabinetCode = ""
    var cabinetName = ""
    var drawerList = mutableListOf<DrawerBean>()
    var clicked = false
    override fun toString(): String {
        return "CabinetBean(cabinetCode='$cabinetCode', cabinetName='$cabinetName', drawerList=$drawerList)"
    }

}