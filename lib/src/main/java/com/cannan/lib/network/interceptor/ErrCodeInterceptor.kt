package com.cannan.lib.network.interceptor

import android.text.TextUtils
import okhttp3.Interceptor
import okhttp3.Response
import java.nio.charset.Charset

/**
 * @author Ming
 * 2022/4/28
 *
 */
class ErrCodeInterceptor(private val errCode: String, private val tokenKey: String?, private val tokenCallBack: ErrorCodeCallBack?, private val errorCodeCallBackString: ErrorCodeCallBackString?) : Interceptor {
    val UTF8 = Charset.forName("UTF-8")

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val originalResponse = chain.proceed(request)
        val responseBody = originalResponse.body
        val source = responseBody!!.source()
        source.request(Long.MAX_VALUE)
        val buffer = source.buffer()
        var charset: Charset = UTF8
        val contentType = responseBody!!.contentType()
        if (contentType != null) {
            charset = contentType.charset(UTF8)!!
        }
        val bodyString = buffer.clone().readString(charset!!)
        return if (bodyString.contains(errCode)) {
            if (tokenKey == null) {
                tokenCallBack?.token()
                chain.proceed(null!!)
            } else {
                val newToken: String = errorCodeCallBackString!!.token()
                if (TextUtils.isEmpty(newToken)) {
                    return originalResponse
                }
                val newRequest = request.newBuilder().header(tokenKey, newToken).build()
                originalResponse.body!!.close()
                chain.proceed(newRequest)
            }
        } else originalResponse
    }
}