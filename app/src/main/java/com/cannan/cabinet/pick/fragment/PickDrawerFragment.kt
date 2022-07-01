package com.cannan.cabinet.pick.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.camera.CameraManager
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.pick.activity.VerifyPickActivity
import com.cannan.cabinet.pick.adapter.DrawerPickGridAdapter
import com.cannan.cabinet.pick.presenter.PickDrawerPresenter
import com.cannan.cabinet.room.bean.UnPickBillAll
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.cabinet.utils.aop.DateUtil
import com.cannan.cabinet.utils.aop.loading.LoadingType
import com.cannan.cabinet.utils.aop.loading.LoadingUtil
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drawer_pick.added_num
import kotlinx.android.synthetic.main.fragment_drawer_pick.all
import kotlinx.android.synthetic.main.fragment_drawer_pick.cabinet_name
import kotlinx.android.synthetic.main.fragment_drawer_pick.drawerlist
import kotlinx.android.synthetic.main.fragment_drawer_pick.empty
import kotlinx.android.synthetic.main.fragment_drawer_pick.kind
import kotlinx.android.synthetic.main.fragment_drawer_pick.name
import kotlinx.android.synthetic.main.fragment_drawer_pick.need_add_num
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv1
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv2
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv3
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv4
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv5
import kotlinx.android.synthetic.main.fragment_drawer_pick.tv6
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/20
 *
 */
