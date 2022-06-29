package com.cannan.cabinet.utils.aop

import com.cannan.lib.utils.LogUtil
import java.text.SimpleDateFormat
import java.util.*

/**
 * @author Ming
 * 2022/6/21
 *
 */
class DateUtil {

    /**
     * 获取间隔天数
     */
    fun diffDays(time: String): Long {
        val format = SimpleDateFormat("yyyy-MM-dd")
        val date = format.parse(time)
        val cal = Calendar.getInstance()
        val calTime = Calendar.getInstance()
        calTime.time = date
        return (cal.timeInMillis - calTime.timeInMillis) / (1000 * 60 * 60 * 24)
    }

    fun timeIs00(): Boolean {
        var cal = Calendar.getInstance()
        val h = cal.get(Calendar.HOUR_OF_DAY)
        val m = cal.get(Calendar.MINUTE)
        return h == 0 && m == 0
    }

    fun timeIs(time: String): Boolean {
        val format = SimpleDateFormat("HH:mm")
        val date = format.parse(time)
        val cal2 = Calendar.getInstance()
        cal2.time = date

        var cal = Calendar.getInstance()
        val h1 = cal.get(Calendar.HOUR_OF_DAY)
        val m1 = cal.get(Calendar.MINUTE)

        val h2 = cal2.get(Calendar.HOUR_OF_DAY)
        val m2 = cal2.get(Calendar.MINUTE)

        return h1 == h2 && m1 == m2
    }

    /**
     * 比较时间 time1大于time2 true
     */
    fun compareDate(time1: String, time2: String): Boolean {
        val format = SimpleDateFormat("yyyy-MM-dd")
        if (time1 == null || time1 == "" || time1 == "null") {
            return false
        }
        if (time2 == null || time2 == "" || time2 == "null") {
            return true
        }
        val date1 = format.parse(time1)
        val date2 = format.parse(time2)
        return date1.time >= date2.time
    }
}