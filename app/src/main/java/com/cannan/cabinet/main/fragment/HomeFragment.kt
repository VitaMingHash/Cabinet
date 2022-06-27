package com.cannan.cabinet.main.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.fragments.AddMainFragment
import com.cannan.cabinet.check.fragment.CheckMainFragment
import com.cannan.cabinet.login.fragment.MainFragment
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.fragment.PickMainFragment
import com.cannan.cabinet.reback.fragment.RebackMainFragment
import com.cannan.cabinet.recycle.fragment.RecycleMainFragment
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.search.fragment.SearchMainFragment
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.home_fragment.*

/**
 * @author Ming
 * 2022/5/24
 *
 */
class HomeFragment : BaseFragment() {
    var isVisibles = true

    override fun getLayoutId(): Int {
        return R.layout.home_fragment
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        var activity = activity as MainActivity
//        add.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(AddMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }
//
//        pick.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(PickMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }
//
//        reback.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(RebackMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }
//
//        check.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(CheckMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }
//
//        back.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(RecycleMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }
//
//        search.clickSingle {
//            activity.showFragment(MainFragment {
//                activity.openCabinet()
//                activity.showFragment(SearchMainFragment())
//                activity.startTime()
//                activity.openCabinetLight()
//            })
//        }

        add.clickSingle {
            activity.openCabinet()
            activity.showFragment(AddMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }

        pick.clickSingle {
            activity.openCabinet()
            activity.showFragment(PickMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }

        reback.clickSingle {
            activity.openCabinet()
            activity.showFragment(RebackMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }

        check.clickSingle {
            activity.openCabinet()
            activity.showFragment(CheckMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }

        back.clickSingle {
            activity.openCabinet()
            activity.showFragment(RecycleMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }

        search.clickSingle {
            //activity.openCabinet()
            activity.showFragment(SearchMainFragment())
            activity.startTime()
            activity.openCabinetLight(true)
        }


//        warning.clickSingle {
//            var intent = Intent(activity, WarnActivity::class.java)
//            startActivity(intent)
//        }
    }


    override fun onResume() {
        super.onResume()
        LogUtil.e("1231231")
    }


    override fun initData() {
        (activity as MainActivity).loginSuccess()
    }



}