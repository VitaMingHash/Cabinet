package com.cannan.cabinet.pick.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.adapter.StartPickDrawerGridAdapter
import com.cannan.cabinet.pick.adapter.StartPickDrugContentListAdapter
import com.cannan.cabinet.pick.adapter.StartPickDrugGridAdapter
import com.cannan.cabinet.pick.presenter.StartPickPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import kotlinx.android.synthetic.main.fragment_start_pick.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class StartPickFragment(var bean: UnPickBillAll?) : BaseMVPFragment<StartPickPresenter>() {
    lateinit var adapterDrug: StartPickDrugGridAdapter
    lateinit var adapterCabinet: StartPickDrugContentListAdapter
    lateinit var adapterDrawer: StartPickDrawerGridAdapter
    var list = mutableListOf<AddCabinetBean>()
    var emptyNum = 0

    override fun getLayoutId(): Int {
        return R.layout.fragment_start_pick
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        code.text = bean?.billBean?.pickBillCode

        back.setOnClickListener {
            activity?.onBackPressed()
        }

        add_bill.clickSingle {
            if(adapterDrug.list.isEmpty()){
                AlertUtil.Builder(activity as MainActivity)
                    .setTitle("提示")
                    .setContent("暂未执行退药操作，是否结束退药")
                    .setLeft("是")
                    .setRight("否")
                    .setLeftClickListener {
                        it.dismiss()
                        activity?.onBackPressed()
                    }
                    .setRightClickListener {
                        it.dismiss()
                    }
                    .build()
                    .show()
                return@clickSingle
            }
            p?.complete(bean)
        }
    }

    override fun initData() {
        recyclerview1.layoutManager = GridLayoutManager(activity, 2)
        adapterDrug = StartPickDrugGridAdapter {
            var list = p?.refreshList(it, adapterCabinet.list)
            adapterDrawer.setData(emptyNum, list?.get(0)!!.drawerList)
        }
        recyclerview1.adapter = adapterDrug

        var layoutManager = LinearLayoutManager(activity)
        layoutManager.orientation = LinearLayoutManager.HORIZONTAL
        cabinet_ll.layoutManager = layoutManager
        adapterCabinet = StartPickDrugContentListAdapter {
            adapterDrawer.setData(emptyNum, list[it].drawerList)
        }
        cabinet_ll.adapter = adapterCabinet

        recyclerview2.layoutManager = GridLayoutManager(activity, 2)
        adapterDrawer = StartPickDrawerGridAdapter(bean, activity as MainActivity) { drawerBean, position ->
            var unAdd: UnPickBillBean? = null
            bean?.detailList?.forEach {
                if (it.clicked) {
                    unAdd = it
                }
            }

            (activity as MainActivity).showFragment(PickDrawerFragment(position, drawerBean, unAdd, list))
        }

        recyclerview2.adapter = adapterDrawer
    }

    override fun onResume() {
        super.onResume()
        if (bean == null) {
            p?.getList("")
        } else {
            p?.getList(bean?.billBean!!.pickBillCode)
        }
    }

    fun showDrugList(bean: UnPickBillAll, map: MutableMap<String, DrugBean>, parMap: MutableMap<String, MutableMap<Int, ParameterBean>>) {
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