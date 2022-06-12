package com.cannan.cabinet.main.presneter

import com.cannan.cabinet.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.threadpool.Pool


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class MainPresenter : BasePresenter() {
    var createWarningLight = true
    var temup = 0.0f
    var temdown = 0.0f
    var humup = 0.0f
    var humdown = 0.0f

    fun getFunctionTimeOut() {
        Bs.instance.getArgumentDao().getTimeOver().observe(v as MainActivity) {
//            (v as MainActivity).timeout = it.value.toInt()
            (v as MainActivity).timeout = 100000
        }
    }


    /**
     * 红外感应1，微动2，正常0
     * 判断时间，是否在感应时间
     */
    fun warning(message: Int) {
        if (message == 2) {
            val warningBean = WarnBillBean("", "", WARNING_MOVE, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }
        if (message == 1 && createWarningLight) {
            pauseCreate()
            val warningBean = WarnBillBean("", "", WARNING_LIGHT, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }

    }

    private fun pauseCreate() {
        Pool.instance.schedule(WARNING_INTERVAL) {
            createWarningLight = true
        }
    }

    fun getTemHum() {
        Bs.instance.getArgumentDao().getTemHum().observe(v as MainActivity) {
            it.forEach {
                when (it.key) {
                    WARNING_TEM_UP -> {
                        temup = it.value.toFloat()
                    }
                    WARNING_TEM_DOWN -> {
                        temdown = it.value.toFloat()
                    }
                    WARNING_HUM_UP -> {
                        humup = it.value.toFloat()
                    }
                    WARNING_HUM_DOWN -> {
                        humdown = it.value.toFloat()
                    }
                }
            }
        }
    }

    /**
     * 生成温度异常报警
     */
    fun createTemHumWarning(temperature: Float, humidity: Float) {
        if (temperature < temdown) {
            val warningBean =
                WarnBillBean("", "", WARNING_TEM_LOW, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }
        if (temperature > temup) {
            val warningBean =
                WarnBillBean("", "", WARNING_TEM_OVER, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }
        if (humidity < humdown) {
            val warningBean =
                WarnBillBean("", "", WARNING_HUM_LOW, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }
        if (humidity > humup) {
            val warningBean =
                WarnBillBean("", "", WARNING_HUM_OVER, "", 0, System.currentTimeMillis())
            Bs.instance.getWarningDao().insert(warningBean)
        }
    }


}