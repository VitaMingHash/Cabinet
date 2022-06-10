package com.cannan.cabinet

import android.os.Bundle
import android.view.View
import androidx.fragment.app.FragmentActivity
import com.bumptech.glide.Glide
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.lifecycle.EmptyFragment
import com.cannan.lib.lifecycle.LifecycleCallBack
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_main3.*

/**
 * @author Ming
 * 2022/5/5
 *
 */
class TestFragment : BaseFragment() {

    override fun getLayoutId(): Int {
        return R.layout.activity_main3
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
    }

    override fun initData() {
        run()
    }

    fun run() {
        Pool.instance.scheduleMain(1000) {
            activity?.onBackPressed()
        }

        Pool.instance.schedule(this, 3000) {
            LogUtil.e("123123")
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}