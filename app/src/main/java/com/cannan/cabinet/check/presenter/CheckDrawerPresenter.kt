package com.cannan.cabinet.check.presenter

import com.cannan.cabinet.pool
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.DrawerFragment
import com.cannan.cabinet.check.bean.CheckBean
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.bean.CheckGridBean
import com.cannan.cabinet.check.fragment.CheckDrawerFragment
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.MainLooper


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class CheckDrawerPresenter : BasePresenter() {


    fun getCabinetList(cabinetName: String, position: Int, drawerBean: CheckDrawerBean) {
        var list = mutableListOf<DrawerFragmentCabinetBean>()
        var bean = DrawerFragmentCabinetBean()
        bean.name = cabinetName
        bean.num = position
        list.add(bean)
        (v as CheckDrawerFragment).showCabinetList(list)
    }

    fun getGridList(drawerBean: CheckBean) {
        pool {
            var gridCodeToBeanMap = mutableMapOf<Int, DataBean>()
            drawerBean.dataList.forEach {
                var dataBean = it.dataBean
                if (dataBean != null) {
                    gridCodeToBeanMap[dataBean.gridCode] = dataBean
                }
            }
            var list = mutableListOf<CheckGridBean>()
            (1..drawerBean.allNum).forEach {
                var gridBean = CheckGridBean()
                gridBean.code = it
                var dataBean = gridCodeToBeanMap[it]
                if (dataBean != null) {
                    gridBean.batch = dataBean.batch
                    gridBean.validity = dataBean.validity
                    gridBean.factory = dataBean.factory
                    gridBean.dataBean = dataBean
                }
                gridBean.result = drawerBean.dataList[it - 1].result
                list.add(gridBean)
            }



            MainLooper.runOnUiThread {
                (v as CheckDrawerFragment).showGridList(list)
            }
        }
    }


//    fun verify() {
//        pool {
//            var list = GridBeanList()
//            (v as CheckDrawerFragment).adapter2.list.forEach {
//                if (it.finish) {
//                    list.list.add(it)
//                }
//            }
//            MainLooper.runOnUiThread {
//
//            }
//        }
//
//    }
}