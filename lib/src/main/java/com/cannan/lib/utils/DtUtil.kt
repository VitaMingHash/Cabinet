package com.cannan.lib.utils

import android.util.LruCache
import java.lang.StringBuilder
import java.nio.charset.Charset
import java.util.*

/**
 * @author Ming
 * 2022/4/28
 * 数据处理类
 */
class DtUtil {
    companion object {
        /**
         * 各种类型转String
         */
        fun converToString(any: Any?): String {
            var log = StringBuilder()
            if (any == null) {
                return "null"
            }
            if (any == "") {
                return ""
            }
            if (any is List<*>) {
                any.forEach {
                    log.append(it.toString())
                    log.append(",")
                }
                if (log.isNotEmpty()) {
                    log.deleteCharAt(log.length - 1)
                }
                return log.toString()
            }
            if (any is Map<*, *>) {
                any.forEach {
                    log.append("[key = ")
                    log.append(it.key.toString())
                    log.append(" value = ")
                    log.append(it.value.toString())
                    log.append("];")
                }
                if (log.isNotEmpty()) {
                    log.deleteCharAt(log.length - 1)
                }
                return log.toString()
            }
            if (any is Set<*>) {
                any.forEach {
                    log.append(it.toString())
                    log.append(",")
                }
                if (log.isNotEmpty()) {
                    log.deleteCharAt(log.length - 1)
                }
                return log.toString()
            }
            if (any is Stack<*>) {
                any.forEach {
                    log.append(it.toString())
                    log.append(",")
                }
                if (log.isNotEmpty()) {
                    log.deleteCharAt(log.length - 1)
                }
                return log.toString()
            }
            if (any is String) {
                return any
            }
            if (any is ByteArray) {
                return any.toString(Charset.defaultCharset())
            }
            if (any is Array<*>) {
                any.forEach {
                    log.append(it.toString())
                    log.append(",")
                }
                if (log.isNotEmpty()) {
                    log.deleteCharAt(log.length - 1)
                }
                return log.toString()
            }

            return any.toString()
        }


    }
}