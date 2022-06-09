package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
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
        pool {
            initDrugs()
            initParamConfig()
        }
    }

    private fun initDrugs() {
        mToalSize = Bs.instance.getDrugDao().getDrugCount()
        if (mToalSize > 0) {
            mMaxPageNum = getMaxPage(DRUG_PER_PAGE_COUNT)
            mPageNum = 1
            showPage(mPageNum)
            initSwitchPage()
        }
    }

    private fun initParamConfig() {
        if (CHILD_SPECIFICATIONS.size == 0) {
            val map = parameterData.getValueToParameterMapIntMap()
            val kindMap = map[KIND]
            val unitMap = map[UNIT]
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


    override fun showPage(pageNum: Int) {
        if (mMaxPageNum >= pageNum) {
            pool {
                val drugList = Bs.instance.getDrugDao().getAllDrugByPage(pageNum)
                MainLooper.runOnUiThread {
                    adapter.setData(drugList.toMutableList())

                }
            }


        }


    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateItem(event: UpdateDrugEvent) {
        if (event.drug != null) {
            adapter.notifyNewItem(event.drug)
        } else {
            adapter.notifyDataSetChanged()
        }
    }


}