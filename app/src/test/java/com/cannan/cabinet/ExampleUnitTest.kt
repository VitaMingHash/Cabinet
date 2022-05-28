package com.cannan.cabinet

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
        var b1 = BigDecimal(9)
        var b2 = BigDecimal(8)
        var b3 = b1.divide(b2).setScale(2, BigDecimal.ROUND_HALF_UP).multiply(BigDecimal(100))
        println("结果：" + b3.toInt())
    }
}