package com.cannan.cabinet.utils.aop.track

import android.util.LruCache
import com.cannan.lib.aop.monitor.BlockNull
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
class TrackAspect {

    @Pointcut("execution(@Track * * (..)) && @annotation(track)")
    fun track(track: Track) {
    }

    @Around("track(track)")
    fun addBlockNull(proceedingJoinPoint: ProceedingJoinPoint, track: Track) {
        LogUtil.e("1111")
        proceedingJoinPoint.proceed()
    }

}