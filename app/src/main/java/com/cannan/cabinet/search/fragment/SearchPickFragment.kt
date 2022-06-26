package com.cannan.cabinet.search.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.activity.PickBillRecordDetailActivity
import com.cannan.cabinet.pick.adapter.PickFragmentMainRecordListAdapter
import com.cannan.cabinet.pick.fragment.PickMainFragment
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnPickBillAll
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_search_pick_main.*
import java.text.SimpleDateFormat

/**
 * @author Ming
 * 2022/6/20
 *
 */
class SearchPickFragment : BaseFragment() {
    lateinit var adapter: PickFragmentMainRecordListAdapter
    var startTime = ""
    var endTime = ""

    override fun getLayoutId(): Int {
        return R.layout.fragment_search_pick_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        startTime = arguments?.getString("startTime").toString()
        endTime = arguments?.getString("endTime").toString()
        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter = PickFragmentMainRecordListAdapter {
            var intent = Intent(activity, PickBillRecordDetailActivity::class.java)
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
                val addList = Bs.instance.getPickBillDao().getPickBillLiveCreate(MainActivity.userCode,start,end)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this) {
                        showPickedBill(it, addmap)
                    }
                }
            }else{
                val addList = Bs.instance.getPickBillDao().getPickBillLive(MainActivity.userCode)
                val addmap = DrugData().getDrugMap()
                MainLooper.runOnUiThread {
                    addList.observe(this) {
                        showPickedBill(it, addmap)
                    }
                }
            }

        }
    }

    fun showPickedBill(list: List<UnPickBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            pick_record_empty.visibility = View.VISIBLE
            pick_record_unempty.visibility = View.GONE
            title.visibility = View.GONE
        } else {
            pick_record_empty.visibility = View.GONE
            pick_record_unempty.visibility = View.VISIBLE
            title.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList(), map)
    }
}