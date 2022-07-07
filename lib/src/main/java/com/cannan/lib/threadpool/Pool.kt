package com.cannan.lib.threadpool

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.cannan.cabinet.SCHEDULE_POOL_SIZE
import com.cannan.lib.lifecycle.LifeCycleManager
import com.cannan.lib.lifecycle.LifecycleCallBack
import com.cannan.lib.utils.MainLooper
import java.util.concurrent.*

/**
 * @author Ming
 * 2022/4/28
 * 线程池封装
 */
class Pool {
    private lateinit var scheduledThreadPool: ScheduledExecutorService
    private lateinit var fixedThreadPool: ExecutorService

    companion object {
        val instance: Pool by lazy(mode = LazyThreadSafetyMode.SYNCHRONIZED) {
            Pool()
        }
    }

    /**
     * 单次执行
     */
    fun schedule(runnable: Runnable) {
        initFixedPool().submit(runnable)
    }

    /**
     * 单次执行
     */
    fun schedule(fragment: Fragment, runnable: Runnable) {
        val future = initFixedPool().submit(runnable)
        removeFuture(fragment, future)
    }

    /**
     * 单次执行
     */
    fun schedule(activity: FragmentActivity, runnable: Runnable) {
        val future = initFixedPool().submit(runnable)
        removeFuture(activity, future)
    }

    /**
     * 单次定时执行
     */
    fun schedule(delay: Long, runnable: Runnable) {
        initScheduledPool().schedule(runnable, delay, TimeUnit.MILLISECONDS)
    }

    /**
     * 单次定时执行
     */
    fun schedule(fragment: Fragment, delay: Long, runnable: Runnable): ScheduledFuture<*> {
        val future = initScheduledPool().schedule(runnable, delay, TimeUnit.MILLISECONDS)
        removeFuture(fragment, future)
        return future
    }

    /**
     * 单次定时执行
     */
    fun schedule(activity: FragmentActivity, delay: Long, runnable: Runnable): ScheduledFuture<*> {
        val future = initScheduledPool().schedule(runnable, delay, TimeUnit.MILLISECONDS)
        removeFuture(activity, future)
        return future
    }


    /**
     * 单次主线程定时执行
     */
    fun scheduleMain(delay: Long, runnable: Runnable): ScheduledFuture<*> {
        return initScheduledPool().schedule(
            Runnable { MainLooper.runOnUiThread(runnable) },
            delay,
            TimeUnit.MILLISECONDS
        )
    }

