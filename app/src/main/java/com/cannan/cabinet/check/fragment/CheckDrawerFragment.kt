package com.cannan.cabinet.check.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.activity.DrugMsgActivity
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.presenter.DrawerPresenter
import com.cannan.cabinet.check.activity.CheckVerifyActivity
import com.cannan.cabinet.check.activity.ERR
import com.cannan.cabinet.check.activity.HAS
import com.cannan.cabinet.check.activity.WITHOUT
import com.cannan.cabinet.check.adapter.CheckDrawerGridAdapter
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.bean.CheckGridBean
import com.cannan.cabinet.check.presenter.CheckDrawerPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drawer_check.*
import java.lang.StringBuilder

/**
 * @author Ming
 * 2022/5/20
 *
 */
class CheckDrawerFragment(
    var cabinetName: String,
    var position: Int,
    var drawerBean: CheckDrawerBean
) : BaseMVPFragment<CheckDrawerPresenter>() {
    lateinit var adapter: DrawerFragmentCabinetListAdapter
    lateinit var adapter2: CheckDrawerGridAdapter
    var gridList = arrayListOf<Boolean>()
    var lock = true

    override fun getLayoutId(): Int {
        return R.layout.fragment_drawer_check
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        all.text = drawerBean.allNum.toString()
        err.text = drawerBean.errdatamap?.size.toString()
    }


    override fun initData() {
        val manager = LinearLayoutManager(activity)
//        getGridStatus()
        manager.orientation = LinearLayoutManager.HORIZONTAL
        recycler.layoutManager = manager
        adapter = DrawerFragmentCabinetListAdapter()
        recycler.adapter = adapter
        p?.getCabinetList(cabinetName, position, drawerBean)

        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = CheckDrawerGridAdapter() { position, result ->
            var intent = Intent(activity, CheckVerifyActivity::class.java)
            intent.putExtra(DATA, position)
            intent.putExtra(DATA2, result)
            requestDataLauncher.launch(intent)
        }
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)
    }


    private val requestDataLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == CHECK_CODE) {
                val data: Int? = result.data?.getIntExtra(DATA, 0)
                val data2: Int? = result.data?.getIntExtra(DATA2, 0)
                if (data == WITHOUT && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 3
                    adapter2.notifyDataSetChanged()
                } else if (data == HAS && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 4
                    adapter2.list[data2].batch = result.data?.getStringExtra(DATA3).toString()
                    adapter2.list[data2].validity = result.data?.getStringExtra(DATA4).toString()
                    adapter2.list[data2].factory = result.data?.getStringExtra(DATA5).toString()
                    adapter2.notifyDataSetChanged()
                } else if (data == ERR && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 5
                    adapter2.notifyDataSetChanged()
                }
            }
        }

    fun showCabinetList(list: MutableList<DrawerFragmentCabinetBean>) {
        adapter.setData(list)
    }

    fun showGridList(list: MutableList<CheckGridBean>) {
        adapter2.setData(list)
    }

//    fun getGridStatus() {
//        poolAt(0, 1000) {
//            (activity as MainActivity).getGridStatus(position + 1) {
//                var butten = StringBuilder()
//                it.forEachIndexed { index, b ->
//                    if (!b) {
//                        butten.append(index.toString() + ",")
//                    }
//                }
//
//                var calculateList: MutableList<Boolean>
//                if (drawerBean.width == 2 && drawerBean.height == 9) {
//                    calculateList = CabinetConversion(CabinetConversion.Type.A).calculate(it)
//                } else {
//                    calculateList = it
//                }
//
//                if (adapter2.list.size == 0) {
//                    return@getGridStatus
//                }
//                if (gridList.size > 0 && calculateList.size > 0 && (gridList.toString() == calculateList.toString())) {
//                    return@getGridStatus
//                }
//                gridList = calculateList
//
//                var addNum = 0
//                adapter2.list.forEach {
//                    if (it.put || it.finish) {
//                        addNum++
//                    }
//                }
//
//
//                var list = adapter2.list
//                calculateList.forEachIndexed { index, b ->
//                    if (index <= list.size) {
//                        val bean = list[index]
//                        if (!bean.put && !bean.finish && bean.batch != "" && bean.validity != "" && bean.factory != "") {
//
//                        } else if (bean.finish && !b) {
//                            bean.batch = ""
//                            bean.validity = ""
//                            bean.factory = ""
//                            bean.put = false
//                            bean.finish = false
//                        } else if (bean.put && !b) {
//                            bean.batch = ""
//                            bean.validity = ""
//                            bean.factory = ""
//                            bean.put = false
//                            bean.finish = false
//                        } else {
//                            bean.put = b
//                        }
//                    }
//                    MainLooper.runOnUiThread {
//                        adapter2.setData(list)
//                    }
//                }
//            }
//
//
//            (activity as MainActivity).getDrawerStatus {
//                if (!ActivityStackManager.instance.containActivity(VerifyActivity::class.java)) {
//                    if (it[position] && !lock) {
//                        p?.verify()
//                    }
//                }
//                lock = it[position]
//            }
//        }
//    }
//
//
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        if (requestCode == 1) {
//            if (resultCode == 1) {
//                val batch = data?.getStringExtra("batch")
//                val validity = data?.getStringExtra("validity")
//                val factory = data?.getStringExtra("factory")
//                adapter2.list.forEach {
//                    if (it.put || it.clicked) {
//                        it.batch = batch.toString()
//                        it.validity = validity.toString()
//                        it.factory = factory.toString()
//                        it.put = false
//                        it.finish = true
//                    }
//                }
//                adapter2.notifyDataSetChanged()
//            }
//        }
//    }
//
//    override fun onResume() {
//        super.onResume()
//        var num = 0
//        adapter2?.list.forEach {
//            if (it.finish) {
//                num++
//            }
//        }
//    }

}
