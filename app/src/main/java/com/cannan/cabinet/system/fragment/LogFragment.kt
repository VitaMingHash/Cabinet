package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.BaseAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.system.adapter.LogFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_parameter.*

class LogFragment : BasePageFragment() {
    lateinit var mRecyclerView: RecyclerView
    var mLogAdapter: LogFragmentAdapter? = null
    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        val nav_view: View = view.findViewById(R.id.log_nav_container)
        nav_view.visibility = View.VISIBLE
        mRecyclerView = view.findViewById(R.id.params_rlv)
    }


    override fun showPage(pageNum: Int) {

    }

    override fun initData() {
        pool {
            val list = Bs.instance.getLogDao().getAllLog()

            MainLooper.runOnUiThread {
                mRecyclerView.addItemDecoration(LineItemDecoration())
                if (mLogAdapter == null) {
                    mLogAdapter = LogFragmentAdapter(list)
                    mRecyclerView.adapter = mLogAdapter
                } else {
                    mLogAdapter!!.updateItems(list)
                }


            }


        }


    }
}