package com.cannan.cabinet;

import io.reactivex.rxjava3.core.Observable;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;

/**
 * @author Ming
 * 2022/4/28
 */
public interface API2 {

    @GET("project/tree/json")
    Observable<Call<ResponseBody>> gettime();
}
