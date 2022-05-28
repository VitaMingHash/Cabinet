package com.cannan.cabinet


import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * @author Ming
 * 2022/4/28
 *
 */
interface API {

    @GET("banner/json")
    fun js(): Call<ResponseBody>

}