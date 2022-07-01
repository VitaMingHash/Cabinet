package com.cannan.cabinet.recycle.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.recycle.adapter.RecycleMainFragmentAdapter
import com.cannan.cabinet.recycle.adapter.RecycleMainFragmentAdapter2
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.cabinet.warning.WarningBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.recycler_fragment.*
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/6/13
 *
 */
class RecycleMainFragment : BaseFragment() {
    var startTime = 0L
    lateinit var adapter: RecycleMainFragmentAdapter
    lateinit var adapter2: RecycleMainFragmentAdapter2

    override fun getLayoutId(): Int? {
        return R.layout.recycler_fragment
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.clickSingle {
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        createLog()
        var layoutManager = LinearLayoutManager(activity)
        layoutManager.orientation = LinearLayoutManager.HORIZONTAL
        recyclerview1.layoutManager = layoutManager
        adapter = RecycleMainFragmentAdapter()
        recyclerview1.adapter = adapter

        recyclerview2.layoutManager = GridLayoutManager(activity, 2)
        adapter2 = RecycleMainFragmentAdapter2({
            val deviceCode = it?.deviceCode
            val num = deviceCode?.substring(deviceCode.length - 3, deviceCode.length - 2)?.toInt()
            if (num != null) {
                (activity as MainActivity).openDrawer(num - 1)
            }
        }, {
            val deviceCode = it?.deviceCode
            val num = deviceCode?.substring(deviceCode.length - 3, deviceCode.length - 2)?.toInt()
            if (num != null) {
                (activity as MainActivity).openDrawer(num - 1)
            }
            (activity as MainActivity).clearDrawer()
            pool {
                var list = Bs.instance.getDataDao().getEmptyDrugByDrawerCode(deviceCode.toString())
                list.forEach {
                    it.type = "2"
                }
                Bs.instance.getDataDao().updateList(list)
            }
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
            var codeList = mutableListOf<String>()
            cabinetData.cabinetSet.forEach {
                codeList.add(cabinetData.cabinetCodeToBean[it]?.deviceCode.toString())
            }
            startTask()
        }
    }


    private fun startTask() {
        //开启监听任务
        (activity as MainActivity).getRecycleCount(1) {
            var drawer = adapter2.list[0]
            var bean =
                DataBean(
                    "",
                    adapter.list[adapter.clickPosition],
                    drawer.deviceCode,
                    0,
                    "",
                    "0",
                    1,
                    "",
                    "",
                    "",
                    "",
                    System.currentTimeMillis(),
                    MainActivity.userCode
                )
            Bs.instance.getDataDao().insert(bean)
            val empty = Bs.instance.getArgumentDao().getEmpty()
            val emptyData = Bs.instance.getDataDao().getEmptyDrugByDrawerCode(drawer.deviceCode)
            if (emptyData.isEmpty() || empty == null) {
                return@getRecycleCount
            }
            if (empty.value.toInt() >= emptyData.size) {
                val warningBean =
                    WarnBillBean("", "", WARNING_MOVE, "", 0, System.currentTimeMillis())
                Bs.instance.getWarningDao().insert(warningBean)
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
        if (emptyList.size > 0) {
            MainLooper.runOnUiThread {
                Bs.instance.getDataDao().getEmptyDrugByDrawerCodeLiveData(emptyList[0].deviceCode)
                    .observe(this) {
                        map[emptyList[0].deviceCode] = it
                        adapter2.setData(emptyList, map)
                    }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        (activity as MainActivity).stopTime()
    }


    private fun createLog() {
        pool {
            var logBean = LogBean(
                MainActivity.userBean?.userName.toString(),
                MainActivity.userBean?.codeName.toString(),
                RECYCLEDRUG,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }
}