class PickDrawerFragment(
    var bean: UnPickBillAll?,
    var position: Int,
    var drawerBean: DrawerBean,
    var unPickBillBean: UnPickBillBean?,
    var cabinetList: MutableList<AddCabinetBean>
) : BaseMVPFragment<PickDrawerPresenter>() {
    lateinit var adapter2: DrawerPickGridAdapter
    lateinit var future: ScheduledFuture<*>
    var gridList = arrayListOf<Boolean>()
    var needAddNum = 0
    var lock = true
    var lockNum = 0
    var finish = false
    var backNum = 0

    //亮灯位置 -1为关灯
    var gridLightPosition = -1

    var closeLightNum = 0
    lateinit var lightGridBean: GridBean
    var minList = mutableListOf<GridBean>()

    override fun getLayoutId(): Int {
        return R.layout.fragment_drawer_pick
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        if (unPickBillBean != null) {
            needAddNum = unPickBillBean?.num!! - unPickBillBean?.pickedNum!!
        }
        need_add_num.text = needAddNum.toString()
        all.text = drawerBean.allNum.toString()
        empty.text = drawerBean.emptyNum.toString()

        name.text = drawerBean.drugName
        kind.text = "${drawerBean.kindName}(${drawerBean.unitName})"
    }


    override fun initData() {
        val manager = LinearLayoutManager(activity)
        getGridStatus()
        manager.orientation = LinearLayoutManager.HORIZONTAL

        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = DrawerPickGridAdapter()
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)
        LoadingUtil.create(LoadingType.LOADING, activity as MainActivity, "加载中").show()
        showDrawer()
        cabinet_name.text = drawerBean.cabinetName
    }

    fun showGridList(list: MutableList<GridBean>) {
        adapter2.setData(list)
        initList()
    }

    fun getGridStatus() {
        future = poolAt(0, 200) {
            var pickNum = 0
            (activity as MainActivity).getGridStatus(position + 1) {
                if (!finish) {
                    var calculateList: MutableList<Boolean>
                    if (drawerBean.width == 2 && drawerBean.height == 9) {
                        calculateList = CabinetConversion(CabinetConversion.Type.A).calculate(it)
                    } else {
                        calculateList = it
                    }
                    if (adapter2.list.size == 0) {
                        return@getGridStatus
                    }
                    if (gridList.size > 0 && it.size > 0 && (gridList.toString() == calculateList.toString())) {
                        return@getGridStatus
                    }
//                    //判断是否取多
//                    var isWarning = false
//                    if (gridLightPosition == -1) {
//                        calculateList.forEachIndexed { index, b ->
//                            if (!b && gridList[index]) {
//                                isWarning = true
//                            }
//                        }
//                    }
//
//
//                    //取错药
//                    var isWarning2 = false
//                    if (gridLightPosition != -1) {
//                        calculateList.forEachIndexed { index, b ->
//                            if (!b && gridList[index] && gridLightPosition != index) {
//                                isWarning2 = true
//                            }
//                        }
//                    }
//
//                    if (isWarning || isWarning2) {
//                        (activity as MainActivity).startWarningLight()
//                    } else {
//                        (activity as MainActivity).stopWarning()
//                    }

                    gridList = calculateList
                    pickNum = 0

                    var list = adapter2.list
                    calculateList.forEachIndexed { index, b ->
                        if (index < list.size) {
                            val bean = list[index]
                            if (bean.batch != "" && bean.validity != "" && bean.factory != "") {
                                bean.put = !b
                            }
                        }
                    }

                    list.forEach {
                        if (it.put) {
                            pickNum++
                        }
                    }

                    MainLooper.runOnUiThread {
                        if (added_num?.text?.toString() == "null") {
                            return@runOnUiThread
                        }
                        if (added_num?.text?.toString()?.toInt() != pickNum) {
                            added_num?.text = pickNum.toString()
                            empty.text = (drawerBean.emptyNum + pickNum).toString()

                            //取药单取药 取出指定数量时关灯
                            if (need_add_num?.text?.toString() != "" && need_add_num?.text?.toString()
                                    ?.toInt()!! == pickNum
                            ) {
                                //关闭抽屉灯
                                (activity as MainActivity).closeGridLight(position)
                                gridLightPosition = -1
                            } else {
                                showMin()
                            }
                        }
                        adapter2.setData(list)
                    }
                }
            }
            (activity as MainActivity).getDrawerStatus {
                if (!finish) {
                    if (!ActivityStackManager.instance.containActivity(VerifyPickActivity::class.java)) {
                        if (lockNum >= 3) {
                            if (it[position] && !lock) {
                                p?.verify()
                            }
                        }
                        lockNum++

                    } else {
                        lockNum = 0
                    }
                    lock = it[position]
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        var num = 0
        adapter2?.list.forEach {
            if (it.finish) {
                num++
            }
        }
        added_num.text = num.toString()
    }

    fun startVerfy(list: GridBeanList) {
        SplashActivity.mTts?.startSpeaking(
            (position + 1).toString() + "号抽屉关闭",
            null
        )
        val intent = Intent(activity, VerifyPickActivity::class.java)
        intent.putExtra(DATA, list)
        intent.putExtra(DATA2, drawerBean)
        intent.putExtra(DATA3, unPickBillBean)
        intent.putExtra(DATA4, position)
        intent.putExtra(DATA5, bean)
        requestDataLauncher.launch(intent)
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::future.isInitialized) {
            future.cancel(false)
        }
        finish = true
        (activity as MainActivity).closeGridLight(position)
    }

    private val requestDataLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == OPEN_DRAWER) {
                SplashActivity.mTts?.startSpeaking(
                    (position + 1).toString() + "号抽屉关闭",
                    null
                )
            } else if (result.resultCode == RES) {
                val batch = result.data?.getStringExtra("batch")
                val validity = result.data?.getStringExtra("validity")
                val factory = result.data?.getStringExtra("factory")
                adapter2.list.forEach {
                    if (it.put || it.clicked) {
                        it.batch = batch.toString()
                        it.validity = validity.toString()
                        it.factory = factory.toString()
                        it.put = false
                        it.finish = true
                    }
                }
                adapter2.notifyDataSetChanged()
            }
        }


    private fun initList() {
        minList.addAll(adapter2.list)
        var gridBean: GridBean
        for (i in 0 until minList.size) {
            for (j in 0 until minList.size - i - 1) {
                if (!DateUtil().compareDate(minList[j].validity, minList[j + 1].validity)) {
                    gridBean = minList[j + 1]
                    minList[j + 1] = minList[j]
                    minList[j] = gridBean
                }
            }
        }
        showMin()
    }


    private fun showMin() {
        var putMap = mutableMapOf<Int, GridBean>()
        adapter2.list.forEach {
            if (!it.put && it.factory != "" && it.validity != "" && it.batch != "") {
                putMap[it.code] = it
            }
        }
        run loop@{
            minList.forEach { min ->
                val bean = putMap[min.code]
                if (bean != null) {
                    if (drawerBean.width == 2) {
                        (activity as MainActivity).openGridLight(position, min.code, true)
                        gridLightPosition = min.code
                    } else {
                        closeLightNum = min.code - 1
                        (activity as MainActivity).openGridLight(position, min.code - 1, false)
                        gridLightPosition = min.code
                    }
                    return@loop
                }
            }
        }

        LoadingUtil.dismiss()
    }

    private fun showDrawer() {
        when (position) {
            0 -> {
                changeColor(tv1)
            }

            1 -> {
                changeColor(tv2)
            }

            2 -> {
                changeColor(tv3)
            }

            3 -> {
                changeColor(tv4)
            }

            4 -> {
                changeColor(tv5)
            }

            5 -> {
                changeColor(tv6)
            }
        }
    }

    private fun changeColor(tv: TextView) {
        tv.setTextColor(ContextCompat.getColor(activity as MainActivity, R.color.white))
        tv.background =
            ContextCompat.getDrawable(activity as MainActivity, R.drawable.item_radius_2_297ff9)

    }
}
