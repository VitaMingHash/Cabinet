package com.cannan.lib.network

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import autodispose2.AutoDispose
import autodispose2.androidx.lifecycle.AndroidLifecycleScopeProvider
import com.cannan.lib.network.interceptor.ErrCodeInterceptor
import com.cannan.lib.network.interceptor.ErrorCodeCallBack
import com.cannan.lib.network.interceptor.ErrorCodeCallBackString
import com.cannan.lib.network.interceptor.HeaderInterceptor
import com.trello.rxlifecycle4.components.RxActivity
import com.trello.rxlifecycle4.components.RxFragment
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.core.Observer
import io.reactivex.rxjava3.schedulers.Schedulers
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.lang.reflect.ParameterizedType
import java.util.concurrent.Executor
import java.util.concurrent.TimeUnit

/**
 * @author Ming
 * 2022/4/28
 *
 */
open class Concise<I>(private var path: String) {
    var api: I? = null
    private var executor: Executor? = null
    private var showLog = true
    private val interceptorList: MutableList<Interceptor> = ArrayList()
    private val headMap: MutableMap<String, String> = HashMap()


    fun addHeader(key: String, value: String): Concise<I> {
        headMap[key] = value
        return this
    }

    fun getHeadMap(): Map<String, String>? {
        return headMap
    }

    fun setToken(token: String): Concise<I> {
        headMap["Authorization"] = token
        return this
    }

    fun setPath(path: String): Concise<I> {
        this.path = path
        return this
    }

    fun showLog(b: Boolean): Concise<I> {
        showLog = b
        return this
    }

    fun setThreadPool(executor: Executor?): Concise<I> {
        this.executor = executor
        return this
    }

    fun addInterceptors(vararg interceptors: Interceptor): Concise<I> {
        for (interceptor in interceptors) {
            interceptorList.add(interceptor)
        }
        return this
    }


    fun setErrCodeListener(errCode: String, tokenCallBack: ErrorCodeCallBack?): Concise<I> {
        interceptorList.add(ErrCodeInterceptor(errCode, null, tokenCallBack, null))
        return this
    }

    fun setErrCodeListener(errCode: String, tokenKey: String, tokenCallBack: ErrorCodeCallBackString): Concise<I> {
        interceptorList.add(ErrCodeInterceptor(errCode, tokenKey, null, tokenCallBack))
        return this
    }

    fun getPath(): String? {
        return path
    }


    fun build(): Concise<I> {
        val tClass = (javaClass.genericSuperclass as ParameterizedType).actualTypeArguments[0] as Class<I>
        api = Retrofit.Builder()
                .client(createClient())
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
                .baseUrl(path)
                .build()
                .create(tClass)
        return this
    }

    fun <S> request(observable: Observable<S>?, callBack: CallBack<S>) {
        if (callBack != null && observable != null) {
            initObservable(observable)
                    .subscribe(DefaultObserver(callBack))
        }
    }

    fun <S> request(fragment: Fragment?, observable: Observable<S>?, callBack: CallBack<S>) {
        if (callBack != null && observable != null) {
            initObservable(observable)
                    .to(AutoDispose.autoDisposable(AndroidLifecycleScopeProvider.from(fragment)))
                    .subscribe(DefaultObserver(callBack))
        }
    }

    fun <S> request(rxFragment: RxFragment, observable: Observable<S>?, callBack: CallBack<S>) {
        if (callBack != null && observable != null) {
            initObservable(observable)
                    .compose(rxFragment.bindToLifecycle())
                    .subscribe(DefaultObserver(callBack))
        }
    }

    fun <S> request(activity: FragmentActivity, observable: Observable<S>?, callBack: CallBack<S>) {
        if (callBack != null && observable != null) {
            initObservable(observable)
                    .to(AutoDispose.autoDisposable(AndroidLifecycleScopeProvider.from(activity)))
                    .subscribe(DefaultObserver(callBack))
        }
    }

    fun <S> request(rxActivity: RxActivity, observable: Observable<S>?, callBack: CallBack<S>) {
        if (callBack != null && observable != null) {
            initObservable(observable)
                    .compose(rxActivity.bindToLifecycle())
                    .subscribe(DefaultObserver(callBack))
        }
    }

    fun <S> request(observable: Observable<S>?, observer: Observer<S>) {
        if (observer != null&& observable != null) {
            initObservable(observable)
                    .subscribe(observer)
        }
    }

    fun <S> request(fragment: Fragment?, observable: Observable<S>, observer: Observer<S>) {
        if (observer != null) {
            initObservable(observable)
                    .to(AutoDispose.autoDisposable(AndroidLifecycleScopeProvider.from(fragment)))
                    .subscribe(observer)
        }
    }

    fun <S> request(rxFragment: RxFragment, observable: Observable<S>, observer: Observer<S>) {
        if (observer != null) {
            initObservable(observable)
                    .compose(rxFragment.bindToLifecycle())
                    .subscribe(observer)
        }
    }

    fun <S> request(activity: FragmentActivity, observable: Observable<S>, observer: Observer<S>) {
        if (observer != null) {
            initObservable(observable)
                    .to(AutoDispose.autoDisposable(AndroidLifecycleScopeProvider.from(activity)))
                    .subscribe(observer)
        }
    }

    fun <S> request(rxActivity: RxActivity, observable: Observable<S>, observer: Observer<S>) {
        if (observer != null) {
            initObservable(observable)
                    .compose(rxActivity.bindToLifecycle())
                    .subscribe(observer)
        }
    }

    private fun <S> initObservable(observable: Observable<S>): Observable<S> {
        return if (executor == null) {
            observable
                    .delay(5, TimeUnit.MILLISECONDS)
                    .subscribeOn(Schedulers.io())
                    .unsubscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
        } else observable
                .subscribeOn(Schedulers.from(executor))
                .unsubscribeOn(Schedulers.from(executor))
                .observeOn(AndroidSchedulers.mainThread())
    }


    fun createClient(): OkHttpClient? {
        val builder = OkHttpClient.Builder()
        //添加拦截器获取log
        if (showLog) {
            val logging = HttpLoggingInterceptor()
            logging.setLevel(HttpLoggingInterceptor.Level.BODY)
            builder.addInterceptor(logging)
            for (interceptor in interceptorList) {
                builder.addInterceptor(interceptor)
            }
        }
        if (headMap.size > 0) {
            builder.addInterceptor(HeaderInterceptor(headMap))
        }
        builder.dns(HttpDns())
        //        builder.connectTimeout(outTime, TimeUnit.SECONDS);
//        builder.readTimeout(outTime, TimeUnit.SECONDS);
//        builder.writeTimeout(outTime, TimeUnit.SECONDS);
//        builder.addInterceptor(new TokenInterceptor(tokenKey, token));
        return builder.build()
    }
}
