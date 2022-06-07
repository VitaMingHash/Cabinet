package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.Constant.Companion.CHILD_SPECIFICATIONS
import com.cannan.cabinet.Constant.Companion.CHILD_SPECIFICATIONS_POSITION
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.system.adapter.DrugFragmentAdapter
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drug.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/18
 *药品管理
 */
class DrugFragment : BasePageFragment() {
    lateinit var adapter: DrugFragmentAdapter
    var parameterData = ParameterData()

    companion object {
        val pagePersonSize = 10
    }


    var drugList: List<DrugBean>? = null

    override fun getLayoutId(): Int {
        return R.layout.fragment_drug
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        super.initView(view, savedInstanceState)
        EventBus.getDefault().register(this)
    }

    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()

    }

    override fun initData() {
        adapter = DrugFragmentAdapter()
        drug_rlv.adapter = adapter
        getData()
    }


    private fun getData() {
        pool {

            drugList = Bs.instance.getDrugDao().getDrugAll().filter {
                it.deleted == 0
            }
            if (drugList?.size!! > 0) {


                mToalSize = drugList!!.size
                mMaxPageNum = (mToalSize / pagePersonSize) + 1
                AppLOG.printMessage("toalSize__" + mToalSize)
                MainLooper.runOnUiThread {
                    mPageNum = 1
                    showPage(mPageNum)
                    initSwitchPage()
                }
                if (CHILD_SPECIFICATIONS.size == 0) {
                    val map = parameterData.getValueToParameterMapIntMap()
                    val kindMap = map[KIND]
                    val unitMap = map[UNIT]
                    AppLOG.printMessage("knidMap__size__" + kindMap?.size)
                    drugList?.forEach {
                        if (kindMap?.size!! > 0 && unitMap?.size!! > 0) {
                            if (!CHILD_SPECIFICATIONS_POSITION.contains(it.drugCode)) {
                                AppLOG.printMessage("spec___add__")
                                val kindValue = kindMap[it.kind]!!.key
                                val unitValue = unitMap[it.unit]!!.key
                                CHILD_SPECIFICATIONS.add(kindValue + " (" + unitValue + ")")
                                CHILD_SPECIFICATIONS_POSITION.add(it.drugCode)
                            }
                        }
                    }
                }
            }
        }
    }

    override fun showPage(pageNum: Int) {
        drugList?.let {
            if (mMaxPageNum >= pageNum) {
                val startIndex = (pageNum - 1) * pagePersonSize
                if (mToalSize > startIndex) {
                    val endIndex = Math.min(pageNum * pagePersonSize, mToalSize);
                    val currentPageItems = it.subList(startIndex, endIndex).toMutableList()
                    adapter.setCurrentPageNum(pageNum)
                    adapter.setData(currentPageItems)
                }

            }
        }


    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateItem(event: UpdateDrugEvent) {
        getData()
    }


}