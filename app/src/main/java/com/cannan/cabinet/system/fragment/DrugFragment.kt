package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.*
import com.cannan.cabinet.Constant.Companion.CONTAIN_SPECS
import com.cannan.cabinet.Constant.Companion.CONTAIN_SPECS_MAP
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateDrugData
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.event.UpdateDrugSpec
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

        initDrugs(null)

    }

    @Subscribe
    fun initDrugs(event: UpdateDrugData?) {
        pool {
            mToalSize = Bs.instance.getDrugDao().getDrugCount()
            if (mToalSize > 0) {
                mMaxPageNum = getMaxPage(DRUG_PER_PAGE_COUNT)
                if (isInit) {
                    isInit = false
                    mPageNum = 1
                }
                MainLooper.runOnUiThread({
                    showPage(mPageNum)
                    initSwitchPage()
                })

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
//            adapter.notifyDataSetChanged()
            initDrugs(null)
        }
    }

    override fun onHiddenChanged(hidden: Boolean) {
        AppLOG.printMessage("onHidenchange___" + hidden)
        if (!hidden) {
            initDrugs(null)
        }

    }


}