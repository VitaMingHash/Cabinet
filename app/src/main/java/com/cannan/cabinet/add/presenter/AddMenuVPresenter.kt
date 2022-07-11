package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.add.fragments.AddMenuFragment
import com.cannan.cabinet.pool
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMenuVPresenter : BaseVPresenter<AddMenuFragment>() {

    fun getBillDetail(addBillCode: String) {
        pool {
            var unAddBillList = Bs.instance.getUnAddBillDao().getAddBillCode(addBillCode)
            LogUtil.e("000", unAddBillList)

            var addDetailList = Bs.instance.getAddDetailDao().getDetailByCode(addBillCode)
            LogUtil.e("111", addDetailList)
        }
    }
}