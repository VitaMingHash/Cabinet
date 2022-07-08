package com.cannan.cabinet.add.activity

import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.add.presenter.DrawerVPresenter
import com.cannan.lib.framework.vp.BaseVPActivity

class DrawerActivity : BaseVPActivity<DrawerVPresenter>() {
    lateinit var putAddBean: PutAddBean


    override fun getLayoutId(): Int {
        return R.layout.activity_drawer
    }

    override fun initView() {

    }

    override fun initData() {

    }




}