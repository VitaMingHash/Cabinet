package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.USER_LOG_PAGE_COUNT
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.WarnEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.system.adapter.WarnFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_parameter.*
import kotlinx.android.synthetic.main.layout_system_warn_nav.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

class WarnFragment : BasePageFragment() {
    private var mWarnAdapter: WarnFragmentAdapter? = null

    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        EventBus.getDefault().register(this)
        warn_nav_container.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }

    override fun showPage(pageNum: Int) {
        if (mMaxPageNum >= pageNum) {
            pool {
                val currentPageUsers = Bs.instance.getWarningDao().getAllWarnByPage(pageNum)
                MainLooper.runOnUiThread {
                    if (mWarnAdapter == null) {
                        params_rlv.addItemDecoration(LineItemDecoration())
                        mWarnAdapter = WarnFragmentAdapter(currentPageUsers.toMutableList())
                        params_rlv.adapter = mWarnAdapter
                    } else {
                        mWarnAdapter?.updateItems(currentPageUsers.toMutableList())
                    }
                }
            }

        }


    }

    override fun initData() {
        pool {
            mToalSize = Bs.instance.getWarningDao().getWarnCount()
            if (mToalSize > 0) {
                mMaxPageNum = getMaxPage(USER_LOG_PAGE_COUNT)
                AppLOG.printMessage("toalSzie__" + mToalSize + "__maxPageNum__" + mMaxPageNum)
                MainLooper.runOnUiThread {
                    if (isInit) {
                        isInit = false
                        mPageNum = 1
                    }
                    showPage(mPageNum)
                    initSwitchPage()
                }

            }


        }
    }

//    override fun initData() {
//        (context as BaseActivity).pool {
//            val items = Bs.instance.getWarningDao().getAlls()
//            mWarnAdapter = WarnFragmentAdapter(items)
//            params_rlv.addItemDecoration(LineItemDecoration())
//            params_rlv.adapter = mWarnAdapter
//        }
//
//
//    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateWarnItems(event: WarnEvent) {
        mWarnAdapter?.notifyDataSetChanged()
    }


}