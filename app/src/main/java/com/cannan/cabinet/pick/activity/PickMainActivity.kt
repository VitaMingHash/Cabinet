package com.cannan.cabinet.pick.activity

import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.PickBillMainAdapter
import com.cannan.cabinet.add.adapter.PickBillRecordListAdapter
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.pick.presenter.PickMainVPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.vp.BaseVPActivity


class PickMainActivity : BaseVPActivity<PickMainVPresenter>() {
    var adapter: PickBillMainAdapter? = null
    var adapter2: PickBillRecordListAdapter? = null
    var position = 0


    override fun getLayoutId(): Int {
        return R.layout.activity_pick_main
    }

    override fun initView() {

    }

    override fun initData() {

    }

    fun showList(list: MutableList<PickBillMainBean<UnPickBillBean>>) {
    }

    fun showRecordList(list: MutableList<PickBillAll>) {
    }


    override fun onRestart() {
        super.onRestart()
    }

}