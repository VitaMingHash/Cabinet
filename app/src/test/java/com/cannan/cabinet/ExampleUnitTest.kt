package com.cannan.cabinet

import com.cannan.cabinet.utils.aop.CabinetConversion
import org.junit.Test

import org.junit.Assert.*
import java.math.BigDecimal

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        var list = arrayListOf<Boolean>()
        list.add(false)
        list.add(true)
        list.add(true)

        list.add(true)

        list.add(false)
        list.add(true)
        list.add(true)


        list.add(false)
        list.add(true)
        list.add(true)

        list.add(true)

        list.add(false)
        list.add(true)
        list.add(true)


        list.add(false)
        list.add(true)
        list.add(true)

        list.add(true)

        list.add(false)
        list.add(true)
        list.add(true)
        val result = CabinetConversion(CabinetConversion.Type.B).calculate(list)
        println(result)
    }
}