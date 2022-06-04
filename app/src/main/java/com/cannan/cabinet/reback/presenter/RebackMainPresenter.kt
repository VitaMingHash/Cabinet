package com.cannan.cabinet.reback.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class RebackMainPresenter : BasePresenter() {


    fun getAddBill() {
        pool {
            val addList = Bs.instance.getAddBillDao().getRebackBill(MainActivity.personCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                addList.observe(v as RebackMainFragment){
                    (v as RebackMainFragment).showAddedBill(it, addmap)
                }
            }
        }
    }
}