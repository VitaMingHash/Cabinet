package com.cannan.cabinet.data

import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.room.bean.CabinetBean

object DatatFactory {


    fun createCabinet(deviceCode: String, deviceName: String): List<CabinetBean> {
        AppLOG.printMessage("生成柜子————" + deviceCode)
        val cabinentList = mutableListOf<CabinetBean>()
        val cabinetBean = CabinetBean(
            deviceCode,
            deviceName,
            0,
            "",
            "",
            1,
            1,
            0,
            0,
            System.currentTimeMillis(),
            System.currentTimeMillis(),
            "张三",
            "张三"
        )
        cabinentList.add(cabinetBean)
        for (i in 1..6) {
            val bean = CabinetBean(
                "01" + i + deviceCode,
                i.toString() + "号抽屉",
                2,
                "",
                deviceCode,
                1,
                1,
                9,
                7,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三"
            )
            bean.layout = ""
            cabinentList.add(bean)
        }
        return cabinentList
    }


}