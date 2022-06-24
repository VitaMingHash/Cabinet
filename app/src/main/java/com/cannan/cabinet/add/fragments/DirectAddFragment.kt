package com.cannan.cabinet.add.fragments

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.add.presenter.DirectAddPresenter
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.bean.DirectBean
import com.cannan.cabinet.pick.fragment.DirectPickFragment
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.TextToSpeechUtil
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.fragment_pick_direct.*
import kotlinx.android.synthetic.main.fragment_start_direct.*
import kotlinx.android.synthetic.main.fragment_start_direct.add_bill
import kotlinx.android.synthetic.main.fragment_start_direct.back
import kotlinx.android.synthetic.main.fragment_start_direct.cabinet_ll
import kotlinx.android.synthetic.main.fragment_start_direct.recyclerview1
import kotlinx.android.synthetic.main.fragment_start_direct.recyclerview2
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/30
 *
 */
class DirectAddFragment() : BaseMVPFragment<DirectAddPresenter>() {
    var bean: UnAddBillAll? = null

    companion object {
        var addBillCode = ""
    }

    lateinit var adapterDrug: StartDirectDrugGridAdapter
    lateinit var adapterCabinet: StartDrugContentListAdapter
    lateinit var adapterDrawer: StartDirectDrawerGridAdapter
    var list = mutableListOf<AddCabinetBean>()
    var emptyNum = 0

    override fun getLayoutId(): Int {
        return R.layout.fragment_start_direct
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.clickSingle {
            activity?.onBackPressed()
        }

        add_bill.clickSingle {
            if (addBillCode != "") {
                p?.complete(bean)
            } else {
                AlertUtil.Builder(activity as MainActivity)
                    .setTitle("提示")
                    .setContent("暂未执行加药操作，是否结束加药")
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
        adapterDrug = StartDirectDrugGridAdapter()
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
            StartDirectDrawerGridAdapter(null, activity as MainActivity) { drawerBean, position ->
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
                var tmp = position + 1;
                TextToSpeechUtil.getsInstance().init(activity);
                TextToSpeechUtil.getsInstance().onInit(0)
                TextToSpeechUtil.getsInstance().speak(tmp.toString() + "号抽屉打开");
            }
        recyclerview2.adapter = adapterDrawer
        p?.getList(addBillCode)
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
    fun Event(addBillBean: AddBillBean) {
        if (addBillCode != addBillBean.addBillCode) {
            addBillCode = addBillBean.addBillCode
            back.visibility = View.GONE
        }
        pool {
            bean = Bs.instance.getAddBillDao().getUnAddedByCodeAll(addBillBean.addBillCode)
            p?.getList(addBillBean.addBillCode)
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        bean = null
        addBillCode = ""
        adapterDrawer.removeFutrue()
    }
}