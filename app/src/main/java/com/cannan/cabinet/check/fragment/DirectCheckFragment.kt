package com.cannan.cabinet.check.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.check.adapter.CheckDirectDrawerGridAdapter
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.presenter.DirectCheckPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_check_direct.*
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/30
 *
 */
class DirectCheckFragment(var cabinetName: String, var cabinetBean: CabinetBean) :
    BaseMVPFragment<DirectCheckPresenter>() {
    var bean: UnAddBillAll? = null
    lateinit var adapterDrawer: CheckDirectDrawerGridAdapter
    var errnum = 0
    var normal = 0

    override fun getLayoutId(): Int {
        return R.layout.fragment_check_direct
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        back.clickSingle {
            activity?.onBackPressed()
        }

        complete.clickSingle {
            createCheckBill()
        }


        cabinet_name.text = cabinetBean.deviceName
    }

    override fun initData() {
        recyclerview2.layoutManager = GridLayoutManager(activity, 2)
        adapterDrawer =
            CheckDirectDrawerGridAdapter(activity as MainActivity) { drawerBean, position ->
                (activity as MainActivity).showFragment(
                    CheckDrawerFragment(
                        cabinetName,
                        position,
                        drawerBean
                    )
                )

            }
        recyclerview2.adapter = adapterDrawer
        p?.getList(cabinetBean.deviceCode)
    }

    fun showCabinet(emptyNum: Int, list: MutableList<CheckDrawerBean>) {
        if (list.isEmpty()) {
            return
        }
        adapterDrawer.setData(emptyNum, list)


    }

    fun refresh(list: MutableList<CheckDrawerBean>) {
        if (list.isEmpty()) {
            return
        }
        adapterDrawer.setData(list)

        var errnum = 0
        var normal = 0
        list.forEach {
            if (it.errdatamap == null || it.errdatamap?.size == 0) {
                normal++
            } else {
                errnum++
            }
        }
        normal_num.text = normal.toString()
        if (errnum == 0) {
            err_ll.visibility = View.GONE
            notmal_img.visibility = View.VISIBLE
        } else {
            notmal_img.visibility = View.GONE
            err_ll.visibility = View.VISIBLE
            err_num.text = errnum.toString()
        }
    }

    fun createCheckBill() {
        var err = 0
        if (errnum == 0) {
            err = 0
        } else {
            err = 1
        }

        var checkBill = CheckDrugBean(
            MainActivity.userCode,
            MainActivity.userName,
            System.currentTimeMillis().toString(),
            cabinetBean.deviceCode,
            cabinetBean.deviceName,
            "",
            err,
            0,
            System.currentTimeMillis()
        )
        pool{
            Bs.instance.getCheckDrugDao().insert(checkBill)
            MainLooper.runOnUiThread{
                activity?.onBackPressed()
            }
        }
    }

}