package com.cannan.cabinet.add.fragments

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.add.presenter.AddMenuPresenter
import com.cannan.lib.framework.BaseMVPFragment

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMenuFragment(var addBillCode: String) : BaseMVPFragment<AddMenuPresenter>() {
    override fun getLayoutId(): Int {
        return R.layout.fragment_add_menu
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {

    }

    override fun initData() {
        p?.getBillDetail(addBillCode)



    }
}