package com.cannan.cabinet.pick.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.fragment.PickMainFragment
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/16
 *
 */
class PickMainPresenter : BasePresenter() {

    fun getAddBill() {
        pool {
            val list = Bs.instance.getPickBillDao().getUnPickBillLive(MainActivity.personCode)
            val map = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                list.observe(v as PickMainFragment){
                    (v as PickMainFragment).showPickBillList(it, map)
                }
            }

            val addList = Bs.instance.getPickBillDao().getPickBillLive(MainActivity.personCode)
            val addmap = DrugData().getDrugMap()
            MainLooper.runOnUiThread {
                addList.observe(v as PickMainFragment){
                    (v as PickMainFragment).showPickedBill(it, addmap)
                }
            }
        }
    }
}