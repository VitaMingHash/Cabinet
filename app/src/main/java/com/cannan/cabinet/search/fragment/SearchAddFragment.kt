package com.cannan.cabinet.search.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddFragmentMainRecordListAdapter
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_search_add_main.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * @author Ming
 * 2022/6/20
 *
 */
class SearchAddFragment(var startTime: String,var  endTime: String) : BaseFragment() {
    lateinit var adapter: AddFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_search_add_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        LogUtil.e("1111", startTime)
        LogUtil.e("1111", endTime)
        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter = AddFragmentMainRecordListAdapter {
            var intent = Intent(activity, AddBillRecordDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_record_add.adapter = adapter
    }

    override fun initData() {
        getAddBill()
    }

    fun getAddBill() {
        pool {
            if (startTime != "" && endTime != "") {
                val formatter: SimpleDateFormat = SimpleDateFormat("yyyy-MM-dd")
                var start = formatter.parse(startTime).time
                var end = formatter.parse(endTime).time
                val addList = Bs.instance.getAddBillDao()
                    .getAddBillByCreate(MainActivity.userCode, start, end)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this) {
                        showAddedBill(it, addmap)
                    }
                }
            } else {
                val addList = Bs.instance.getAddBillDao().getAddBill(MainActivity.userCode)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this) {
                        showAddedBill(it, addmap)
                    }
                }
            }
        }
    }

    fun showAddedBill(list: List<UnAddBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            add_record_empty.visibility = View.VISIBLE
            add_record_unempty.visibility = View.GONE
            title.visibility = View.GONE
        } else {
            add_record_empty.visibility = View.GONE
            add_record_unempty.visibility = View.VISIBLE
            title.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList(), map)
    }
}