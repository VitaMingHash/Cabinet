package com.cannan.lib.utils

import java.text.SimpleDateFormat
import java.util.*

/**
 * @author Ming
 * 2022/5/11
 *
 */
class TimeUtil {


    companion object {

        fun getCurrentTime(): String {
            val sdf = SimpleDateFormat("yyyyMMddHHmmss")
            val time = Date(System.currentTimeMillis())
            return sdf.format(time)
        }


        fun getWeekOfDate(): String {
            val weekDays = arrayOf("星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六")
            val cal = Calendar.getInstance()
            cal.time = Date()
            var w = cal[Calendar.DAY_OF_WEEK] - 1
            if (w < 0) w = 0
            return weekDays[w]
        }

        fun getMainTime(): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm")
            val time = Date(System.currentTimeMillis())
            return getWeekOfDate() + " " + sdf.format(time)
        }

        fun getYMD(time: Long): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd")
            val date = Date(time)
            return sdf.format(date)
        }

        fun getYMDHms(time: Long): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
            val date = Date(time)
            return sdf.format(date)
        }

        fun getYMDHm(time: Long): String {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm")
            val date = Date(time)
            return sdf.format(date)
        }

    }
}