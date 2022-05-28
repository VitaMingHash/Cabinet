package com.cannan.cabinet.data

import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean

/**
 * @author Ming
 * 2022/5/18
 *
 */
class DrugData {
    private fun initData(): MutableList<DrugBean> {
        return Bs.instance.getDrugDao().getDrugAll().toMutableList()
    }

    fun getDrugSet(): MutableSet<String> {
        var drugCodeSet = mutableSetOf<String>()
        var drugList = initData()
        drugList.forEach {
            drugCodeSet.add(it.drugCode)
        }
        return drugCodeSet
    }

    fun getDrugMap(): MutableMap<String, DrugBean> {
        var drugCodeToBeanMap = mutableMapOf<String, DrugBean>()
        var drugList = initData()
        drugList.forEach {
            drugCodeToBeanMap[it.drugCode] = it
        }
        return drugCodeToBeanMap
    }
}