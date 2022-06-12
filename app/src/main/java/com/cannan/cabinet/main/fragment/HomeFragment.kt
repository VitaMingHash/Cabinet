package com.cannan.cabinet.main.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.check.fragment.CheckMainFragment
import com.cannan.cabinet.login.fragment.MainFragment
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.WarnActivity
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
        var activity = activity as MainActivity
        add.clickSingle {
//            activity.showFragment(MainFragment {
            activity.showFragment(AddMainFragment())
            activity.startTime()
//            })
        }

        pick.clickSingle {
//            activity.showFragment(MainFragment {
            activity.showFragment(PickMainFragment())
            activity.startTime()
//            })
        }

        reback.clickSingle {
//            activity.showFragment(MainFragment {
            activity.showFragment(RebackMainFragment())
            activity.startTime()
//            })
        }

        check.clickSingle {
//            activity.showFragment(MainFragment {
            activity.showFragment(CheckMainFragment())
            activity.startTime()
//            })
        }

        warning.clickSingle {
            var intent = Intent(activity, WarnActivity::class.java)
            startActivity(intent)
        }
    }

    override fun initData() {
        (activity as MainActivity).loginSuccess()

        Bs.instance.getWarningDao().getAll().observe(this) {
            var num = 0
            it.forEach {
                if (it.status == 0) {
                    num++
                }
            }
            warning_num.text = num.toString()
        }
    }
}