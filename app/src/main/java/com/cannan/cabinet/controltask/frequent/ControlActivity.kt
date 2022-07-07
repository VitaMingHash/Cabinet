package com.cannan.cabinet.controltask.frequent

import android.util.Log
import com.cannan.cabinet.R
import com.cannan.cabinet.controltask.enduring.EnduringTaskManager
import com.cannan.cabinet.controltask.enduring.FUNCTIONLOCK
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.framework.BaseVPActivity
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_control.*

class ControlActivity : BaseMVPActivity<TestVPresenter>() {

    override fun getLayoutId(): Int? {
        return R.layout.activity_control
    }

    override fun initView() {
    }

    override fun initData() {
        FrequentTaskManager.initTestTask {
            getXX()
        }


        bind1.setOnClickListener {
            val t = p?.test()
            LogUtil.e("1111", t.toString())
//            LogUtil.e("点击")
//            EnduringTaskManager.startTask(FUNCTIONLOCK, 5000) {
//                LogUtil.e("1111")
//            }


//            FrequentTaskManager.bind(it.hashCode(), object : OnBind<TestBean> {
//                override fun bind(t: TestBean) {
//                    Log.e("0000", t.string)
//                }
//            })
        }

        bind2.setOnClickListener {
            LogUtil.e("修改")
            EnduringTaskManager.startTask(FUNCTIONLOCK, 500, 1000) {
                LogUtil.e("1111")
            }
        }
    }


    /**
     * 模拟get
     */
    private fun getXX() {
        getResult()
    }


    /**
     * 模拟geted
     */
    private fun getResult() {
        var res = "RESULT"
        Log.e("", "--------")
        FrequentTaskManager.send(res)
    }

}