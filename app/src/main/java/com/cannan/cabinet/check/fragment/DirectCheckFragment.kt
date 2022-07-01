package com.cannan.cabinet.check.fragment

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.add.fragments.DirectAddFragment
import com.cannan.cabinet.check.adapter.CheckDirectDrawerGridAdapter
import com.cannan.cabinet.check.bean.CheckBean
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.check.bean.CheckGridResultBean
import com.cannan.cabinet.check.bean.CheckResultBean
import com.cannan.cabinet.check.presenter.DirectCheckPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.MergeCheckResult
import com.cannan.cabinet.utils.aop.loading.LoadingType
import com.cannan.cabinet.utils.aop.loading.LoadingUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_check_direct.*
import kotlinx.android.synthetic.main.fragment_check_direct.back
import kotlinx.android.synthetic.main.fragment_check_direct.recyclerview2
import kotlinx.android.synthetic.main.fragment_start_direct.*
import org.greenrobot.eventbus.EventBus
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
        LogUtil.e("初始化布局")
        LoadingUtil.create(LoadingType.LOADING, activity as MainActivity, "盘点中").timeShow()
        back.clickSingle {
            if (err_num.text == "") {
                activity?.onBackPressed()
                return@clickSingle
            }

            AlertUtil.Builder(activity as MainActivity)
                .setTitle("提示")
                .setContent("是否结束修复盘点")
                .setLeft("是")
                .setRight("否")
                .setLeftClickListener {
                    it.dismiss()
                    createCheckBill()
                }
                .setRightClickListener {
                    it.dismiss()
                }
                .build()
                .show()
        }

        complete.clickSingle {
            createCheckBill()
        }


        cabinet_name.text = cabinetBean.deviceName
    }

    override fun initData() {
        EventBus.getDefault().register(this)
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
        pool {
            p?.check(cabinetBean)
        }
    }

    fun showCabinet(emptyNum: Int, list: MutableList<CheckBean>) {
        if (list.isEmpty()) {
            return
        }
        refresh(list)
    }

    fun refresh(list: MutableList<CheckBean>) {
        if (list.isEmpty()) {
            return
        }
        adapterDrawer.setData(list)

        var errnum = 0
        var normal = 0

        list.forEach {
            if (it.type != 4) {
                if (!it.err) {
                    normal++
                } else {
                    errnum++
                }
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
        if (err_num.text == "") {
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
        pool {
            Bs.instance.getCheckDrugDao().insert(checkBill)
            MainLooper.runOnUiThread {
                activity?.onBackPressed()
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event(checkResultBean: CheckResultBean) {
        if (checkResultBean.list.isEmpty()) {

        } else {
            adapterDrawer.list[checkResultBean.position].finish = true
            adapterDrawer.list[checkResultBean.position].dataList.forEachIndexed { index, checkBean ->
                checkResultBean.list.forEach {
                    if (it.gridCode == index + 1) {
                        checkBean.result = 0
                        checkBean.dataBean = it
                        checkBean.code = index + 1
                        LogUtil.e(
                            "1111",
                            adapterDrawer.list[checkResultBean.position].dataList[index]
                        )
                    }
                }
            }
            adapterDrawer.notifyDataSetChanged()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this)
        }
    }
}