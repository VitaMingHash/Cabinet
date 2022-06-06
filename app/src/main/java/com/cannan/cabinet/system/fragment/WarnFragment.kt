package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.system.adapter.WarnFragmentAdapter
import com.cannan.lib.framework.BaseFragment
import kotlinx.android.synthetic.main.fragment_parameter.*
import kotlinx.android.synthetic.main.layout_system_warn_nav.*

class WarnFragment : BasePageFragment() {
    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        warn_nav_container.visibility = View.VISIBLE
    }

    override fun showPage(pageNum: Int) {
    }

    fun updateListData() {
        params_rlv.adapter=WarnFragmentAdapter()


    }

    override fun initData() {
    }
}