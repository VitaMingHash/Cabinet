package com.cannan.lib.network

/**
 * @author Ming
 * 2022/4/28
 *
 */
interface CallBack<K> {
    fun onSuccess(k: K)
    fun onFailed(e: Throwable)
}