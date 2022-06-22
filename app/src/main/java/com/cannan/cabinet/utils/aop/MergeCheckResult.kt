package com.cannan.cabinet.utils.aop

import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/6/18
 *
 */
class MergeCheckResult {

    /**
     * 4个true为成功
     */
    var NUM = 4

    var list: MutableList<List<Boolean>> = mutableListOf()
    var customList: MutableList<List<Boolean>> = mutableListOf()


    fun merge(arrayList: ArrayList<Boolean>) {
        list.add(arrayList)
    }

    fun getResult(): ArrayList<Boolean> {
        var result = arrayListOf<Boolean>()
        list?.get(0).forEachIndexed { i, _ ->
            var gridList = mutableListOf<Boolean>()
            list.forEach {
                gridList.add(it[i])
            }
            customList.add(gridList)
        }

        customList.forEach {
            var trueNum = 0
            var falseNum = 0
            it.forEach { b ->
                if (b) {
                    trueNum++
                } else {
                    falseNum++
                }
            }
            if (trueNum >= NUM) {
                result.add(true)
            } else {
                result.add(false)
            }
        }
        return result
    }
}