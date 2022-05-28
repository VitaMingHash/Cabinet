package com.cannan.lib.network

import io.reactivex.rxjava3.core.Observer
import io.reactivex.rxjava3.disposables.Disposable

/**
 * @author Ming
 * 2022/4/28
 *
 */
class DefaultObserver<S>(val callBack: CallBack<S>): Observer<S> {
    override fun onSubscribe(d: Disposable) {
    }

    override fun onNext(s: S) {
        callBack.onSuccess(s)
    }

    override fun onError(e: Throwable) {
        callBack.onFailed(e)
    }

    override fun onComplete() {

    }
}