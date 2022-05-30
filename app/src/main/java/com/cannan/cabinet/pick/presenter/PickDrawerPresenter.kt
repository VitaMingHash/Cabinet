package com.cannan.cabinet.pick.presenter

import android.app.AlertDialog
import android.content.Intent
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.DrawerActivity
import com.cannan.cabinet.add.activity.PutDetailActivity
import com.cannan.cabinet.add.adapter.PutMsgAdapter
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.DrawerFragment
import com.cannan.cabinet.pick.fragment.PickDrawerFragment
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.PutMsgBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.px
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.alert.ToastUtil


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class PickDrawerPresenter : BasePresenter() {


    fun getCabinetList(drawerBean: DrawerBean, cabinetList: MutableList<CabinetBean>) {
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
            MainLooper.runOnUiThread {
                (v as PickDrawerFragment).startVerfy(list)
            }
        }

    }
}