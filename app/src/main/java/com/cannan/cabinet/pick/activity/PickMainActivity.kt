package com.cannan.cabinet.pick.activity

import android.content.Intent
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddActivity
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddBillMainAdapter
import com.cannan.cabinet.add.adapter.AddBillRecordListAdapter
import com.cannan.cabinet.add.adapter.PickBillMainAdapter
import com.cannan.cabinet.add.adapter.PickBillRecordListAdapter
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.add.bean.CreateAddBillBean
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.pick.presenter.PickMainPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.view.multisteList.BaseMultisteBean
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import kotlinx.android.synthetic.main.activity_pick_main.*


class PickMainActivity : BaseMVPActivity<PickMainPresenter>() {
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