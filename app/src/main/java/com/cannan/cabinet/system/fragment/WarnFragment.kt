package com.cannan.cabinet.system.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.WarnEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.room.dao.WarningDao
import com.cannan.cabinet.system.adapter.WarnFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import kotlinx.android.synthetic.main.fragment_parameter.*
import kotlinx.android.synthetic.main.layout_system_warn_nav.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

class WarnFragment : BasePageFragment() {
    private lateinit var mWarnAdapter: WarnFragmentAdapter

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
    }


    override fun initData() {
        (context as BaseActivity).pool {
            val items = Bs.instance.getWarningDao().getAlls()
            mWarnAdapter = WarnFragmentAdapter(items)
            params_rlv.addItemDecoration(LineItemDecoration())
            params_rlv.adapter = mWarnAdapter
        }


    }

    @SuppressLint("NotifyDataSetChanged")
    @Subscribe
    fun updateWarnItems(event: WarnEvent) {
        mWarnAdapter.notifyDataSetChanged()
    }


}