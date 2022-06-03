package com.cannan.cabinet


const val DATA = "data"
const val DATA2 = "data2"
const val DATA3 = "data3"
const val DATA4 = "data4"
const val FINGER_CODE = 102
const val FACE_CODE = 103
const val KIND = "规格"
const val UNIT = "单位"
const val POSITION = "岗位"
const val ROLE = "角色"


class Constant {
    companion object {
        fun getPostType(): MutableMap<String, Int> {
            return mutableMapOf<String, Int>().apply {
                this[POSITION] = 1
                this[KIND] = 2
                this[UNIT] = 3
                this[ROLE] = 4
            }
        }

        fun getPostKey(): MutableMap<Int, String> {
            return mutableMapOf<Int, String>().apply {
                this[1] = POSITION
                this[2] = KIND
                this[3] = UNIT
                this[4] = ROLE
            }
        }
    }
}