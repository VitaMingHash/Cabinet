package com.cannan.cabinet.controltask.frequent

import android.util.Log
import android.view.View
import androidx.lifecycle.LifecycleOwner
import com.cannan.cabinet.R
import com.cannan.cabinet.controltask.enduring.EnduringTaskManager
import com.cannan.cabinet.controltask.enduring.FUNCTIONLOCK
import com.cannan.cabinet.pool
import com.cannan.lib.aop.click.ClickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.framework.mvp.BaseMVPActivity
import com.cannan.lib.framework.mvp.BaseMVPresenter
import com.cannan.lib.framework.mvp.IModel
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_control.*

class ControlActivity : BaseActivity() {
    private val testt: View? = View(this)

    override fun getLayoutId(): Int? {
        return R.layout.activity_control
    }

    override fun initView() {
        pool(10000){
            LogUtil.e("1111", "执行任务")
        }
    }

    override fun initData() {
        FrequentTaskManager.initTestTask {
            getXX()
        }


        bind1.setOnClickListener {
            test()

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

    private fun test(){
        var ts = 123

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


    fun reg(t: String) {
        LogUtil.e("1111", t.toString())
    }

}