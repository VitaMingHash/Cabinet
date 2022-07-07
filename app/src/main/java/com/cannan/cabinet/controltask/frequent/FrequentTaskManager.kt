package com.cannan.cabinet.controltask.frequent

import com.cannan.lib.threadpool.Pool
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/7/5
 * 频繁获取设备状态辅助类
 * 如 锁在位状态、光感状态
 */
object FrequentTaskManager {
    var testMap = mutableMapOf<Int, ReConfig<TestBean>>()
    var times: Int = 0
    lateinit var onTestTask: () -> Unit
    lateinit var testTask: ScheduledFuture<*>

    /**
     * 绑定
     * @param hashCode Int 键
     * @param onBind OnBind<T> 执行回调
     */
    inline fun <reified T> bind(hashCode: Int, onBind: OnBind<T>) {
        bind(hashCode, Config(), onBind)
    }


    /**
     * 绑定
     * @param hashCode Int 键
     * @param config Config 任务配置信息
     * @param onBind OnBind<T> 执行回调
     */
    inline fun <reified T> bind(hashCode: Int, config: Config, onBind: OnBind<T>) {
        when (T::class.java) {
            TestBean::class.java -> {
                testMap[hashCode] = ReConfig(config, onBind as OnBind<TestBean>)
            }
        }
        startTask()
    }

    /**
     * 解绑
     * @param hashCode Int 键
     */
    fun unBind(hashCode: Int) {
        testMap.remove(hashCode)
    }

    /**
     * 初始化任务
     * @param onTestTask Function0<Unit> 执行回调
     */
    fun initTestTask(onTestTask: () -> Unit) {
        FrequentTaskManager.onTestTask = onTestTask
    }

    /**
     * 开始执行任务
     */
    fun startTask() {
        times = 0
        if (FrequentTaskManager::testTask.isInitialized) {
            testTask.cancel(false)
        }
        testTask = Pool.instance.scheduleAtFixedRate(0, 100) {
            onTestTask.invoke()
        }
    }

    /**
     * 执行任务
     * @param str String
     */
    fun send(str: String) {
        times++
        var removeList = mutableListOf<Int>()
        testMap.forEach {
            if (it.value.config.delay == -1 && times == 1) {
                removeList.add(it.key)
                it.value.onBind.bind(TestBean(str))
            } else if ((100 * times) % it.value.config.delay == 0) {
                it.value.onBind.bind(TestBean(str))
            }
        }
        if (removeList.isEmpty()) {
            return
        }
        removeList.forEach {
            testMap.remove(it)
        }
        if (testMap.isEmpty()) {
            testTask.cancel(false)
        }
    }

    /**
     * 停止全部任务
     */
    fun stopAllTask() {

    }

    /**
     * 停止指定任务
     */
    fun stopTask() {

    }

    /**
     * 暂停全部任务
     */
    fun pauseAllTask() {

    }

    /**
     * 暂停指定任务
     */
    fun pauseTask() {

    }

    /**
     * 恢复全部任务
     */
    fun reStartAllTask() {

    }

    /**
     * 恢复指定任务
     */
    fun reStartTask() {

    }
}
