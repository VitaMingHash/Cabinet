package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.system.adapter.CabinetNavigationAdapter
import com.cannan.cabinet.window.EditCabinetPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseFragment
import kotlinx.android.synthetic.main.fragment_cabinet.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class CabinetFragment : BaseFragment() {
    var navPageList = arrayListOf<MutableList<String>>()
    var pagePosition = 0
    override fun getLayoutId(): Int {
        return R.layout.fragment_cabinet
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        var navItemList: MutableList<String>? = null
        for (i in 0..12) {
            if (i % 5 == 0) {
                navItemList = arrayListOf()
            }
            navItemList?.let {
                it.add(i.and(1).toString() + "号柜子")
                navPageList.add(it)
            }
        }
        cabinet_nav_vp.adapter = CabinetNavigationAdapter(navPageList)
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

    }
}