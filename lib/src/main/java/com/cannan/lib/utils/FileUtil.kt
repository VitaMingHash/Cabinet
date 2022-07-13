package com.cannan.lib.utils

import android.util.Log
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

/**
 * @author Ming
 * 2022/7/13
 * 文件工具类
 */
class FileUtil {

    /**
     * 复制文件工具类
     * @param fromFile File
     * @param toFile File
     * @param rewrite Boolean
     */
    fun copyfile(fromFile: File, toFile: File, rewrite: Boolean) {
        if (!fromFile.exists()) {
            return
        }
        if (!fromFile.isFile) {
            return
        }
        if (!fromFile.canRead()) {
            return
        }
        if (!toFile.parentFile.exists()) {
            toFile.parentFile.mkdirs()
        }
        if (toFile.exists() && rewrite) {
            toFile.delete()
        }
        try {
            val fosfrom = FileInputStream(fromFile)
            val fosto = FileOutputStream(toFile)
            val bt = ByteArray(1024)
            var c: Int
            while (fosfrom.read(bt).also { c = it } > 0) {
                fosto.write(bt, 0, c) //将内容写到新文件当中
            }
            fosfrom.close()
            fosto.close()
        } catch (ex: Exception) {
        }
    }
}