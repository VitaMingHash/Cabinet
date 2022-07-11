package com.cannan.cabinet.main.presneter

import com.cannan.cabinet.Bs
import com.cannan.cabinet.main.WarnActivity
import com.cannan.lib.framework.vp.BaseVPresenter


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class WarnVPresenter : BaseVPresenter<WarnActivity>() {

    fun getWarningNum() {
        Bs.instance.getWarningDao().getAll().observe(v as WarnActivity) {
            (v as WarnActivity).showList(it)
        }
    }


}