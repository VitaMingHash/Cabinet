package com.cannan.cabinet.utils.aop.click

import android.util.Log
import android.util.LruCache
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
class ClickAspect {

    @Pointcut("execution(@ClickSingle * * (..)) && @annotation(clickSingle)")
    fun click(clickSingle: ClickSingle) {
    }

    @Around("click(clickSingle)")
    fun getClickPoint(proceedingJoinPoint: ProceedingJoinPoint, clickSingle: ClickSingle) {
        val time = clickCache.get(proceedingJoinPoint.signature.hashCode())
        if (time != null) {
            if (time + clickSingle.value <= System.currentTimeMillis()){
                clickCache.put(proceedingJoinPoint.signature.hashCode(), System.currentTimeMillis())
                proceedingJoinPoint.proceed()
            }
        } else {
            clickCache.put(proceedingJoinPoint.signature.hashCode(), System.currentTimeMillis())
            proceedingJoinPoint.proceed()
        }
    }

    companion object {
        private val clickCache = LruCache<Int, Long>(5)
    }
}