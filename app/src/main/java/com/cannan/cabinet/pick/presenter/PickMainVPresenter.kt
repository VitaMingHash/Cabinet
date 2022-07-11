package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.activity.PickMainActivity
import com.cannan.cabinet.pick.fragment.PickMainFragment
import com.cannan.cabinet.pool
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/16
 *
 */
class PickMainVPresenter : BaseVPresenter<PickMainActivity>() {

    fun getAddBill() {
        pool {
            val list = Bs.instance.getPickBillDao().getUnPickBillLive(MainActivity.userCode)
            val map = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                list.observe(v as PickMainFragment){
                    (v as PickMainFragment).showPickBillList(it, map)
                }
            }

            val addList = Bs.instance.getPickBillDao().getPickBillLive(MainActivity.userCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                addList.observe(v as PickMainFragment){
                    (v as PickMainFragment).showPickedBill(it, addmap)
                }
            }
        }
    }
}