package com.cannan.cabinet.search.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.reback.activity.RebackBillRecordDetailActivity
import com.cannan.cabinet.reback.adapter.RebackFragmentMainRecordListAdapter
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_search_back_main.*
import java.text.SimpleDateFormat

/**
 * @author Ming
 * 2022/6/20
 *
 */
class SearchBackFragment :BaseFragment() {
    lateinit var adapter: RebackFragmentMainRecordListAdapter
    var startTime = ""
    var endTime = ""

    override fun getLayoutId(): Int {
        return R.layout.fragment_search_back_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        startTime = arguments?.getString("startTime").toString()
        endTime = arguments?.getString("endTime").toString()
        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter = RebackFragmentMainRecordListAdapter {
            var intent = Intent(activity, RebackBillRecordDetailActivity::class.java)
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
            if(startTime!="" && endTime!=""){
                val formatter: SimpleDateFormat = SimpleDateFormat("yyyy-MM-dd")
                var start = formatter.parse(startTime).time
                var end = formatter.parse(endTime).time
                val addList = Bs.instance.getAddBillDao().getRebackBillByCreate(MainActivity.userCode,start,end)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this){
                        showAddedBill(it, addmap)
                    }
                }
            }else{
                val addList = Bs.instance.getAddBillDao().getRebackBill(MainActivity.userCode)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this){
                        showAddedBill(it, addmap)
                    }
                }
            }

        }
    }

    fun showAddedBill(list: List<UnAddBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            reback_record_empty.visibility = View.VISIBLE
            reback_record_unempty.visibility = View.GONE
            title.visibility = View.GONE
        } else {
            reback_record_empty.visibility = View.GONE
            reback_record_unempty.visibility = View.VISIBLE
            title.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList(), map)
    }
}