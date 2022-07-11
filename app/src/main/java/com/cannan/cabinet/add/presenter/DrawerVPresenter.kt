package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.add.activity.DrawerActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.DrawerFragment
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class DrawerVPresenter : BaseVPresenter<DrawerActivity>() {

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
                }
                list.add(gridBean)
            }
            MainLooper.runOnUiThread {
                (v as DrawerFragment).showGridList(list)
            }
        }
    }


    fun verify() {
        pool {
            var list = GridBeanList()
            (v as DrawerFragment).adapter2.list.forEach {
                if (it.finish) {
                    list.list.add(it)
                }
            }
            if (list.list.size == 0) {
                return@pool
            }
            MainLooper.runOnUiThread {
                (v as DrawerFragment).startVerfy(list)
            }
        }

    }
}