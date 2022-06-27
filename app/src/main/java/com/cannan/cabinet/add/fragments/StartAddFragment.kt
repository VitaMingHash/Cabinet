package com.cannan.cabinet.add.fragments

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.StartDrawerGridAdapter
import com.cannan.cabinet.add.adapter.StartDrugContentListAdapter
import com.cannan.cabinet.add.adapter.StartDrugGridAdapter
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.presenter.StartAddPresenter
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_start_add.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class StartAddFragment(var bean: UnAddBillAll?) : BaseMVPFragment<StartAddPresenter>() {
    lateinit var adapterDrug: StartDrugGridAdapter
    lateinit var adapterCabinet: StartDrugContentListAdapter
    lateinit var adapterDrawer: StartDrawerGridAdapter
    var list = mutableListOf<AddCabinetBean>()
    var emptyNum = 0

    override fun getLayoutId(): Int {
        return R.layout.fragment_start_add
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        code.text = bean?.billBean?.addBillCode

        add_bill.clickSingle {
            adapterDrug.list.fc({
                it.addedNum > 0
            }, {
                p?.complete(bean)
            }, {
                AlertUtil.Builder(activity as MainActivity)
                    .setTitle("提示")
                    .setContent("请在加药后执行完成加药操作")
                    .setCenter("确认")
                    .setCenterClickListener {
                        it.dismiss()
                    }
                    .build()
                    .show()
            })
        }

        back.clickSingle {
            adapterDrug.list.forEach {
                if (it.addedNum > 0) {
                    AlertUtil.Builder(activity as MainActivity)
                        .setTitle("提示")
                        .setContent("是否完成加药")
                        .setLeft("否")
                        .setRight("是")
                        .setLeftClickListener {
                            it.dismiss()
                            activity?.onBackPressed()
                        }
                        .setRightClickListener {
                            it.dismiss()
                            p?.complete(bean)
                        }
                        .build()
                        .show()

                    return@clickSingle
                }
            }
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        recyclerview1.layoutManager = GridLayoutManager(activity, 2)
        adapterDrug = StartDrugGridAdapter {
            var list = p?.refreshList(it, adapterCabinet.list)
            adapterDrawer.setData(emptyNum, list?.get(0)!!.drawerList)
        }
        recyclerview1.adapter = adapterDrug

        var layoutManager = LinearLayoutManager(activity)
        layoutManager.orientation = LinearLayoutManager.HORIZONTAL
        cabinet_ll.layoutManager = layoutManager
        adapterCabinet = StartDrugContentListAdapter {
            adapterDrawer.setData(emptyNum, list[it].drawerList)
        }
        cabinet_ll.adapter = adapterCabinet

        recyclerview2.layoutManager = GridLayoutManager(activity, 2)
        adapterDrawer =
            StartDrawerGridAdapter(bean, activity as MainActivity, { drawerBean, position ->
                var unAdd: UnAddBillBean? = null
                bean?.detailList?.forEach {
                    if (it.clicked) {
                        unAdd = it
                    }
                }

                (activity as MainActivity).showFragment(
                    DrawerFragment(
                        bean,
                        position,
                        drawerBean,
                        unAdd,
                        list
                    )
                )
            }, {
                (activity as MainActivity).openDrawer(it)
                (activity as MainActivity).clearDrawer()
                pool {
                    var list =
                        Bs.instance.getDataDao()
                            .getEmptyDrugByDrawerCode(adapterDrawer.list[it].drawerCode)
                    list.forEach {
                        it.type = "2"
                    }
                    Bs.instance.getDataDao().updateList(list)
                    MainLooper.runOnUiThread {
                        adapterDrawer.emptyNum = 0
                        adapterDrawer.setData(0, adapterDrawer.list)
                    }
                }
            })

        recyclerview2.adapter = adapterDrawer
    }

    override fun onResume() {
        super.onResume()
        if (bean == null) {
            p?.getList("")
        } else {
            p?.getList(bean?.billBean!!.addBillCode)
        }
    }

    fun showDrugList(
        bean: UnAddBillAll,
        map: MutableMap<String, DrugBean>,
        parMap: MutableMap<String, MutableMap<Int, ParameterBean>>
    ) {
        if (bean.detailList.isEmpty()) {
            return
        }
        bean.detailList[0].clicked = true
        this.bean = bean
        adapterDrug.setData(bean.detailList.toMutableList(), map, parMap)
    }

    fun showCabinet(emptyNum: Int, list: MutableList<AddCabinetBean>) {
        this.emptyNum = emptyNum
        if (list.isEmpty()) {
            return
        }
        this.list = list
        adapterCabinet.setData(list)
        adapterDrawer.setData(emptyNum, list[0].drawerList)
    }

    override fun onDestroy() {
        super.onDestroy()
        adapterDrawer.removeFutrue()
    }
}