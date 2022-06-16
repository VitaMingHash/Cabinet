package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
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
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_cabinet.*
import kotlinx.android.synthetic.main.fragment_cabinet.view.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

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
    var currentPageIndex: Int = -1
    var lastPageIndex: Int = -1
    var mLastHolder: RecyclerView.ViewHolder? = null
    var isDelete = false

    override fun getLayoutId(): Int {
        return R.layout.fragment_cabinet
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        EventBus.getDefault().register(this)
        cabinet_arrow_pre.isEnabled = false
        cabinet_arrow_next.clickSingle() {
            pagePosition++
            pagePosition = Math.min(pagePosition, navPageList.size - 1)
            cabinet_nav_vp.currentItem = pagePosition
            AppLOG.printMessage("page Size___" + navPageList.size)
            setPageNext()

        }
        cabinet_arrow_pre.clickSingle {
            pagePosition--
            pagePosition = Math.max(0, pagePosition)
            cabinet_nav_vp.currentItem = pagePosition
            setPagePre()
        }
        cabinet_add_tv.clickSingle {
            PopManager.showEditPop(
                EditCabinetPopupView(cabinet_add_tv.context).apply {
                    if (navPageList.size > 0) {
                        val itemList = navPageList.get(navPageList.size - 1)
                        if (itemList.size > 0) {
                            val lastCabinetBean = itemList.get(itemList.size - 1)
                            cabinetNum = lastCabinetBean.deviceCode + "1"
                        }
                    }

                }
            )
        }
        cabinet_nav_vp.isUserInputEnabled = false
        cabinet_nav_vp.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                pagePosition = position
                updateArrow()
                AppLOG.printMessage("select__Position__" + position + "pagepOS__" + pagePosition)
            }

        })
    }

    private fun setPageNext() {
        if (pagePosition == navPageList.size - 1) {
            cabinet_arrow_next.isEnabled = false
        }
        if (pagePosition > 0) {
            cabinet_arrow_pre.isEnabled = true
        }
    }

    private fun setPagePre() {
        if (pagePosition == 0) {
            cabinet_arrow_pre.isEnabled = false
        }
        if (pagePosition < navPageList.size - 1) {
            cabinet_arrow_next.isEnabled = true
        }
    }

    override fun initData() {
        navPageList.clear()
        (context as BaseActivity).pool {
            mCabinetData = CabinetData().getData()
            mCabinetData?.let {
                var navItemList: MutableList<CabinetBean>? = null
                var index = 0
                val len = mCabinetData!!.cabinetCodeToBean.size
                AppLOG.printMessage("cabinet__len__" + len)
                for ((_, v) in mCabinetData!!.cabinetCodeToBean) {
                    if (index % 4 == 0) {
                        navItemList = arrayListOf()
                    }
                    navItemList?.add(v)
                    index++
                    AppLOG.printMessage("index__" + index)
                    if (index > 0 && (index % 4 == 0 || index == len)) {
                        navItemList?.let {
                            navPageList.add(it)
                        }

                    }
                }
                AppLOG.printMessage("__navsize__" + navPageList.size)
                MainLooper.runOnUiThread {
                    if (mNavAdpater == null) {
                        mNavAdpater = CabinetNavigationAdapter(navPageList)
                        mNavAdpater?.setOnItemSelectedListener(this@CabinetFragment)
                        cabinet_nav_vp.adapter = mNavAdpater
                    } else {
                        mNavAdpater?.let {
                            val lastPageIndex = navPageList.size - 1
                            if (isDelete) {
                                isDelete = false
                                if (it.selectedPagePostion > lastPageIndex) {
                                    it.selectedPagePostion = lastPageIndex
                                    it.selectedItemPostion = 3
                                    cabinet_nav_vp.currentItem = it.selectedPagePostion
                                } else {
                                    it.selectedItemPostion -= 1
                                    if (it.selectedItemPostion < 0) {
                                        it.selectedItemPostion = 0
                                    }
                                }

                            }
                            it.updateItems(navPageList)


                        }
                    }
                    updateArrow()
                    if (navPageList.size <= 0) {
                        recyclerview.adapter = null
                    }
//                    mNavAdpater?.apply {
//                        selectedPagePostion = currentPageIndex
//                        selectedItemPostion = currentItemIndex
//                        isInit = isInitData
//                        setOnItemSelectedListener(this@CabinetFragment)
//                    }


//                    if (currentPageIndex >= 0) {
//                        cabinet_nav_vp.currentItem = currentPageIndex
//                    }
                }
            }


        }

    }

    private fun updateArrow() {
        cabinet_arrow_pre.isEnabled = pagePosition > 0
        cabinet_arrow_next.isEnabled = pagePosition < navPageList.size - 1
    }

    override fun onSelected(deviceCode: String, pageIndex: Int, itemIndex: Int) {
        if (lastPageIndex != pageIndex) {
            mLastHolder?.let {
                val itemContainer = it.itemView as ViewGroup
                for (i in 0 until itemContainer.childCount) {
                    val itemView = itemContainer.getChildAt(i)
                    mNavAdpater?.setItemSelected(false, itemView)
                }

            }
        }
        this.currentPageIndex = pageIndex
        lastPageIndex = pageIndex
        mLastHolder =
            (cabinet_nav_vp.getChildAt(0) as RecyclerView).findViewHolderForAdapterPosition(
                currentPageIndex
            )
        AppLOG.printMessage("select holder___" + mLastHolder)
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateItem(event: UpdateDrawerEvent) {
        mDrawerAdapter.updateItem(event.item)
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateCabinet(event: UpdateCabinetEvent) {
        AppLOG.printMessage("更新柜子——————" + event.isSelected)
        if (event.isSelected) {
            mLastHolder = null
            isDelete = true
//            mNavAdpater?.apply {
//                selectedItemPostion = -1
//            }
//            recyclerview.adapter = null
//            recyclerview.visibility = View.GONE
        }
        initData()

    }


    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }

    override fun onHiddenChanged(hidden: Boolean) {
        if (!hidden) {
            initData()
        }
    }

}