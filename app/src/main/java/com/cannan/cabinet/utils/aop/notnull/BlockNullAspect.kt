package com.cannan.lib.aop.click

import android.util.LruCache
import com.cannan.lib.aop.monitor.BlockNull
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
class BlockNullAspect {

    @Pointcut("execution(@BlockNull * * (..)) && @annotation(blockNull)")
    fun blockNull(block: BlockNull) {
    }

    @Around("blockNull(block)")
    fun addBlockNull(proceedingJoinPoint: ProceedingJoinPoint, blockNull: BlockNull) {
        if (blockNull.hashCode() != 0) {
            proceedingJoinPoint.proceed()
        }
    }

}