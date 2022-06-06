package com.cannan.cabinet.system.fragment

import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.system.adapter.DrugFragmentAdapter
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
            val map = parameterData.getValueToParameterMapIntMap()
            val kindMap = map[KIND]
            val unitMap = map[UNIT]
            var index = 0
            drugList = Bs.instance.getDrugDao().getDrugAll().filter {
                val isDelete = it.isDeleted == 0
                if (!isDelete && kindMap?.size!! > 0 && unitMap?.size!! > 0) {
                    val kindValue = kindMap[it.kind]!!.key
                    val unitValue = unitMap[it.unit]!!.key
                    CHILD_SPECIFICATIONS.add(kindValue + " (" + unitValue + ")")
                    CHILD_SPECIFICATIONS_POSITION.add(it.drugCode)

                }
                isDelete
            }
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