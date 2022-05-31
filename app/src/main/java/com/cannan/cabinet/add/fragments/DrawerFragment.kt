package com.cannan.cabinet.add.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.activity.DrugMsgActivity
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.presenter.DrawerPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drawer_add.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class DrawerFragment(var drawerBean: DrawerBean, var unAddBillBean: UnAddBillBean?, var cabinetList: MutableList<CabinetBean>) : BaseMVPFragment<DrawerPresenter>() {
    lateinit var adapter: DrawerFragmentCabinetListAdapter
    lateinit var adapter2: DrawerGridAdapter
    var needAddNum = 0
    var gridList = arrayListOf<Boolean>()

    override fun getLayoutId(): Int {
        return R.layout.fragment_drawer_add
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        if (unAddBillBean != null) {
            needAddNum = unAddBillBean?.num!! - unAddBillBean?.addedNum!!
        }
        need_add_num.text = needAddNum.toString()
        all.text = drawerBean.allNum.toString()
        empty.text = drawerBean.emptyNum.toString()

        inputTV.setOnClickListener {
            startActivityForResult(Intent(activity, DrugMsgActivity::class.java), 1)
        }

        name.text = drawerBean.drugName
        kind.text = "${drawerBean.kindName}(${drawerBean.unitName})"
    }


    override fun initData() {
        val manager = LinearLayoutManager(activity)
        getGridStatus()
        manager.orientation = LinearLayoutManager.HORIZONTAL
        recycler.layoutManager = manager
        adapter = DrawerFragmentCabinetListAdapter()
        recycler.adapter = adapter
        p?.getCabinetList(drawerBean, cabinetList)

        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = DrawerGridAdapter()
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)
    }


    fun showCabinetList(list: MutableList<DrawerFragmentCabinetBean>) {
        adapter.setData(list)
    }

    fun showGridList(list: MutableList<GridBean>) {
        adapter2.setData(list)
    }

    fun getGridStatus() {
        poolAt(0, 1000) {
            (activity as MainActivity).getGridStatus {
                if (adapter2.list.size == 0) {
                    return@getGridStatus
                }
                if (gridList.size > 0 && it.size > 0 && (gridList.toString() == it.toString())) {
                    return@getGridStatus
                }
                gridList = it

                var addNum = 0
                adapter2.list.forEach {
                    if (it.put || it.finish) {
                        addNum++
                    }
                }
                if (unAddBillBean != null && addNum >= needAddNum) {
                    return@getGridStatus
                }

                it.forEachIndexed { index, b ->
                    if (b) {
                        if (index > 41) {
                            val bean = adapter2.list[index - 42]
                            if (!bean.put && !bean.finish && bean.batch == "" && bean.validity == "" && bean.factory == "") {
                                bean.put = true
                            }
                        }
                    } else {
                        if (index > 41) {
                            val bean = adapter2.list[index - 42]
                            if (bean.put && !bean.finish && bean.batch != "" && bean.validity != "" && bean.factory != "") {
                                bean.batch = ""
                                bean.validity = ""
                                bean.factory = ""
                                bean.put = false
                            }
                        }
                    }
                }
                MainLooper.runOnUiThread {
                    adapter2.notifyDataSetChanged()
                }
            }
            (activity as MainActivity).getDrawerStatus {
                if (!ActivityStackManager.instance.containActivity(VerifyActivity::class.java)) {
                    if (it[1]) {
                        p?.verify()
                    }
                }
            }
        }
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1) {
            if (resultCode == 1) {
                val batch = data?.getStringExtra("batch")
                val validity = data?.getStringExtra("validity")
                val factory = data?.getStringExtra("factory")
                adapter2.list.forEach {
                    if (it.put || it.clicked) {
                        it.batch = batch.toString()
                        it.validity = validity.toString()
                        it.factory = factory.toString()
                        it.put = false
                        it.finish = true
                    }
                }
                adapter2.notifyDataSetChanged()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        var num = 0
        adapter2?.list.forEach {
            if (it.finish) {
                num++
            }
        }
        added_num.text = num.toString()
    }

    fun startVerfy(list: GridBeanList) {
        val intent = Intent(activity, VerifyActivity::class.java)
        intent.putExtra(DATA, list)
        intent.putExtra(DATA2, drawerBean)
        intent.putExtra(DATA3, unAddBillBean)
        startActivity(intent)
    }
}
