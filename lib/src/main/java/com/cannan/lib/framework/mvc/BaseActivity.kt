package com.cannan.lib.framework.mvc

import android.os.Bundle
import com.cannan.lib.utils.ActivityStackManager
import com.trello.rxlifecycle4.components.support.RxFragmentActivity

/**
 * @author Ming
 * 2022/5/6
 *
 */
abstract class BaseActivity : RxFragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        ActivityStackManager.instance.addActivity(this)
        initStart()
        if (getLayoutId() != null) {
            setContentView(getLayoutId()!!)
        }
        super.onCreate(savedInstanceState)
        initView()
        initData()
    }

    override fun onDestroy() {
        super.onDestroy()
        ActivityStackManager.instance.removeActivity(this)
    }

    open fun createLoading(){

    }

    /**
     * 初始化 加载布局前调用
     */
    fun initStart() {

    }

    protected abstract fun getLayoutId(): Int?

    protected abstract fun initView()

    protected abstract fun initData()

}