package com.cannan.cabinet.add.fragments

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.add.presenter.AddMenuVPresenter
import com.cannan.lib.framework.vp.BaseVPFragment

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMenuFragment(var addBillCode: String) : BaseVPFragment<AddMenuVPresenter>() {
    override fun getLayoutId(): Int {
        return R.layout.fragment_add_menu
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {

    }

    override fun initData() {
        p?.getBillDetail(addBillCode)



    }
}