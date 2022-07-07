package com.cannan.cabinet.controltask.enduring

import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/7/6
 *
 */
class EnduringTaskEntity {
    var initialDelay: Long = -1
    var delay: Long = 0
    lateinit var task: ScheduledFuture<*>
    lateinit var onStart: () -> Unit
    lateinit var onExecute: (ScheduledFuture<*>) -> Unit



    fun onStartInited():Boolean{
        return ::onStart.isInitialized
    }
}