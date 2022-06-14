package com.cannan.cabinet.recycle.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddBillDetailActivity
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddFragmentMainListAdapter
import com.cannan.cabinet.add.adapter.AddFragmentMainRecordListAdapter
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.recycle.adapter.RecycleMainFragmentAdapter
import com.cannan.cabinet.recycle.adapter.RecycleMainFragmentAdapter2
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.recycler_fragment.*

/**
 * @author Ming
 * 2022/6/13
 *
 */
class RecycleMainFragment : BaseFragment() {
    lateinit var adapter: RecycleMainFragmentAdapter
    lateinit var adapter2: RecycleMainFragmentAdapter2


    override fun getLayoutId(): Int? {
        return R.layout.recycler_fragment
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.setOnClickListener {
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        var layoutManager = LinearLayoutManager(activity)
        layoutManager.orientation = LinearLayoutManager.HORIZONTAL
        recyclerview1.layoutManager = layoutManager
        adapter = RecycleMainFragmentAdapter()
        recyclerview1.adapter = adapter

        recyclerview2.layoutManager = GridLayoutManager(activity, 2)
        adapter2 = RecycleMainFragmentAdapter2({
            val deviceCode = it?.deviceCode
            val num = deviceCode?.substring(deviceCode.length - 2, deviceCode.length - 1) as Int
            (activity as MainActivity).openDrawer(num)
        }, {
            val deviceCode = it?.deviceCode
            val num = deviceCode?.substring(deviceCode.length - 2, deviceCode.length - 1) as Int
            (activity as MainActivity).openDrawer(num)
        })
        recyclerview2.adapter = adapter2
        getDrawerList()
    }

    private fun getDrawerList() {
        pool {
            var cabinetData = CabinetData().getData()
            showDrawerList(cabinetData.cabinetToDrawerListMap[cabinetData.cabinetSet.toMutableList()[0]])
            MainLooper.runOnUiThread {
                adapter.setData(cabinetData.cabinetSet.toMutableList(), cabinetData)
            }
        }
    }

    private fun showDrawerList(list: MutableList<CabinetBean>?) {
        var emptyList = mutableListOf<CabinetBean>()
        list?.forEach {
            if (it.type == 4) {
                emptyList.add(it)
            }
        }
        var map = mutableMapOf<String, List<DataBean>>()
        emptyList.forEach {
            val dataList = Bs.instance.getDataDao().getEmptyDrugByDrawerCode(it.deviceCode)
            map[it.deviceCode] = dataList
        }
        adapter2.setData(emptyList, map)
    }

    override fun onDestroy() {
        super.onDestroy()
        (activity as MainActivity).stopTime()
    }
}