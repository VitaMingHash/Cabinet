package com.cannan.cabinet

import android.app.Activity
import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.framework.mvc.BaseFragment
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.threadpool.Pool
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/7
 * 扩展类
 */


/**
 * 单次执行
 */
fun BaseVPresenter<*>.pool(runnable: Runnable) {
    if (this.v is Activity) {
        Pool.instance.schedule(this.v as FragmentActivity, runnable)
    } else if (this.v is Fragment) {
        Pool.instance.schedule(this.v as Fragment, runnable)
    }
}

/**
 * 判断Presenter中的v是否为空
 * @receiver BaseVPresenter<*>
 * @return Boolean
 */
fun BaseVPresenter<*>.vNotNull(): Boolean {
    return this.v != null
}


/**
 * 单次定时执行
 */
fun BaseVPresenter<*>.pool(delay: Long, runnable: Runnable): ScheduledFuture<*>? {
    if (this.v is Activity) {
        return Pool.instance.schedule(this.v as FragmentActivity, delay, runnable)
    } else if (this.v is Fragment) {
        return Pool.instance.schedule(this.v as Fragment, delay, runnable)
    }
    return null
}

/**
 * 单次执行
 */
fun BaseActivity.pool(runnable: Runnable) {
    Pool.instance.schedule(this, runnable)
}

/**
 * 单次执行
 */
fun BaseFragment.pool(runnable: Runnable) {
    Pool.instance.schedule(this, runnable)
}

/**
 * 单次定时执行
 */
fun BaseActivity.pool(delay: Long, runnable: Runnable) {
    Pool.instance.schedule(this, delay, runnable)
}

/**
 * 单次定时执行
 */
fun BaseFragment.pool(delay: Long, runnable: Runnable) {
    Pool.instance.schedule(this, delay, runnable)
}

/**
 * 单次执行
 */
fun BaseFragment.poolMain(delay: Long, runnable: Runnable): ScheduledFuture<*> {
    return Pool.instance.scheduleMain(this, delay, runnable)
}

/**
 * 单次主线程定时执行
 */
fun BaseActivity.poolMain(delay: Long, runnable: Runnable) {
    Pool.instance.scheduleMain(this, delay, runnable)
}

/**
 * 重复任务 子线程 任务之间没有关联
 */
fun BaseActivity.poolAt(initialDelay: Long, delay: Long, runnable: Runnable): ScheduledFuture<*> {
    return Pool.instance.scheduleAtFixedRate(this, initialDelay, delay, runnable)
}

/**
 * 重复任务 子线程 任务之间没有关联
 */
fun BaseFragment.poolAt(initialDelay: Long, delay: Long, runnable: Runnable): ScheduledFuture<*> {
    return Pool.instance.scheduleAtFixedRate(this, initialDelay, delay, runnable)
}

/**
 * 重复任务 子线程 上一个任务执行后再定时执行
 */
fun BaseActivity.poolWith(initialDelay: Long, delay: Long, runnable: Runnable): ScheduledFuture<*> {
    return Pool.instance.scheduleWithFixedDelay(this, initialDelay, delay, runnable)
}


/**
 * 重复任务 子线程 上一个任务执行后再定时执行
 */
fun BaseFragment.poolWith(initialDelay: Long, delay: Long, runnable: Runnable): ScheduledFuture<*> {
    return Pool.instance.scheduleWithFixedDelay(this, initialDelay, delay, runnable)
}


/**
 * 重复任务 主线程 任务之间没有关联
 */
fun BaseActivity.poolMainAt(
    initialDelay: Long,
    delay: Long,
    runnable: Runnable
): ScheduledFuture<*> {
    return Pool.instance.scheduleMainAtFixedRate(this, initialDelay, delay, runnable)
}

/**
 * 重复任务 主线程 上一个任务执行后再定时执行
 */
fun BaseActivity.poolMainWith(initialDelay: Long, delay: Long, runnable: Runnable) {
    Pool.instance.scheduleMainWithFixedDelay(this, initialDelay, delay, runnable)
}


fun BaseFragment.poolMainWith(
    initialDelay: Long,
    delay: Long,
    runnable: Runnable
): ScheduledFuture<*> {
    return Pool.instance.scheduleMainWithFixedDelay(this, initialDelay, delay, runnable)
}


fun BaseActivity.toast(content: String) {
    ToastUtil.create(ToastType.COMMON, content, this)
}

fun BaseActivity.toastTrue(content: String) {
    ToastUtil.create(ToastType.TRUE, content, this)
}

fun BaseActivity.toastFalse(content: String) {
    ToastUtil.create(ToastType.FALSE, content, this)
}

fun BaseFragment.toast(content: String) {
    ToastUtil.create(ToastType.COMMON, content, this.activity as Context)
}

fun BaseFragment.toastTrue(content: String) {
    ToastUtil.create(ToastType.TRUE, content, this.activity as Context)
}

fun BaseFragment.toastFalse(content: String) {
    ToastUtil.create(ToastType.FALSE, content, this.activity as Context)
}

