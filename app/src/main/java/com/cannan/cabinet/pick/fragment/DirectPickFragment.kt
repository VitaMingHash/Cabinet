package com.cannan.cabinet.pick.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.fragments.DirectAddFragment
import com.cannan.cabinet.add.presenter.DirectAddPresenter
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.adapter.PickDirectDrawerGridAdapter
import com.cannan.cabinet.pick.adapter.PickDirectDrugGridAdapter
import com.cannan.cabinet.pick.bean.DirectBean
import com.cannan.cabinet.pick.presenter.DirectPickPresenter
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.fragment_pick_direct.*
import kotlinx.android.synthetic.main.fragment_pick_direct.add_bill
import kotlinx.android.synthetic.main.fragment_pick_direct.back
import kotlinx.android.synthetic.main.fragment_pick_direct.cabinet_ll
import kotlinx.android.synthetic.main.fragment_pick_direct.recyclerview1
import kotlinx.android.synthetic.main.fragment_pick_direct.recyclerview2
import kotlinx.android.synthetic.main.fragment_start_direct.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/30
 *
 */
class DirectPickFragment() : BaseMVPFragment<DirectPickPresenter>() {
    var bean: UnPickBillAll? = null

    companion object {
        var pickBillCode = ""
    }

    lateinit var adapterDrug: PickDirectDrugGridAdapter
    lateinit var adapterCabinet: StartDrugContentListAdapter
    lateinit var adapterDrawer: PickDirectDrawerGridAdapter
    var list = mutableListOf<AddCabinetBean>()
    var emptyNum = 0

    override fun getLayoutId(): Int {
        return R.layout.fragment_pick_direct
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.clickSingle {
            activity?.onBackPressed()
        }

        add_bill.clickSingle {
            if (pickBillCode != "") {
                p?.complete(bean)
            } else {
                AlertUtil.Builder(activity as MainActivity)
                    .setTitle("提示")
                    .setContent("暂未执行取药操作，是否结束取药")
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
            }
        }
    }

    override fun initData() {
        EventBus.getDefault().register(this)
        recyclerview1.layoutManager = GridLayoutManager(activity, 2)
        adapterDrug = PickDirectDrugGridAdapter()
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
            PickDirectDrawerGridAdapter(null, activity as MainActivity) { drawerBean, position ->
                (activity as MainActivity).showFragment(
                    PickDrawerFragment(
                        bean,
                        position,
                        drawerBean,
                        null,
                        list,
                        false
                    )
                )

            }
        recyclerview2.adapter = adapterDrawer
        p?.getList(pickBillCode)
    }

    fun showDrugList(
        list: List<DirectBean>,
        map: MutableMap<String, DrugBean>,
        parMap: MutableMap<String, MutableMap<Int, ParameterBean>>
    ) {
        if (list.isEmpty()) {
            return
        }
        adapterDrug.setData(list.toMutableList(), map, parMap)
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


    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event(pickBillBean: PickBillBean) {
        if (pickBillCode != pickBillBean.pickBillCode) {
            pickBillCode = pickBillBean.pickBillCode
            back.visibility = View.GONE
        }
        pool {
            bean = Bs.instance.getPickBillDao().getUnPickedByCodeAll(pickBillBean.pickBillCode)
            p?.getList(pickBillBean.pickBillCode)
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        bean = null
        pickBillCode = ""
        adapterDrawer.removeFutrue()
    }
}