    /**
     * 单次主线程定时执行
     */
    fun scheduleMain(fragment: Fragment, delay: Long, runnable: Runnable): ScheduledFuture<*> {
        val future = initScheduledPool().schedule(
            Runnable { MainLooper.runOnUiThread(runnable) },
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(fragment, future)
        return future
    }

    /**
     * 单次主线程定时执行
     */
    fun scheduleMain(activity: FragmentActivity, delay: Long, runnable: Runnable) {
        val future = initScheduledPool().schedule(
            Runnable { MainLooper.runOnUiThread(runnable) },
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(activity, future)
    }

    /**
     * 重复任务 子线程 任务之间没有关联
     */
    fun scheduleAtFixedRate(
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        return initScheduledPool().scheduleAtFixedRate(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
    }

    /**
     * 重复任务 子线程 任务之间没有关联
     */
    fun scheduleAtFixedRate(
        fragment: Fragment,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleAtFixedRate(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(fragment, future)
        return future
    }

    /**
     * 重复任务 子线程 任务之间没有关联
     */
    fun scheduleAtFixedRate(
        activity: FragmentActivity,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleAtFixedRate(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(activity, future)
        return future
    }

    /**
     * 重复任务 子线程 上一个任务执行后再定时执行
     */
    fun scheduleWithFixedDelay(
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleWithFixedDelay(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        return future
    }


    /**
     * 重复任务 子线程 上一个任务执行后再定时执行
     */
    fun scheduleWithFixedDelay(
        fragment: Fragment,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleWithFixedDelay(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(fragment, future)
        return future
    }

    /**
     * 重复任务 子线程 上一个任务执行后再定时执行
     */
    fun scheduleWithFixedDelay(
        activity: FragmentActivity,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleWithFixedDelay(
            runnable,
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(activity, future)
        return future
    }

    /**
     * 重复任务 主线程 任务之间没有关联
     */
    fun scheduleMainAtFixedRate(initialDelay: Long, delay: Long, runnable: Runnable) {
        initScheduledPool().scheduleAtFixedRate(
            Runnable { MainLooper.runOnUiThread(runnable) },
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
    }

    /**
     * 重复任务 主线程 任务之间没有关联
     */
    fun scheduleMainAtFixedRate(
        fragment: Fragment,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ) {
        val future = initScheduledPool().scheduleAtFixedRate(
            Runnable { MainLooper.runOnUiThread(runnable) },
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(fragment, future)
    }

    /**
     * 重复任务 主线程 任务之间没有关联
     */
    fun scheduleMainAtFixedRate(
        activity: FragmentActivity,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleAtFixedRate(
            Runnable { MainLooper.runOnUiThread(runnable) },
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(activity, future)
        return future
    }

    /**
     * 重复任务 主线程 上一个任务执行后再定时执行
     */
    fun scheduleMainWithFixedDelay(
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        return initScheduledPool().scheduleWithFixedDelay(Runnable {
            MainLooper.runOnUiThread(
                runnable
            )
        }, initialDelay, delay, TimeUnit.MILLISECONDS)
    }


    /**
     * 重复任务 主线程 上一个任务执行后再定时执行
     */
    fun scheduleMainWithFixedDelay(
        fragment: Fragment,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ): ScheduledFuture<*> {
        val future = initScheduledPool().scheduleWithFixedDelay(
            Runnable { MainLooper.runOnUiThread(runnable) },
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(fragment, future)
        return future
    }

    /**
     * 重复任务 主线程 上一个任务执行后再定时执行
     */
    fun scheduleMainWithFixedDelay(
        activity: FragmentActivity,
        initialDelay: Long,
        delay: Long,
        runnable: Runnable
    ) {
        val future = initScheduledPool().scheduleWithFixedDelay(
            Runnable { MainLooper.runOnUiThread(runnable) },
            initialDelay,
            delay,
            TimeUnit.MILLISECONDS
        )
        removeFuture(activity, future)
    }

    fun initFixedPool(): ExecutorService {
        if (!::fixedThreadPool.isInitialized) {
            fixedThreadPool = ThreadPoolExecutor(
                SCHEDULE_POOL_SIZE,
                SCHEDULE_POOL_SIZE,
                0L,
                TimeUnit.MICROSECONDS,
                LinkedBlockingQueue()
            )
        }
        return fixedThreadPool
    }

    fun initScheduledPool(): ScheduledExecutorService {
        if (!::scheduledThreadPool.isInitialized) {
            scheduledThreadPool = Executors.newScheduledThreadPool(SCHEDULE_POOL_SIZE)
        }
        return scheduledThreadPool
    }

    /**
     * 销毁任务
     */
    private fun removeFuture(activity: FragmentActivity, futureTask: Future<*>) {
        LifeCycleManager().createEmptyFragment(activity, object : LifecycleCallBack {
            override fun onStart() {

            }

//            override fun onPause() {
//
//            }

            override fun onDestory(code: Int) {
                futureTask.cancel(false)
            }
        })
    }

    /**
     * 销毁任务
     */
    private fun removeFuture(fragment: Fragment, futureTask: Future<*>) {
        LifeCycleManager().createEmptyFragment(fragment, object : LifecycleCallBack {
            override fun onStart() {

            }

//            override fun onPause() {
//
//            }

            override fun onDestory(code: Int) {
                futureTask.cancel(false)
            }
        })
    }

}