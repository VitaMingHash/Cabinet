package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment

class AboutFragment : BaseFragment() {
    override fun getLayoutId(): Int {

        return R.layout.fragment_about
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        val callTv = view.findViewById<TextView>(R.id.about_version_aftersafe)
        val componayTv = view.findViewById<TextView>(R.id.about_version_company)
        (context as BaseActivity).pool {
            val dao = Bs.instance.getArgumentDao()
        }


    }

    override fun initData() {

    }
}