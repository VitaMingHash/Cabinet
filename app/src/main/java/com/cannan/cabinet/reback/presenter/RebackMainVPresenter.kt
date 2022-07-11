package com.cannan.cabinet.reback.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/20
 *
 */
class RebackMainVPresenter : BaseVPresenter<RebackMainFragment>() {


    fun getAddBill() {
        pool {
            val addList = Bs.instance.getAddBillDao().getRebackBill(MainActivity.userCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                addList.observe(v as RebackMainFragment){
                    (v as RebackMainFragment).showAddedBill(it, addmap)
                }
            }
        }
    }
}