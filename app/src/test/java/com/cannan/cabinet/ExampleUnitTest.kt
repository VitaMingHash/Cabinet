package com.cannan.cabinet

import com.cannan.cabinet.utils.aop.DateUtil
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import org.junit.Test

import java.text.SimpleDateFormat

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
//        Pool.instance.scheduleWithFixedDelay(0, 100) {
            test()
//        }

    }

    fun test() {
        var list = mutableListOf<Boolean>()
        for (index in 1..64) {
            list.add(true)
        }
        list.forEachIndexed { index, b ->

        }
        println("123123213123")
    }


}