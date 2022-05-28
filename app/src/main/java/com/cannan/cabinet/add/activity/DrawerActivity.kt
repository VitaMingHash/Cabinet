package com.cannan.cabinet.add.activity

import androidx.recyclerview.widget.GridLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.DrawerGridAdapter
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.add.bean.PutBean
import com.cannan.cabinet.add.presenter.DrawerPresenter
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import kotlinx.android.synthetic.main.activity_drawer.*
import kotlinx.android.synthetic.main.fragment_drawer_add.*

class DrawerActivity : BaseMVPActivity<DrawerPresenter>() {
    lateinit var putAddBean: PutAddBean


    override fun getLayoutId(): Int {
        return R.layout.activity_drawer
    }

    override fun initView() {

    }

    override fun initData() {

    }




}