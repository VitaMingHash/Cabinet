package com.cannan.cabinet.data

import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/17
 *
 */
class CabinetData {
    var cabinetSet = mutableSetOf<String>()
    var cabinetCodeToBean = mutableMapOf<String, CabinetBean>()

    var drawerSet = mutableSetOf<String>()
    var drawerList = mutableSetOf<CabinetBean>()
    var drawerCodeToBean = mutableMapOf<String, CabinetBean>()

    var drawerCodeToCabinetBean = mutableMapOf<String, CabinetBean?>()

    var cabinetToDrawerListMap = mutableMapOf<String, MutableList<CabinetBean>>()

    fun getData(): CabinetData {
        val drawList = Bs.instance.getCabinetDao().getAll()

        drawList.forEach {
            if (it.type == 0 || it.type == 1) {
                cabinetSet.add(it.deviceCode)
                cabinetCodeToBean[it.deviceCode] = it
            }

            if (it.type == 2||it.type == 3||it.type == 4) {
                drawerSet.add(it.deviceCode)
                drawerList.add(it)
                drawerCodeToBean[it.deviceCode] = it
            }
        }

        drawerSet.forEach {
            drawerCodeToCabinetBean[it] = cabinetCodeToBean[drawerCodeToBean[it]?.paramCode]
        }

        cabinetSet.forEach { cabinetCode ->
            val cabinet = cabinetCodeToBean[cabinetCode]
            drawerList.forEach {
                if (it.paramCode == cabinetCode) {
                    if (cabinetToDrawerListMap[cabinet?.deviceCode] == null) {
                        val drawerList = mutableListOf<CabinetBean>()
                        drawerList.add(it)
                        cabinetToDrawerListMap[cabinet!!.deviceCode] = drawerList
                    } else {
                        cabinetToDrawerListMap[cabinet?.deviceCode]?.add(it)
                    }
                }
            }
        }
        return this
    }
}