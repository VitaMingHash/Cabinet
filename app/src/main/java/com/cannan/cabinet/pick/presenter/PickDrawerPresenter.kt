package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.pool
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.pick.fragment.PickDrawerFragment
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class PickDrawerPresenter : BasePresenter() {


    fun getCabinetList(drawerBean: DrawerBean, cabinetList: MutableList<AddCabinetBean>) {
        var list = mutableListOf<DrawerFragmentCabinetBean>()
        cabinetList.forEach {
            var bean = DrawerFragmentCabinetBean()
            bean.name = it.cabinetName
            if (drawerBean.paramCode == it.cabinetCode) {
                bean.num = drawerBean.drawerName[0].toString().toInt()
            }
            list.add(bean)
        }
        (v as PickDrawerFragment).showCabinetList(list)
    }

    fun getGridList(drawerBean: DrawerBean) {
        pool {
            var gridCodeToBeanMap = mutableMapOf<Int, DataBean>()
            drawerBean.dataList.forEach {
                gridCodeToBeanMap[it.gridCode] = it
            }
            var list = mutableListOf<GridBean>()
            (1..drawerBean.allNum).forEach {
                var gridBean = GridBean()
                gridBean.code = it
                var dataBean = gridCodeToBeanMap[it]
                if (dataBean != null) {
                    gridBean.batch = dataBean.batch
                    gridBean.validity = dataBean.validity
                    gridBean.factory = dataBean.factory
                    gridBean.dataBean = dataBean
                }
                list.add(gridBean)
            }
            MainLooper.runOnUiThread {
                (v as PickDrawerFragment).showGridList(list)
            }
        }
    }


    fun verify() {
        pool {
            var list = GridBeanList()
            (v as PickDrawerFragment).adapter2.list.forEach {
                if (it.put) {
                    list.list.add(it)
                }
            }
            if (list.list.size == 0) {
                MainLooper.runOnUiThread{
                    (v as PickDrawerFragment).activity?.onBackPressed()
                }
                return@pool
            }
            MainLooper.runOnUiThread {
                (v as PickDrawerFragment).startVerfy(list)
            }
        }

    }
}