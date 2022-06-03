package com.cannan.cabinet.login.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.fragment.PickMainFragment
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.lib.framework.BaseFragment
import kotlinx.android.synthetic.main.home_fragment.*

/**
 * @author Ming
 * 2022/5/24
 *
 */
class HomeFragment : BaseFragment() {
    override fun getLayoutId(): Int {
        return R.layout.home_fragment
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        add.setOnClickListener {
            (activity as MainActivity).showFragment(AddMainFragment())
        }
        pick.setOnClickListener {
            (activity as MainActivity).showFragment(PickMainFragment())
        }
        reback.setOnClickListener {
            (activity as MainActivity).showFragment(RebackMainFragment())
        }
    }

    override fun initData() {
        (activity as MainActivity).loginSuccess()
    }
}