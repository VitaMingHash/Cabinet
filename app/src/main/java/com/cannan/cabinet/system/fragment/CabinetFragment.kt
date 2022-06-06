package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.pool
import com.cannan.cabinet.system.adapter.CabinetFragmentAdapter
import com.cannan.cabinet.system.adapter.CabinetNavigationAdapter
import com.cannan.cabinet.window.EditCabinetPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_cabinet.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class CabinetFragment : BaseFragment(), CabinetNavigationAdapter.OnCabinetSelectedListener {
    var navPageList = arrayListOf<MutableList<Pair<String, String>>>()
    var pagePosition = 0
    var mCabinetData: CabinetData? = null
    override fun getLayoutId(): Int {
        return R.layout.fragment_cabinet
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        cabinet_arrow_pre.isEnabled = false
        cabinet_arrow_next.isEnabled = navPageList.size > 5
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
                    EditCabinetPopupView(it.context)
            )
        }
    }

    override fun initData() {

        (context as BaseActivity).pool {


            mCabinetData = CabinetData().getData()
            var navItemList: MutableList<Pair<String, String>>? = null
            for (cabinet in mCabinetData?.cabinetSet!!.withIndex()) {
                val index = cabinet.index
                if (index % 5 == 0) {
                    navItemList = arrayListOf()
                }
                navItemList?.let {
                    it.add(Pair(index.and(1).toString() + "号柜子", cabinet.value))
                    navPageList.add(it)
                }
            }
            MainLooper.runOnUiThread {
                val navAdpater = CabinetNavigationAdapter(navPageList)
                navAdpater.setOnItemSelectedListener(this)
                cabinet_nav_vp.adapter = navAdpater

            }


        }

    }

    override fun onSelected(deviceCode: String) {
        val cabinetDrawerList = mCabinetData?.cabinetToDrawerListMap?.get(deviceCode)
        if (cabinetDrawerList?.size!! > 0) {
            pool({
                val drugMap = DrugData().getDrugMap()
                recyclerview.adapter = CabinetFragmentAdapter(drugMap, cabinetDrawerList)
            })

        }

    }
}