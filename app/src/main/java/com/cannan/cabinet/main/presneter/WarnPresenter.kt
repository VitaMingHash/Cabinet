package com.cannan.cabinet.main.presneter

import com.cannan.cabinet.add.activity.AddBillActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.KIND
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.WarnActivity
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.BasePresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class WarnPresenter : BasePresenter() {

    fun getWarningNum() {
        Bs.instance.getWarningDao().getAll().observe(v as WarnActivity) {
            (v as WarnActivity).showList(it)
        }
    }


}