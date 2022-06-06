package com.cannan.cabinet.data

import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/19
 *
 */
class ParameterData {

    fun initData(): MutableList<ParameterBean> {
        return Bs.instance.getParameterDao().getAll().toMutableList()
    }


    fun getValueToParameterMapStringMap(): MutableMap<String, MutableMap<String, ParameterBean>> {
        var parameterList = initData()
        var valueToParameterMapStringMap = mutableMapOf<String, MutableMap<String, ParameterBean>>()
        parameterList.forEach {
            if (valueToParameterMapStringMap[Constant.getPostKey()[it.keyValue]] == null) {
                var map = mutableMapOf<String, ParameterBean>()
                map.put(it.key, it)
                valueToParameterMapStringMap[Constant.getPostKey()[it.keyValue].toString()] = map
            } else {
                valueToParameterMapStringMap[Constant.getPostKey()[it.keyValue]]?.put(it.key, it)
            }
        }
        return valueToParameterMapStringMap
    }

    fun getValueToParameterMapIntMap(): MutableMap<String, MutableMap<Int, ParameterBean>> {
        var parameterList = initData()
        var valueToParameterMapIntMap = mutableMapOf<String, MutableMap<Int, ParameterBean>>()
        parameterList.forEach {
            if (valueToParameterMapIntMap[Constant.getPostKey()[it.keyValue]] == null) {
                var map = mutableMapOf<Int, ParameterBean>()
                map.put(it.v, it)
                valueToParameterMapIntMap[Constant.getPostKey()[it.keyValue].toString()] = map
            } else {
                valueToParameterMapIntMap[Constant.getPostKey()[it.keyValue]]?.put(it.v, it)
            }
        }
        return valueToParameterMapIntMap
    }

    fun getValueToParameterList(key: String): List<String> {
        val parameterList = initData()
        val valueParameterList = arrayListOf<String>()
        val type = Constant.getPostType()[key]
        parameterList.forEach {
            if (it.keyValue == type) {
                valueParameterList.add(it.key)
            }
        }
        return valueParameterList
    }


    fun getKeyToParameterMapStringMap(): MutableMap<String, MutableList<ParameterBean>> {
        var parameterList = initData()
        var valueToParameterMapList = mutableMapOf<String, MutableList<ParameterBean>>()
        parameterList.forEach {
            if (valueToParameterMapList[Constant.getPostKey()[it.keyValue]] == null) {
                var keyList = mutableListOf<ParameterBean>()
                keyList.add(it)
                valueToParameterMapList.put(Constant.getPostKey()[it.keyValue]!!, keyList)
            } else {
                valueToParameterMapList[Constant.getPostKey()[it.keyValue]]?.add(it)
            }
        }
        return valueToParameterMapList
    }

    fun getValueToParameterMapList(): MutableMap<Int, MutableMap<String, ParameterBean>> {
        var parameterList = initData()
        var keyToParameterMapStringMap = mutableMapOf<Int, MutableMap<String, ParameterBean>>()
        parameterList.forEach {
            if (keyToParameterMapStringMap[it.keyValue] == null) {
                var map = mutableMapOf<String, ParameterBean>()
                map.put(it.key, it)
                keyToParameterMapStringMap[it.keyValue] = map
            } else {
                keyToParameterMapStringMap[it.keyValue]?.put(it.key, it)
            }
        }
        return keyToParameterMapStringMap
    }

    fun getKeyToParameterMapIntMap(): MutableMap<Int, MutableMap<Int, ParameterBean>> {
        var parameterList = initData()
        var keyToParameterMapIntMap = mutableMapOf<Int, MutableMap<Int, ParameterBean>>()
        parameterList.forEach {
            if (keyToParameterMapIntMap[it.keyValue] == null) {
                var map = mutableMapOf<Int, ParameterBean>()
                map.put(it.v, it)
                keyToParameterMapIntMap[it.keyValue] = map
            } else {
                keyToParameterMapIntMap[it.keyValue]?.put(it.v, it)
            }
        }
        return keyToParameterMapIntMap
    }

    fun getKeyToParameterMapList(): MutableMap<Int, MutableList<ParameterBean>> {
        var parameterList = initData()
        var keyToParameterMapList = mutableMapOf<Int, MutableList<ParameterBean>>()

        parameterList.forEach {
            if (keyToParameterMapList[it.keyValue] == null) {
                var keyList = mutableListOf<ParameterBean>()
                keyList.add(it)
                keyToParameterMapList[it.keyValue] = keyList
            } else {
                keyToParameterMapList[it.keyValue]?.add(it)
            }
        }
        return keyToParameterMapList
    }
}