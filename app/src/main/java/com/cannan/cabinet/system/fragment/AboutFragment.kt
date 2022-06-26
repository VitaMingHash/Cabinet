package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.cannan.cabinet.*
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.fragment_about.*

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

        Bs.instance.getArgumentDao().getFactory().observe(this) {
            it.forEach {
                if (it.key == COMPANAY) {
                    about_version_company_tv.text = it.value
                }
                if (it.key == AFTER_SALE_CALL) {
                    about_version_aftersafe_tv.text = it.value
                }
            }
        }
    }

    override fun initData() {

    }
}