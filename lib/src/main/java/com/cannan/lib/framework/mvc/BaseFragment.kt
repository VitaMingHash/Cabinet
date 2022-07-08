package com.cannan.lib.framework.mvc

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.cannan.lib.utils.LogUtil
import com.trello.rxlifecycle4.components.support.RxDialogFragment


/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BaseFragment : RxDialogFragment() {
    private var mRootView: View? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        initStart()
        if (mRootView == null && getLayoutId() != null) {
            mRootView = inflater.inflate(getLayoutId()!!, container, false)
        }
        val parent = mRootView?.parent as? ViewGroup
        parent?.removeView(mRootView)
        return mRootView
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView(view, savedInstanceState)
        initData()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        userVisibleHint = true
    }

    /**
     * 初始化 加载布局前调用
     */
    open fun initStart() {

    }

    protected abstract fun getLayoutId(): Int?

    protected abstract fun initView(view: View, savedInstanceState: Bundle?)

    protected abstract fun initData()


}