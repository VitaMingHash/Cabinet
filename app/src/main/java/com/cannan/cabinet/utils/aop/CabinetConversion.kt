package com.cannan.cabinet.utils.aop

/**
 * @author Ming
 * 2022/6/1
 * 2*9 格子换算
 */
class CabinetConversion(var type: Type) {
    private var trueNum = 0

    fun calculate(array: ArrayList<Boolean>): ArrayList<Boolean> {
        var result = ArrayList<Boolean>()
        if (array.size > 0) {
            val lines = array.size / 7
            for (index in 0..lines - 1) {
                val b1 = result(array[index * 7], array[index * 7 + 1], array[index * 7 + 2])
                val b2 = result(array[index * 7 + 4], array[index * 7 + 5], array[index * 7 + 6])
                result.add(b1)
                result.add(b2)
            }
        }
        return result
    }

    /**
     * A 一个true 两个false 为true
     * B 二个true 一个false 为true
     * C 一个true 两个false 为true
     */
    enum class Type {
        A,
        B,
        C,
    }

    private fun result(a: Boolean, b: Boolean, c: Boolean): Boolean {
        trueNum = 0
        if (a) {
            trueNum++
        }
        if (b) {
            trueNum++
        }
        if (c) {
            trueNum++
        }
        when (type) {
            Type.A -> {
                return trueNum >= 1
            }
            Type.B -> {
                return trueNum >= 2
            }
            Type.C -> {
                return trueNum >= 3
            }
        }
    }
}