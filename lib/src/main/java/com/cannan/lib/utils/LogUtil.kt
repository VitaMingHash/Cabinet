package com.cannan.lib.utils

import android.util.Log
import java.lang.StringBuilder

/**
 * @author Ming
 * 2022/4/28
 * 日志打印工具类
 */
class LogUtil {
    companion object {
        val TAG = "——————————| log |——————————  Thread:"
        fun v(any: Any) {
            logUtilInternal(LogType.V, null, any)
        }

        fun v(any1: Any, any2: Any) {
            logUtilInternal(LogType.V, any1, any2)
        }

        fun d(any: Any) {
            logUtilInternal(LogType.D, null, any)
        }

        fun d(any1: Any, any2: Any) {
            logUtilInternal(LogType.D, any1, any2)
        }

        fun i(any: Any) {
            logUtilInternal(LogType.I, null, any)
        }

        fun i(any1: Any, any2: Any) {
            logUtilInternal(LogType.I, any1, any2)
        }

        fun w(any: Any) {
            logUtilInternal(LogType.W, null, any)
        }

        fun w(any1: Any, any2: Any) {
            logUtilInternal(LogType.W, any1, any2)
        }

        fun e(any: Any) {
            logUtilInternal(LogType.E, null, any)
        }

        fun e(any1: Any, any2: Any) {
            logUtilInternal(LogType.E, any1, any2)
        }

        fun logUtilInternal(logType: LogType, any1: Any?, any2: Any?, clzName: Boolean = true, verson: Int? = null) {
            val threadName = Thread.currentThread().name
            val traceElements = Thread.currentThread().stackTrace
            val element = if (verson == null) traceElements[5] else traceElements[verson]
            val keyTitle = content(any1)
            val valueTitle = content(any2)

            if (keyTitle != null) {
                val keytitleSize = keyTitle.length
                val valueTitleSize = valueTitle!!.length
                if (keytitleSize > valueTitleSize) {
                    for (p in 1..keytitleSize - valueTitleSize) {
                        valueTitle.apply {
                            this.append(" ")
                        }
                    }
                }
                if (valueTitleSize > keytitleSize) {
                    for (p in 1..valueTitleSize - keytitleSize) {
                        keyTitle.apply {
                            this.append(" ")
                        }
                    }
                }
            }
            when (logType) {
                LogType.V -> {
                    Log.v(
                            "",
                            TAG + threadName + " (" + element.fileName + ":" + element.lineNumber + ") "
                    )
                    if (clzName) {
                        if (any1 != null) {
                            Log.v("", keyTitle.toString() + "数据: " + DtUtil.converToString(any1))
                        }
                        Log.v("", valueTitle.toString() + "数据: " + DtUtil.converToString(any2))
                    } else {
                        if (any1 != null) {
                            Log.v("", DtUtil.converToString(any1))
                        }
                        Log.v("", DtUtil.converToString(any2))
                    }

                }
                LogType.D -> {
                    Log.d(
                            "",
                            TAG + threadName + " (" + element.fileName + ":" + element.lineNumber + ") "
                    )
                    if (clzName) {
                        if (any1 != null) {
                            Log.d("", keyTitle.toString() + "数据: " + DtUtil.converToString(any1))
                        }
                        Log.d("", valueTitle.toString() + "数据: " + DtUtil.converToString(any2))
                    } else {
                        if (any1 != null) {
                            Log.d("", DtUtil.converToString(any1))
                        }
                        Log.d("", DtUtil.converToString(any2))
                    }

                }
                LogType.I -> {
                    Log.i(
                            "",
                            TAG + threadName + " (" + element.fileName + ":" + element.lineNumber + ") "
                    )
                    if (clzName) {
                        if (any1 != null) {
                            Log.i("", keyTitle.toString() + "数据: " + DtUtil.converToString(any1))
                        }
                        Log.i("", valueTitle.toString() + "数据: " + DtUtil.converToString(any2))
                    } else {
                        if (any1 != null) {
                            Log.i("", DtUtil.converToString(any1))
                        }
                        Log.i("", DtUtil.converToString(any2))
                    }

                }
                LogType.W -> {
                    Log.w(
                            "",
                            TAG + threadName + " (" + element.fileName + ":" + element.lineNumber + ") "
                    )
                    if (clzName) {
                        if (any1 != null) {
                            Log.w("", keyTitle.toString() + "数据: " + DtUtil.converToString(any1))
                        }
                        Log.w("", valueTitle.toString() + "数据: " + DtUtil.converToString(any2))
                    } else {
                        if (any1 != null) {
                            Log.w("", DtUtil.converToString(any1))
                        }
                        Log.w("", DtUtil.converToString(any2))
                    }

                }
                LogType.E -> {
                    Log.e(
                            "",
                            TAG + threadName + " (" + element.fileName + ":" + element.lineNumber + ") "
                    )
                    if (clzName) {
                        if (any1 != null) {
                            Log.e("", keyTitle.toString() + "数据: " + DtUtil.converToString(any1))
                        }
                        Log.e("", valueTitle.toString() + "数据: " + DtUtil.converToString(any2))
                    } else {
                        if (any1 != null) {
                            Log.e("", DtUtil.converToString(any1))
                        }
                        Log.e("", DtUtil.converToString(any2))
                    }

                }
            }
        }

        /**
         * 包装类型、HashCode、数据
         */
        private fun content(any: Any?): StringBuilder? {
            var log = StringBuilder()
            if (any == null) {
                return null
            }
            log.append("类型:${any.javaClass.name}  HashCode:")
            log.append(any.hashCode())
            log.append("   ")
            return log
        }
    }

    enum class LogType {
        V, D, I, W, E
    }


}