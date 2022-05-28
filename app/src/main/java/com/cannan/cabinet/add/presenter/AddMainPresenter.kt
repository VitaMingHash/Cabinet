package com.cannan.cabinet.add.presenter

import android.app.AlertDialog
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMainPresenter : BasePresenter() {

    fun addBill() {
        pool {
            var drugList = Bs.instance.getDrugDao().getDrugAll()
            drugList.forEach {
                LogUtil.e("11111", it)
            }

            var addBillBean = AddBillBean(TimeUtil.getCurrentTime(), MainActivity.personCode, MainActivity.personName, MainActivity.personCode, 0, 0, 0, 1, 0)
            Bs.instance.getAddBillDao().insert(addBillBean)

            var unList = mutableListOf<UnAddBillBean>()
            drugList.forEach {
                var unBillBean = UnAddBillBean(addBillBean.addBillCode, MainActivity.personCode, it.drugCode, it.name, it.kind, it.unit, 2, 0)
                unList.add(unBillBean)
            }
            Bs.instance.getUnAddBillDao().insert(unList)

        }
    }

    fun getAddBill() {
        pool {
            var list = Bs.instance.getAddBillDao().getUnAddedBill(MainActivity.personCode)
            var map = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                list.observe(v as AddMainFragment){
                    LogUtil.e("获取")
                    (v as AddMainFragment).showAddBillList(it, map)
                }
            }
        }
    }
}