package com.cannan.cabinet.inventory

import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.lib.clickSingle
import com.cannan.lib.fa
import com.cannan.lib.framework.BaseActivity
import kotlinx.android.synthetic.main.activity_inventory.*

class InventoryActivity : BaseActivity() {

    override fun getLayoutId(): Int {
        return R.layout.activity_inventory
    }

    override fun initView() {
        btn.clickSingle {
            pool {
                inventory()
            }
        }
    }

    override fun initData() {

    }

    /**
     * 开始盘点
     */
    private fun inventory() {
//        var drawerSet = mutableSetOf<String>()
//        var cabinetCodeList = mutableListOf<String>()
//        var drawerCodeToBeanMap = mutableMapOf<String, CabinetBean>()
//        var cabinetList = Bs.instance.getCabinetDao().getCabinetToDrawer()
//
//        cabinetList.forEach {
//            cabinetCodeList.add(it.cabinetBean.deviceCode)
//            it.drawerList.forEach {
//                drawerSet.add(it.deviceCode)
//                drawerCodeToBeanMap[it.deviceCode] = it
//            }
//        }
//
//        var drawerToDataMap = mutableMapOf<String, MutableList<DataBean>>()
//        var dataList = Bs.instance.getDataDao().getDataByDrawerList(drawerSet.toList())
//        dataList.toMutableList().fa(
//                {
//                    drawerToDataMap[it.drawerCode] != null
//                }, {
//            drawerToDataMap[it.drawerCode]?.add(it)
//        }, {
//            var list = mutableListOf<DataBean>()
//            list.add(it)
//            drawerToDataMap[it.drawerCode] = list
//        })
//
//        /**
//         * 开始遍历抽屉所有格子
//         */
//        drawerSet.forEach { drawerCode ->
//            val drawerBean = drawerCodeToBeanMap[drawerCode]
//            val grids = (drawerBean?.width!!) * (drawerBean?.height!!)
//            val dataList = drawerToDataMap[drawerCode]
//            var gridToData = mutableMapOf<String, DataBean>()
//            dataList?.forEach {
//                gridToData[it.gridCode] = it
//            }
//            (1..grids).forEach {
//                //通过光点设备判断是否有药  data为空数据没有值
//                val data = gridToData[it.toString()]
//
//            }
//        }

    }
}