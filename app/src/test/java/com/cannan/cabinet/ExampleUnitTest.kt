package com.cannan.cabinet

import com.cannan.cabinet.utils.aop.DateUtil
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
        var l = DateUtil().timeIs("18:10")
        println("时间" + l)
    }


}