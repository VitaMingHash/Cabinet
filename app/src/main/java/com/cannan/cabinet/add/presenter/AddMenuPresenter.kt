package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMenuPresenter : BasePresenter() {

    fun getBillDetail(addBillCode: String) {
        pool {
            var unAddBillList = Bs.instance.getUnAddBillDao().getAddBillCode(addBillCode)
            LogUtil.e("000", unAddBillList)

            var addDetailList = Bs.instance.getAddDetailDao().getDetailByCode(addBillCode)
            LogUtil.e("111", addDetailList)
        }
    }
}