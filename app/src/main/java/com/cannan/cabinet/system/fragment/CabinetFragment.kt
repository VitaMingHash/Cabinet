package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateCabinetEvent
import com.cannan.cabinet.event.UpdateDrawerEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.system.adapter.CabinetFragmentAdapter
import com.cannan.cabinet.system.adapter.CabinetNavigationAdapter
import com.cannan.cabinet.window.EditCabinetPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_cabinet.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

/**
 * @author Ming
 * 2022/5/18
 *
 */
class CabinetFragment : BaseFragment(), CabinetNavigationAdapter.OnCabinetSelectedListener {
    var navPageList = arrayListOf<MutableList<CabinetBean>>()
    var pagePosition = 0
    var mCabinetData: CabinetData? = null
    var mNavAdpater: CabinetNavigationAdapter? = null
    lateinit var mDrawerAdapter: CabinetFragmentAdapter
    override fun getLayoutId(): Int {
        return R.layout.fragment_cabinet
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        EventBus.getDefault().register(this)
        cabinet_arrow_pre.isEnabled = false
        cabinet_arrow_next.setOnClickListener {
            pagePosition++
            cabinet_nav_vp.currentItem = pagePosition
            if (pagePosition == navPageList.size - 1) {
                it.isEnabled = false
            }
        }
        cabinet_arrow_pre.setOnClickListener {


            pagePosition--
            cabinet_nav_vp.currentItem = pagePosition
            if (pagePosition == 0) {
                it.isEnabled = false
            }

        }
        cabinet_add_tv.setOnClickListener {
            PopManager.showEditPop(
                    EditCabinetPopupView(it.context).apply {
                        cabinetSize = mCabinetData?.cabinetCodeToBean?.size ?: 0
                    }
            )
        }
    }

    override fun initData() {

        (context as BaseActivity).pool {


            mCabinetData = CabinetData().getData()
            mCabinetData?.let {
                var navItemList: MutableList<CabinetBean>? = null
                var index = 0


                for ((_, v) in mCabinetData!!.cabinetCodeToBean) {
                    if (index % 5 == 0) {
                        navItemList = arrayListOf()
                    }
                    navItemList?.let {
                        it.add(v)
                        navPageList.add(it)
                    }
                    index++
                }
                MainLooper.runOnUiThread {
                    if (mNavAdpater == null) {
                        cabinet_arrow_next.isEnabled = navPageList.size > 5
                        mNavAdpater = CabinetNavigationAdapter(navPageList)
                        mNavAdpater!!.setOnItemSelectedListener(this)
                        cabinet_nav_vp.adapter = mNavAdpater
                    } else {
                        mNavAdpater!!.updateItems(navPageList)
                    }

                }
            }


        }

    }

    override fun onSelected(deviceCode: String) {

        AppLOG.printMessage("drawer size___" + mCabinetData?.cabinetToDrawerListMap?.size)
        if (mCabinetData?.cabinetToDrawerListMap?.size!! > 0) {
            val cabinetDrawerList = mCabinetData?.cabinetToDrawerListMap?.get(deviceCode)
            if (cabinetDrawerList != null && cabinetDrawerList.size > 0) {
                pool {
                    val drugMap = DrugData().getDrugMap()
                    MainLooper.runOnUiThread {
                        recyclerview.visibility = View.VISIBLE
                        mDrawerAdapter = CabinetFragmentAdapter(drugMap, cabinetDrawerList)
                        recyclerview.adapter = mDrawerAdapter
                    }

                }


            } else {
                recyclerview.visibility = View.GONE
            }
        } else {
            recyclerview.visibility = View.GONE
        }

    }

    @Subscribe
    fun updateItem(event: UpdateDrawerEvent) {
        mDrawerAdapter.updateItem(event.item)
    }

    @Subscribe
    fun updateCabinet(event: UpdateCabinetEvent) {
        initData()

    }


    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }
}