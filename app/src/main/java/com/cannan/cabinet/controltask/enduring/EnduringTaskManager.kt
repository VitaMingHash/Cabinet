package com.cannan.cabinet.controltask.enduring

import com.cannan.lib.threadpool.Pool
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/7/6
 *
 *
 */
object EnduringTaskManager {

    private var taskMap = mutableMapOf<String, EnduringTaskEntity>()


    /**
     * 定时执行任务
     * @param string String 任务键
     * @param initialDelay Long 初始间隔
     * @param delay Long 执行间隔
     * @param onExecute Function0<Unit> 执行回调
     */
    fun startTask(string: String, initialDelay: Long, delay: Long, onExecute: (ScheduledFuture<*>) -> Unit) {
        taskMap[string]?.task?.cancel(false)
        var task : ScheduledFuture<*>? = null
        task = Pool.instance.scheduleAtFixedRate(initialDelay, delay) {
            task?.let { onExecute.invoke(it) }
        }
        var enduringTaskBean = EnduringTaskEntity()
        enduringTaskBean.initialDelay = initialDelay
        enduringTaskBean.delay = delay
        enduringTaskBean.onExecute = onExecute
        enduringTaskBean.task = task
        taskMap[string] = enduringTaskBean
    }

    /**
     * 定时执行任务
     * @param string String 任务键
     * @param delay Long 执行间隔
     * @param onExecute Function0<Unit> 执行回调
     */
    fun startTask(string: String, delay: Long, onExecute: (ScheduledFuture<*>) -> Unit) {
        taskMap[string]?.task?.cancel(false)
        var task : ScheduledFuture<*>? = null
        task = Pool.instance.scheduleAtFixedRate(delay, delay) {
            task?.let { onExecute.invoke(it) }
        }
        var enduringTaskBean = EnduringTaskEntity()
        enduringTaskBean.initialDelay = delay
        enduringTaskBean.delay = delay
        enduringTaskBean.onExecute = onExecute
        enduringTaskBean.task = task
        taskMap[string] = enduringTaskBean
    }


    /**
     * 定时执行任务
     * @param string String 任务键
     * @param initialDelay Long 初始间隔
     * @param delay Long 执行间隔
     * @param onStart Function0<Unit> 初始化回调
     * @param onExecute Function0<Unit> 执行回调
     */
    fun startTask(
        string: String,
        initialDelay: Long,
        delay: Long,
        onStart: () -> Unit,
        onExecute: (ScheduledFuture<*>) -> Unit
    ) {
        taskMap[string]?.task?.cancel(false)
        onStart.invoke()
        var task : ScheduledFuture<*>? = null
        task = Pool.instance.scheduleAtFixedRate(initialDelay, delay) {
            task?.let { onExecute.invoke(it) }
        }
        var enduringTaskBean = EnduringTaskEntity()
        enduringTaskBean.initialDelay = initialDelay
        enduringTaskBean.delay = delay
        enduringTaskBean.onExecute = onExecute
        enduringTaskBean.onStart = onStart
        enduringTaskBean.task = task
        taskMap[string] = enduringTaskBean
    }


    /**
     * 定时执行任务
     * @param string String 任务键
     * @param delay Long 执行间隔
     * @param onStart Function0<Unit> 初始化回调
     * @param onExecute Function0<Unit> 执行回调
     */
    fun startTask(string: String, delay: Long, onStart: () -> Unit, onExecute: (ScheduledFuture<*>) -> Unit) {
        taskMap[string]?.task?.cancel(false)
        onStart.invoke()
        var task : ScheduledFuture<*>? = null
        task = Pool.instance.scheduleAtFixedRate(delay, delay) {
            task?.let { onExecute.invoke(it) }
        }
        var enduringTaskBean = EnduringTaskEntity()
        enduringTaskBean.initialDelay = delay
        enduringTaskBean.delay = delay
        enduringTaskBean.onExecute = onExecute
        enduringTaskBean.onStart = onStart
        enduringTaskBean.task = task
        taskMap[string] = enduringTaskBean
    }

    /**
     * 重新执行
     * @param string String 任务键
     */
    fun reStartTask(string: String) {
        val task = taskMap[string] ?: return
        if (task.onStartInited()) {
            startTask(string, task.initialDelay, task.delay, task.onStart, task.onExecute)
        } else {
            startTask(string, task.initialDelay, task.delay, task.onExecute)
        }
    }

    /**
     * 重新执行
     * @param string String 任务键
     * @param initialDelay Long 初始间隔
     * @param delay Long 执行间隔
     */
    fun reStartTask(string: String, initialDelay: Long, delay: Long) {
        val task = taskMap[string] ?: return
        if (task.onStartInited()) {
            startTask(string, initialDelay, delay, task.onStart, task.onExecute)
        } else {
            startTask(string, initialDelay, delay, task.onExecute)
        }
    }

    /**
     * 重新执行
     * @param string String 任务键
     * @param delay Long 执行间隔
     */
    fun reStartTask(string: String, delay: Long) {
        val task = taskMap[string] ?: return
        if (task.onStartInited()) {
            startTask(string, delay, task.onStart, task.onExecute)
        } else {
            startTask(string, delay, task.onExecute)
        }
    }


    /**
     * 停止任务
     * @param string String 任务键
     */
    fun stopTask(string: String) {
        val task = taskMap[string] ?: return
        task.task.cancel(false)
    }


}