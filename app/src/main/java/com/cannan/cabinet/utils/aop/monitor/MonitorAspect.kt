package com.cannan.cabinet.utils.aop.monitor

import android.util.Log
import com.cannan.lib.utils.LogUtil
import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.aspectj.lang.annotation.Pointcut

/**
 * @author Ming
 * 2022/4/29
 *
 */
@Aspect
class MonitorAspect {
    @Pointcut("execution(@Monitor * * (..)) && @annotation(monitor)")
    fun monitor(monitor: Monitor?) {
    }

    @Around("monitor(monitor)")
    @Throws(Throwable::class)
    fun getClickPoint(proceedingJoinPoint: ProceedingJoinPoint, monitor: Monitor?) {
        LogUtil.e("1111")
        val startTime = System.currentTimeMillis()
        proceedingJoinPoint.proceed()
        LogUtil.e("1111")
        val stringBuffer = StringBuffer()
        stringBuffer.append("\t")
        LogUtil.e("1111")
        stringBuffer.append("Method: ")
        stringBuffer.append(proceedingJoinPoint.signature)
        val traceElements = Thread.currentThread().stackTrace
        val element = traceElements[3]
        LogUtil.e("1111")
        stringBuffer.append(" (" + element.fileName + ":" + element.lineNumber + ") ")
        stringBuffer.append("\t\t")
        stringBuffer.append("Expend Time: ")
        LogUtil.e("1111")
        stringBuffer.append(System.currentTimeMillis() - startTime)
        stringBuffer.append("ms")
        Log.e(TAG, stringBuffer.toString())
    }

    companion object {
        private const val TAG = "TimeConsume"
    }
}