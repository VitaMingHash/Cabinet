package com.cannan.cabinet.login.fragment

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import com.cannan.cabinet.LOGIN
import com.cannan.cabinet.LOGINTYPE
import com.cannan.cabinet.R
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.poolMain
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseFragment
import com.tencent.mmkv.MMKV
import kotlinx.android.synthetic.main.login_fragment_main.*

/**
 * @author Ming
 * 2022/5/19
 *
 */
class MainFragment(var loginSuccess: (UserBean?) -> Unit) : BaseFragment() {
    private var clickMap = mutableMapOf<Int, Boolean>()

    init {
        clickMap[0] = false
        clickMap[1] = false
        clickMap[2] = false
    }


    override fun getLayoutId(): Int {
        return R.layout.login_fragment_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        if (MainActivity.userBean != null) {
            (activity as MainActivity).hintSystemIcon()
        } else {
            (activity as MainActivity).showSystemIcon()
        }
        val mmkv = MMKV.defaultMMKV()
        var i = mmkv?.decodeInt(LOGINTYPE)
        if (i != null) {
            val list = mutableListOf<Int>(0, 1, 2)
            list.remove(i)
            list.forEach {
                getClickNum(it)
            }
        }
        pwd_rl.clickSingle {
            getClickNum(0)
        }
        finger_rl.clickSingle {
            getClickNum(1)
        }
        face_rl.clickSingle {
            getClickNum(2)
        }
        login_rl.clickSingle {
            var logSet = mutableSetOf<Int>()
            clickMap.forEach {
                if (it.value) {
                    logSet.add(it.key)
                }
            }
            var i = 0
            clickMap.forEach {
                if (!it.value) {
                    i = it.key
                    return@forEach
                }
            }
            mmkv?.encode(LOGINTYPE, i)
            (activity as MainActivity).startCommonLoading()
            poolMain(100) {
                (activity as MainActivity).showFragment(
                    LoginFragment(
                        LOGIN,
                        this@MainFragment,
                        logSet.toList().toMutableList(),
                        loginSuccess
                    )
                )
            }
        }
    }

    override fun initData() {

    }


    private fun getClickNum(position: Int) {
        if (!clickMap[position]!!) {
            var num = 0
            clickMap.forEach {
                if (it.value) {
                    num++
                }
            }
            if (num >= 2) {
                return
            }
            clickMap[position] = true
        } else {
            clickMap[position] = false
        }

        var num = 0
        clickMap.forEach {
            when (it.key) {
                0 -> {
                    if (it.value) {
                        num++
                        pwd_rl.background = ContextCompat.getDrawable(
                            activity as Context,
                            R.drawable.item_radius_4_blue
                        )
                    } else {
                        pwd_rl.background = null
                    }
                }
                1 -> {
                    if (it.value) {
                        num++
                        finger_rl.background = ContextCompat.getDrawable(
                            activity as Context,
                            R.drawable.item_radius_4_blue
                        )
                    } else {
                        finger_rl.background = null
                    }
                }
                2 -> {
                    if (it.value) {
                        num++
                        face_rl.background = ContextCompat.getDrawable(
                            activity as Context,
                            R.drawable.item_radius_4_blue
                        )
                    } else {
                        face_rl.background = null
                    }
                }
            }
        }
        if (num == 2) {
            if (MainActivity.userBean != null){
                login_rl.background = ContextCompat.getDrawable(activity as Context, R.mipmap.second_login_btn)
                login_rl.isClickable = true
            }else{
                login_rl.background = ContextCompat.getDrawable(activity as Context, R.mipmap.login_btn)
                login_rl.isClickable = true
            }
        } else {
            if (MainActivity.userBean != null){
                login_rl.background =
                    ContextCompat.getDrawable(activity as Context, R.mipmap.second_main_login_btn)
                login_rl.isClickable = false
            }else{
                login_rl.background =
                    ContextCompat.getDrawable(activity as Context, R.mipmap.main_login_btn)
                login_rl.isClickable = false
            }
        }

    }


}