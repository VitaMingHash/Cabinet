package com.cannan.cabinet


const val DATA = "data"
const val DATA2 = "data2"
const val DATA3 = "data3"
const val DATA4 = "data4"
const val DATA5 = "data5"
const val FINGER_CODE = 102
const val FACE_CODE = 103
const val KIND = "规格"
const val UNIT = "单位"
const val POSITION = "岗位"
const val ROLE = "角色"
const val LAYOUT_W = "布局宽"
const val LAYOUT_H = "布局高"
const val WARNING_MOVE = 0
const val WARNING_LIGHT = 1
const val WARNING_TEM_OVER = 2
const val WARNING_TEM_LOW = 3
const val WARNING_HUM_OVER = 4
const val WARNING_HUM_LOW = 5

/**
 * 红外感应时间间隔
 */
const val WARNING_INTERVAL = 300L


/**
 *  温度上下限
 */
const val WARNING_TEM_UP = "temup"
const val WARNING_TEM_DOWN = "temdown"
const val WARNING_HUM_UP = "humup"
const val WARNING_HUM_DOWN = "humdown"

/**
 * 操作超时
 */
const val WARNING_FUNCTION_TIMEOVER = "function_timeover"


class Constant {
    companion object {
        fun getPostType(): MutableMap<String, Int> {
            return mutableMapOf<String, Int>().apply {
                this[POSITION] = 1
                this[KIND] = 2
                this[UNIT] = 3
                this[ROLE] = 4
                this[LAYOUT_W] = 5
                this[LAYOUT_H] = 6
            }
        }

        fun getPostKey(): MutableMap<Int, String> {
            return mutableMapOf<Int, String>().apply {
                this[1] = POSITION
                this[2] = KIND
                this[3] = UNIT
                this[4] = ROLE
                this[5] = LAYOUT_W
                this[6] = LAYOUT_H
            }
        }

        fun getWarningType(type: Int): String {
            when (type) {
                0 -> {
                    return "微动感应"
                }
                1 -> {
                    return "红外感应"
                }
                2 -> {
                    return "温度过高"
                }
                3 -> {
                    return "温度过低"
                }
                4 -> {
                    return "湿度过高"
                }
                5 -> {
                    return "湿度过低"
                }
            }
            return ""
        }

        val KIND_TYPES = arrayListOf<Pair<String, Int>>()
        val UNIT_TYPES = arrayListOf<Pair<String, Int>>()
        val LAYOUT_W_TYPES = arrayListOf<String>()
        val LAYOUT_H_TYPES = arrayListOf<String>()
        val WRAP_SPECIFICATIONS_POSITION = arrayListOf<Pair<Int, Int>>()
        val WRAP_SPECIFICATIONS = arrayListOf<String>()
        val CHILD_SPECIFICATIONS = arrayListOf<String>()
        val CHILD_SPECIFICATIONS_POSITION = arrayListOf<String>()
        val LAYOUT_TYPES = arrayListOf<String>()
    }


}

const val USER_PER_PAGE_COUNT = 6

const val DRUG_PER_PAGE_COUNT = 10