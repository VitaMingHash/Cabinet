package com.cannan.cabinet.camera

import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
import com.cannan.cabinet.*
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/6/26
 *
 */
class CameraManager {
    lateinit var deviceItem: DevManageGuider.DeviceItem

    //    fun initCamera() {
//        var name = ""
//        var ip = ""
//        var port = ""
//        var username = ""
//        var pwd = ""
//        Pool.instance.schedule {
//            Bs.instance.getArgumentDao().getAll().forEach {
//                when (it.key) {
//                    CAMERA_NAME -> {
//                        name = it.value
//                    }
//                    CAMERA_IP -> {
//                        ip = it.value
//                    }
//                    CAMERA_PORT -> {
//                        port = it.value
//                    }
//                    CAMERA_USERNAME -> {
//                        username = it.value
//                    }
//                    CAMERA_PWD -> {
//                        pwd = it.value
//                    }
//                }
//            }
//            if (name != "" && ip != "" && port != "" && username != "" && pwd != "") {
//                var deviceItem = SDKGuider.g_sdkGuider.m_comDMGuider.DeviceItem()
//                deviceItem.m_szDevName = name
//                var info = SDKGuider.g_sdkGuider.m_comDMGuider.DevNetInfo(ip, port, username, pwd)
//                deviceItem.m_struNetInfo = info
//                if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna(
//                        deviceItem.m_szDevName,
//                        info
//                    )
//                ) {
//                    LogUtil.e("添加成功")
//                } else {
//                    LogUtil.e("添加失败")
//                }
//            }
//        }
//    }
//
//    fun test() {
//        val name = "192.168.1.2"
//        val ip = "192.168.1.2"
//        val port = "8000"
//        val username = "admin"
//        val pwd = "wbl12345"
//        deviceItem = SDKGuider.g_sdkGuider.m_comDMGuider.DeviceItem()
//        deviceItem.m_szDevName = name
//        deviceItem.m_struNetInfo =
//            SDKGuider.g_sdkGuider.m_comDMGuider.DevNetInfo(ip, port, username, pwd)
//        if (deviceItem.m_szDevName.isEmpty()) {
//            deviceItem.m_szDevName = deviceItem.m_struNetInfo.m_szIp
//        }
//
//        if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna(
//                deviceItem.m_szDevName,
//                deviceItem.m_struNetInfo
//            )
//        ) {
//            LogUtil.e("成功")
//        } else {
//            LogUtil.e("失败")
//        }
//
//    }
//
//
    fun login2(context: Context) {
        val name = "192.168.1.2"
        val ip = "192.168.1.2"
        val port = "8000"
        val username = "admin"
        val pwd = "wbl12345"
        var deviceItem = SDKGuider.g_sdkGuider.m_comDMGuider.DeviceItem()
        deviceItem.m_szDevName = name
        deviceItem.m_struNetInfo =
            SDKGuider.g_sdkGuider.m_comDMGuider.DevNetInfo(ip, port, username, pwd)
        if (deviceItem.m_szDevName.isEmpty()) {
            deviceItem.m_szDevName = deviceItem.m_struNetInfo.m_szIp
        }
        if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna(
                deviceItem.m_szDevName,
                deviceItem.m_struNetInfo
            )
        ) {
            LogUtil.e("添加成功")
        } else {
            LogUtil.e("添加失败")
        }
        val list: ArrayList<DevManageGuider.DeviceItem> = ArrayList<DevManageGuider.DeviceItem>()
        list.add(deviceItem)
        SDKGuider.g_sdkGuider.m_comDMGuider.devList = list
        SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex = 0
        if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna_with_index(SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex)) {
            LogUtil.e("登录成功")
            FragPreviewBySurfaceView.instance(context, FragPreviewBySurfaceView::class.java, null)
        } else {
            LogUtil.e("登录失败")
        }
    }

    fun login(context: Context, success: () -> Unit) {
        var name = ""
        var ip = ""
        var port = ""
        var username = ""
        var pwd = ""
        Pool.instance.schedule {
//            Bs.instance.getArgumentDao().getAll().forEach {
//                when (it.key) {
//                    CAMERA_NAME -> {
//                        name = it.value
//                    }
//                    CAMERA_IP -> {
//                        ip = it.value
//                    }
//                    CAMERA_PORT -> {
//                        port = it.value
//                    }
//                    CAMERA_USERNAME -> {
//                        username = it.value
//                    }
//                    CAMERA_PWD -> {
//                        pwd = it.value
//                    }
//                }
//            }

            name = "192.168.1.2"
            ip = "192.168.1.2"
            port = "8000"
            username = "admin"
            pwd = "wbl12345"


            if (name != "" && ip != "" && port != "" && username != "" && pwd != "") {
                var deviceItem = SDKGuider.g_sdkGuider.m_comDMGuider.DeviceItem()
                deviceItem.m_szDevName = name
                deviceItem.m_struNetInfo =
                    SDKGuider.g_sdkGuider.m_comDMGuider.DevNetInfo(ip, port, username, pwd)
                if (deviceItem.m_szDevName.isEmpty()) {
                    deviceItem.m_szDevName = deviceItem.m_struNetInfo.m_szIp
                }
                if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna(
                        deviceItem.m_szDevName,
                        deviceItem.m_struNetInfo
                    )
                ) {
                    LogUtil.e("添加成功")
                } else {
                    LogUtil.e("添加失败")
                }
                val list: ArrayList<DevManageGuider.DeviceItem> =
                    ArrayList<DevManageGuider.DeviceItem>()
                list.add(deviceItem)
                SDKGuider.g_sdkGuider.m_comDMGuider.devList = list
                SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex = 0
                if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna_with_index(SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex)) {
                    LogUtil.e("登录成功")
                    context.startActivity(Intent(context, CameraDialogAvtivity::class.java))
                    success.invoke()

                } else {
                    LogUtil.e("登录失败")
                }
            }
        }
    }


    fun add() {

    }


    fun login(context: Context) {
        var name = ""
        var ip = ""
        var port = ""
        var username = ""
        var pwd = ""
        Pool.instance.schedule {
            Bs.instance.getArgumentDao().getAll().forEach {
                when (it.key) {
                    CAMERA_NAME -> {
                        name = it.value
                    }
                    CAMERA_IP -> {
                        ip = it.value
                    }
                    CAMERA_PORT -> {
                        port = it.value
                    }
                    CAMERA_USERNAME -> {
                        username = it.value
                    }
                    CAMERA_PWD -> {
                        pwd = it.value
                    }
                }
            }

            if (name != "" && ip != "" && port != "" && username != "" && pwd != "") {
                ToastUtil.create(ToastType.FALSE, "请在系统管理-参数配置中设置摄像头信息", context)
                return@schedule
            }
            MainLooper.runOnUiThread {
                deviceItem = SDKGuider.g_sdkGuider.m_comDMGuider.DeviceItem()
                deviceItem.m_szDevName = name
                deviceItem.m_struNetInfo =
                    SDKGuider.g_sdkGuider.m_comDMGuider.DevNetInfo(ip, port, username, pwd)
                if (deviceItem.m_szDevName.isEmpty()) {
                    deviceItem.m_szDevName = deviceItem.m_struNetInfo.m_szIp
                }

                if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna(
                        deviceItem.m_szDevName,
                        deviceItem.m_struNetInfo
                    )
                ) {
                    LogUtil.e("成功")
                    val list: ArrayList<DevManageGuider.DeviceItem> =
                        ArrayList<DevManageGuider.DeviceItem>()
                    list.add(deviceItem)
                    SDKGuider.g_sdkGuider.m_comDMGuider.devList = list
                    SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex = 0
                    if (SDKGuider.g_sdkGuider.m_comDMGuider.login_v40_jna_with_index(SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDevIndex)) {
                        LogUtil.e("login succ")
//            context.startActivity(Intent(context,CameraDialogAvtivity::class.java))
                        FragPreviewBySurfaceView.instance(
                            context,
                            FragPreviewBySurfaceView::class.java,
                            null
                        )
                    } else {
                        LogUtil.e("login failed with ")
                    }
                } else {
                    ToastUtil.create(ToastType.FALSE, "摄像头连接异常", context)
                    LogUtil.e("失败")
                }

            }
        }

    }
}