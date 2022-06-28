package com.cannan.cabinet.pick.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.fragments.DirectAddFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.adapter.StartPickDrawerGridAdapter
import com.cannan.cabinet.pick.adapter.StartPickDrugContentListAdapter
import com.cannan.cabinet.pick.adapter.StartPickDrugGridAdapter
import com.cannan.cabinet.pick.presenter.StartPickPresenter
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_start_direct.*
import kotlinx.android.synthetic.main.fragment_start_pick.*
import kotlinx.android.synthetic.main.fragment_start_pick.add_bill
import kotlinx.android.synthetic.main.fragment_start_pick.back
import kotlinx.android.synthetic.main.fragment_start_pick.cabinet_ll
import kotlinx.android.synthetic.main.fragment_start_pick.recyclerview1
import kotlinx.android.synthetic.main.fragment_start_pick.recyclerview2
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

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

        back.clickSingle {
            adapterDrug.list.forEach {
                if (it.pickedNum > 0) {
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

        add_bill.clickSingle {
            adapterDrug.list.fc({
                it.pickedNum > 0
            }, {
                p?.complete(bean)
            }, {
                AlertUtil.Builder(activity as MainActivity)
                    .setTitle("提示")
                    .setContent("请在取药后执行完成取药操作")
                    .setCenter("确认")
                    .setCenterClickListener {
                        it.dismiss()
                    }
                    .build()
                    .show()
            })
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
        adapterDrawer =
            StartPickDrawerGridAdapter(bean, activity as MainActivity, { drawerBean, position ->
                var unAdd: UnPickBillBean? = null
                bean?.detailList?.forEach {
                    if (it.clicked) {
                        unAdd = it
                    }
                }

                (activity as MainActivity).showFragment(
                    PickDrawerFragment(
                        bean,
                        position,
                        drawerBean,
                        unAdd,
                        list,
                        true
                    )
                )
            }, {
                (activity as MainActivity).openDrawer(it)
                (activity as MainActivity).clearDrawer()
                Pool.instance.schedule {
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

    fun showDrugList(
        bean: UnPickBillAll,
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

//
//    @Subscribe(threadMode = ThreadMode.MAIN)
//    fun Event(pickBillBean: PickBillBean) {
//        pool {
//            var bean = Bs.instance.getPickBillDao().getUnPickedByCode(pickBillBean.pickBillCode)
//            this.bean = bean
//            LogUtil.e("取出数据", bean.toString())
//            p?.getList(bean?.billBean!!.pickBillCode)
//        }
//
//    }

    override fun onDestroy() {
        super.onDestroy()
        adapterDrawer.removeFutrue()
    }

    override fun onResume() {
        super.onResume()
        if (bean == null) {
            p?.getList("")
        } else {
            p?.getList(bean?.billBean!!.pickBillCode)
        }
    }
}