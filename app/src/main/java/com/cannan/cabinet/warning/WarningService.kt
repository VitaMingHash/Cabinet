package com.cannan.cabinet.warning

import android.app.Service
import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import com.cannan.cabinet.*
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DataData
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.cabinet.utils.aop.DateUtil
import com.cannan.lib.fa
import com.cannan.lib.fc
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import java.security.acl.Owner
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/6/21
 *
 */

/**
 * 温度
 */
const val TEM = 1

/**
 * 湿度
 */
const val HUM = 2

/**
 * 效期
 */
const val VALIDITY = 3

/**
 * 效期
 */
const val SAFESTOCKCOUNT = 4

/**
 * 过期
 */
const val OVER_TIME = 5


const val TIME = 60000

class WarningService : Service() {
    var temup: Float? = null
    var temdown: Float? = null
    var temtime: Int? = null
    var humup: Float? = null
    var humdown: Float? = null
    var humtime: Int? = null
    lateinit var temFuture: ScheduledFuture<*>
    lateinit var humFuture: ScheduledFuture<*>
    lateinit var iAcceptAidlInterface: IAcceptAidlInterface
    private var serviceConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            iAcceptAidlInterface = IAcceptAidlInterface.Stub.asInterface(service)
        }

        override fun onServiceDisconnected(name: ComponentName) {
        }
    }


    override fun onBind(intent: Intent?): IBinder? {
        val intentService = Intent(this, AcceptWarningService::class.java)
        bindService(intentService, serviceConnection, BIND_AUTO_CREATE)
        return iWatchAidlInterface as IBinder
    }


    var iWatchAidlInterface: IWarningAidlInterface = object : IWarningAidlInterface.Stub() {
        override fun sendMessage(
            type: String?,
            s1: String?,
            s2: String?,
            s3: String?,
            s4: String?
        ) {
            //startTasks()
        }
    }

    private fun startTasks() {
        Pool.instance.scheduleAtFixedRate(0, TIME.toLong()) {
            var list = Bs.instance.getArgumentDao().getStatus()
            list.forEach {
                when (it.key) {
//                    WARNING_TEM -> {
//                        if (it.value == "1") {
//                            temTask()
//                        }
//                    }
                    WARNING_HUM -> {
                        if (it.value == "1") {
                            humTask()
                        }
                    }
                    OVER -> {
                        if (it.value == "1") {
                            overTime()
                        }
                    }
                    AHEAD -> {
                        if (it.value == "1") {
                            validity()
                        }
                    }
                    WARNING_FUNCTION -> {
                        if (it.value == "1") {
                            inventory()
                        }
                    }
                }
            }
        }
    }


    /**
     * 温度监控
     */
    private fun temTask() {
        Pool.instance.schedule {
            var list = Bs.instance.getArgumentDao().getTem()
            LogUtil.e("温度检测", list)
            if (list.isEmpty()) {
                return@schedule
            }
            var temup = 0.0f
            var temdown = 0.0f
            var temtime = 0
            list.forEach {
                when (it.key) {
                    WARNING_TEM_UP -> {
                        temup = it.value.toFloat()
                    }
                    WARNING_TEM_DOWN -> {
                        temdown = it.value.toFloat()
                    }
                    WARNING_TEM_TIME -> {
                        temtime = it.value.toInt()
                    }
                }
            }

            if (this.temup != temup || this.temdown != temdown || this.temtime != temtime) {
                if (::temFuture.isInitialized) {
                    temFuture.cancel(false)
                }
                this.temup = temup
                this.temdown = temdown
                this.temtime = temtime
                temFuture = Pool.instance.scheduleWithFixedDelay(0, temtime.toLong() * 1000) {
                    iAcceptAidlInterface.sendMessage(
                        TEM.toString(),
                        temup.toString(),
                        temdown.toString(),
                        "",
                        ""
                    )
                }
            }
        }
    }

    /**
     * 湿度监控
     */
    private fun humTask() {
        Pool.instance.schedule {
            var list = Bs.instance.getArgumentDao().getHum()
            LogUtil.e("湿度检测", list)
            if (list.isEmpty()) {
                return@schedule
            }
            var humup = 0.0f
            var humdown = 0.0f
            var humtime = 0
            list.forEach {
                when (it.key) {
                    WARNING_HUM_UP -> {
                        humup = it.value.toFloat()
                    }
                    WARNING_HUM_DOWN -> {
                        humdown = it.value.toFloat()
                    }
                    WARNING_HUM_TIME -> {
                        humtime = it.value.toInt()
                    }
                }
            }

            if (this.humup != humup || this.humdown != humdown || this.humtime != humtime) {
                if (::humFuture.isInitialized) {
                    humFuture.cancel(false)
                }
                this.humup = humup
                this.humdown = humdown
                this.humtime = humtime
                humFuture = Pool.instance.scheduleWithFixedDelay(0, humtime.toLong() * 1000) {
                    iAcceptAidlInterface.sendMessage(
                        HUM.toString(),
                        humup.toString(),
                        humdown.toString(),
                        "",
                        ""
                    )
                }
            }
        }
    }


    /**
     * 效期
     */
    private fun validity() {
        Pool.instance.schedule {
            var list = Bs.instance.getArgumentDao().getTimeAhead()
            LogUtil.e("效期检测", list)
            if (list.isEmpty()) {
                return@schedule
            }
            var point = ""
            var timea = ""

            list.forEach {
                if (it.key == POINT_AHEAD) {
                    point = it.value
                }
                if (it.key == TIME_AHEAD) {
                    timea = it.value
                }
            }

            if (point != null && point != "" && DateUtil().timeIs(point)) {
                var drugList = Bs.instance.getDataDao().getAllDrug()
                drugList.forEach {
                    val time = DateUtil().diffDays(it.validity)
                    if (it.validity != "" && time < timea.toInt() && time >= 0) {
//                        iAcceptAidlInterface.sendMessage(
//                            VALIDITY.toString(),
//                            it.drugCode,
//                            it.cabinetCode,
//                            it.drawerCode,
//                            it.gridCode.toString(),
//                        )
                        val warningBean =
                            WarnBillBean(
                                "",
                                "",
                                WARNING_VALIDITY,
                                "",
                                0,
                                System.currentTimeMillis()
                            )
                        Bs.instance.getWarningDao().insert(warningBean)
                    }
                }
            }
        }
    }


    /**
     * 库存
     */
    private fun inventory() {
        Pool.instance.schedule {
            var drugList = Bs.instance.getDrugDao().getAllDrugs()
            LogUtil.e("库存检测", drugList)
            if (drugList.isEmpty()) {
                return@schedule
            }
            var drugMap = mutableMapOf<String, DrugBean>()
            drugList.forEach {
                drugMap[it.drugCode] = it
            }
            var dataList = Bs.instance.getDataDao().getAllDrug()
            var dataMap = mutableMapOf<String, Int>()
            dataList.toMutableList().fa({
                dataMap[it.drugCode] != null
            }, {
                var n = dataMap[it.drugCode]
                dataMap[it.drugCode] = n!! + 1
            }, {
                dataMap[it.drugCode] = 1
            })
            dataMap.forEach {
                val safeStockCount = drugMap[it.key]?.safeStockCount
                if (safeStockCount != null && safeStockCount > it.value) {
//                    iAcceptAidlInterface.sendMessage(
//                        SAFESTOCKCOUNT.toString(),
//                        drugMap[it.key]?.drugCode,
//                        drugMap[it.key]?.name,
//                        "",
//                        "",
//                    )
                    val warningBean =
                        WarnBillBean(
                            "",
                            "",
                            WARNING_SAFESTOCKCOUNT,
                            "",
                            0,
                            System.currentTimeMillis()
                        )
                    Bs.instance.getWarningDao().insert(warningBean)
                }
            }
        }
    }


    /**
     * 过期报警
     */
    private fun overTime() {
        Pool.instance.schedule {
            var list = Bs.instance.getArgumentDao().getOverTime()
            LogUtil.e("过期报警", list)
            if (list.isEmpty()) {
                return@schedule
            }
            var point = ""
            list.forEach {
                if (it.key == TIME_OVER) {
                    point = it.value
                }
            }
            if (point != null && point != "" && DateUtil().timeIs(point)) {
                if (DateUtil().timeIs(point)) {
                    var drugList = Bs.instance.getDataDao().getAllDrug()
                    drugList.forEach {
                        val time = DateUtil().diffDays(it.validity)
//                        if (it.validity != "" && time < 0) {
//                            iAcceptAidlInterface.sendMessage(
//                                OVER_TIME.toString(),
//                                it.drugCode,
//                                it.cabinetCode,
//                                it.drawerCode,
//                                it.gridCode.toString(),
//                            )
//                        }
                        val warningBean =
                            WarnBillBean(
                                "",
                                "",
                                WARNING_TIME_OVER,
                                "",
                                0,
                                System.currentTimeMillis()
                            )
                        Bs.instance.getWarningDao().insert(warningBean)
                    }
                }
            }
        }
    }


}


