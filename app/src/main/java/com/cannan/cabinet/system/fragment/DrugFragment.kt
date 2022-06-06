package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.system.adapter.DrugFragmentAdapter
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drug.*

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


    override fun initData() {
        drug_rlv.layoutManager = LinearLayoutManager(activity)
        adapter = DrugFragmentAdapter()
        drug_rlv.adapter = adapter
        getData()
    }


    private fun getData() {
        pool {
            drugList = Bs.instance.getDrugDao().getDrugAll()


            if (drugList?.size!! > 0) {

                mToalSize = drugList!!.size
                mMaxPageNum = (mToalSize / pagePersonSize)

                MainLooper.runOnUiThread {
                    mPageNum = 1
                    showPage(mPageNum)
                    initSwitchPage()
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
                    adapter
                    adapter.setData(currentPageItems)
                }

            }
        }


    }


}