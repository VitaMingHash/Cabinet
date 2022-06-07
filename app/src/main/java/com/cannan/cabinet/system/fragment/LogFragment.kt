package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.BaseAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.system.adapter.LogFragmentAdapter
import com.cannan.lib.framework.BaseFragment

class LogFragment : BasePageFragment() {
    lateinit var mRecyclerView: RecyclerView
    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        val nav_view: View = view.findViewById(R.id.log_nav_container)
        nav_view.visibility = View.VISIBLE
        mRecyclerView = view.findViewById(R.id.params_rlv)
    }

    fun updateItems() {
//        mRecyclerView.adapter = LogFragmentAdapter()

    }


    override fun showPage(pageNum: Int) {

    }

    override fun initData() {
    }
}