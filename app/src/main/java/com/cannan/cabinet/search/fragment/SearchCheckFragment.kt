package com.cannan.cabinet.search.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.check.adapter.CheckFragmentMainRecordListAdapter
import com.cannan.cabinet.check.fragment.CheckMainFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.CheckDrugBean
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_search_check_main.*

/**
 * @author Ming
 * 2022/6/20
 *
 */
class SearchCheckFragment : BaseFragment() {
    lateinit var adapter: CheckFragmentMainRecordListAdapter


    override fun getLayoutId(): Int {
        return R.layout.fragment_search_check_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter = CheckFragmentMainRecordListAdapter {
        }
        recycler_record_add.adapter = adapter
    }

    override fun initData() {
        Bs.instance.getCheckDrugDao().getCheckedBill(MainActivity.userCode).observe(this) {
            showCheckedList(it)
        }
    }

    private fun showCheckedList(list: List<CheckDrugBean>) {
        if (list.isEmpty()) {
            check_record_empty.visibility = View.VISIBLE
            title.visibility = View.GONE
            check_record_unempty.visibility = View.GONE
        } else {
            check_record_empty.visibility = View.GONE
            title.visibility = View.VISIBLE
            check_record_unempty.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList())
    }

}