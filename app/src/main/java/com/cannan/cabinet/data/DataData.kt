package com.cannan.cabinet.data

import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.lib.fa

/**
 * @author Ming
 * 2022/5/24
 *
 */
class DataData {

    private fun initData(): MutableList<DataBean> {
        return Bs.instance.getDataDao().getAllDrug().toMutableList()
    }

    fun getDrawerToData(): MutableMap<String, MutableList<DataBean>> {
        var map = mutableMapOf<String, MutableList<DataBean>>()
        var drugList = initData()

        drugList.fa({
            map[it.drawerCode] == null
        }, {
            var list = mutableListOf<DataBean>()
            list.add(it)
            map[it.drawerCode] = list
        }, {
            map[it.drawerCode]?.add(it)
        })

        return map
    }

    fun getDrawerToDataMap(): MutableMap<String, MutableMap<Int, DataBean>> {
        var map = mutableMapOf<String, MutableMap<Int, DataBean>>()
        var drugList = initData()

        drugList.fa({
            map[it.drawerCode] == null
        }, {
            var m = mutableMapOf<Int, DataBean>()
            m[it.gridCode] = it
            map[it.drawerCode] = m
        }, {
            map[it.drawerCode]?.set(it.gridCode, it)
        })
        return map
    }

    fun getEmptyNum(): Int {
        var empty = Bs.instance.getDataDao().getEmptyDrug()
        return empty.size
    }
}