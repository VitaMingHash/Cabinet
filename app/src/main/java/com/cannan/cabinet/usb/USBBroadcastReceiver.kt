package com.cannan.cabinet.usb

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.storage.StorageManager
import android.text.TextUtils
import android.util.Log
import com.blankj.utilcode.util.SPUtils
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.FileUtil
import com.cannan.lib.utils.LogUtil
import java.io.BufferedReader
import java.io.File
import java.io.FileReader
import java.io.IOException
import java.lang.reflect.Method

/**
 * @author Ming
 * 2022/7/13
 *
 */
class USBBroadcastReceiver : BroadcastReceiver() {

    companion object {
        var alertUtil: AlertUtil? = null
    }

    private val TAG = "USBReceiver"
    private val MOUNTS_FILE = "/proc/mounts"
    lateinit var mStorageManager: StorageManager

    override fun onReceive(context: Context, intent: Intent?) {
        mStorageManager = context.getSystemService(Activity.STORAGE_SERVICE) as StorageManager
        val action = intent?.action
        if (action == Intent.ACTION_MEDIA_MOUNTED) {
            val mountPath = intent.data!!.path
            if (!TextUtils.isEmpty(mountPath)) {
                val mounted = isMounted(mountPath)
                if (mounted) {
                    getUName()
                }
            }
        } else if (action == Intent.ACTION_MEDIA_UNMOUNTED || action == Intent.ACTION_MEDIA_EJECT|| action == Intent.ACTION_MEDIA_REMOVED) {
            Log.e(TAG, "onReceive: " + "U盘移除了")
            if (alertUtil == null) {
                return
            }
            if (alertUtil!!.dialog.isShowing) {
                alertUtil!!.dialog.dismiss()
            }
        } else if (action == "android.intent.action.BOOT_COMPLETED") {
            //如果是开机完成，则需要调用另外的方法获取U盘的路径
        }
    }


    /**
     * 判断是否有U盘插入,当U盘开机之前插入使用该方法.
     * @param path
     * @return
     */
    fun isMounted(path: String?): Boolean {
        var blnRet = false
        var strLine: String? = null
        var reader: BufferedReader? = null
        try {
            reader = BufferedReader(FileReader(MOUNTS_FILE))
            while (reader.readLine().also { strLine = it } != null) {
                if (strLine!!.contains(path!!)) {
                    blnRet = true
                    break
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            if (reader != null) {
                try {
                    reader.close()
                } catch (e: IOException) {
                    e.printStackTrace()
                }
                reader = null
            }
        }
        return blnRet
    }

    /**
     * 获取U盘的路径和名称
     */
    private fun getUName() {
        var volumeInfoClazz: Class<*>? = null
        var getVolumes: Method? = null
        var isMountedReadable: Method? = null
        var getType: Method? = null
        var getPath: Method? = null
        var volumes: List<*>? = null
        try {
            volumeInfoClazz = Class.forName("android.os.storage.VolumeInfo")
            getVolumes = StorageManager::class.java.getMethod("getVolumes")
            isMountedReadable = volumeInfoClazz.getMethod("isMountedReadable")
            getType = volumeInfoClazz.getMethod("getType")
            getPath = volumeInfoClazz.getMethod("getPath")
            volumes = getVolumes.invoke(mStorageManager) as List<*>
            var uPath = ""
            for (vol in volumes) {
                if (vol != null && isMountedReadable.invoke(vol) as Boolean && getType.invoke(vol) as Int == 0) {
                    val path2 = getPath.invoke(vol) as File
                    uPath = path2.path
                }
            }
            if (uPath != "") {
                val avtivity = ActivityStackManager.instance.currentActivity() ?: return
                if (alertUtil != null && alertUtil!!.dialog.isShowing) {
                    return
                }
                alertUtil = AlertUtil.Builder(avtivity as Context)
                    .setTitle("提示")
                    .setContent("是否导出盘数据至U")
                    .setLeft("取消")
                    .setRight("确认")
                    .setLeftClickListener {
                        it.dismiss()
                    }
                    .setRightClickListener {
                        it.dismiss()
                        copy(avtivity, uPath)
                    }
                    .build()
                alertUtil!!.show()
            }
        } catch (ex: java.lang.Exception) {
            ex.printStackTrace()
        }
    }

    private fun copy(avtivity: Activity, path: String) {
        var dataBaseFile1 = avtivity.getDatabasePath("DY.db")
        var dataBaseFile2 = avtivity.getDatabasePath("DY.db-shm")
        var dataBaseFile3 = avtivity.getDatabasePath("DY.db-wal")
        var file1 = "${path}/Download/DY.db"
        var file2 = "${path}/Download/DY.db-shm"
        var file3 = "${path}/Download/DY.db-wal"
        FileUtil().copyfile(dataBaseFile1, File(file1), true)
        FileUtil().copyfile(dataBaseFile2, File(file2), true)
        FileUtil().copyfile(dataBaseFile3, File(file3), true)
    }
}