package com.cannan.lib.network.interceptor

import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

/**
 * @author Ming
 * 2022/4/28
 *
 */
class HeaderInterceptor(var map: Map<String, String>) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val builder = chain.request().newBuilder()
        map.forEach {
            builder.addHeader(it.key, it.value)
        }
        val interRequest: Request = builder.build()
        return chain.proceed(interRequest)
    }
}