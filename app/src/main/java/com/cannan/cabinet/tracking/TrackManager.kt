package com.cannan.cabinet.tracking

import android.app.Service
import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import com.cannan.cabinet.IAcceptAidlInterface
import com.cannan.cabinet.ITrackAidlInterface
import com.cannan.cabinet.MyApplication
import com.cannan.cabinet.room.bean.TrackBean
import com.cannan.cabinet.warning.AcceptWarningService
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.ServiceUtil
import com.sun.jna.StringArray

/**
 * @author Ming
 * 2022/7/11
 * 埋点上传
 */
object TrackManager {
    lateinit var iTrackAidlInterface: ITrackAidlInterface
    var keepDays = 20

    /**
     * 初始化
     */
    fun initTrackService(days: Int = 20) {
        keepDays = days
        val intentService = Intent(MyApplication.instance, TrackService::class.java)
        MyApplication.instance.bindService(
            intentService,
            serviceConnection,
            Service.BIND_AUTO_CREATE
        )
    }

    private var serviceConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            iTrackAidlInterface = ITrackAidlInterface.Stub.asInterface(service)
        }

        override fun onServiceDisconnected(name: ComponentName) {

        }
    }


    /**
     * 添加日志
     * @param parameters Array<String> 参数值
     */
    fun addTrack(parameters: Array<String>) {
        var stringBuffer = StringBuffer()
        for (parameter in parameters) {
            stringBuffer.append(parameter)
        }
        val element = Thread.currentThread().stackTrace[3]
        iTrackAidlInterface.sendLog("", element.toString(), stringBuffer.toString())
    }


    /**
     * 添加日志
     * @param remark String 备注
     * @param parameters Array<String> 参数值
     */
    fun addTrack(remark: String, parameters: Array<String>) {
        var stringBuffer = StringBuffer()
        for (parameter in parameters) {
            stringBuffer.append(parameter)
        }
        val element = Thread.currentThread().stackTrace[3]
        iTrackAidlInterface.sendLog(remark, element.toString(), stringBuffer.toString())
    }


}