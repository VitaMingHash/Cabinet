package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.add.activity.AddBillActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.KIND
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class AddBillVPresenter : BaseVPresenter<AddBillActivity>() {

    fun getDrugList() {
        pool {
            var drawList = Bs.instance.getCabinetDao().getAll()
            var list = Bs.instance.getDrugDao().getDrugAll()
            var parameter = ParameterData()
            var map = parameter.getValueToParameterMapIntMap()
            var drugList = mutableListOf<AddBillListBean>()
            list.forEach {
                var bean = AddBillListBean()
                bean.drugCode = it.drugCode
                bean.kind = it.kind
                bean.kindName = map?.get(KIND)?.get(it.kind)!!.key
                bean.name = it.name
                bean.unit = it.unit
                bean.unitName = map?.get(UNIT)?.get(it.unit)!!.key
                var isok = drawList.stream().anyMatch { drawit -> drawit.drugCode == it.drugCode }
                if (isok) {
                    drugList.add(bean)
                }
            }
            MainLooper.runOnUiThread {
                v?.showList(drugList)
            }
        }
    }

    /**
     * 添加药单
     */
    fun addBill(list: MutableList<AddBillListBean>) {
        if (list.size == 0) {
            return
        }
        pool {
            var addBillBean = AddBillBean(
                TimeUtil.getCurrentTime(),
                MainActivity.userCode,
                MainActivity.userName,
                MainActivity.userCode,
                System.currentTimeMillis(),
                0,
                System.currentTimeMillis(),
                1,
                0
            )
            Bs.instance.getAddBillDao().insert(addBillBean)

            var unaddList = mutableListOf<UnAddBillBean>()
            list.forEach {
                if (it.clicked) {
                    var bean = UnAddBillBean(
                        addBillBean.addBillCode,
                        MainActivity.userCode,
                        it.drugCode,
                        it.name,
                        it.kind,
                        it.unit,
                        it.num,
                        0
                    )
                    unaddList.add(bean)
                }
            }
            Bs.instance.getUnAddBillDao().insert(unaddList)
        }
        MainLooper.runOnUiThread {
            v?.finish()
        }
    }


}