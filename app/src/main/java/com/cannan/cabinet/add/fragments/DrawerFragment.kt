package com.cannan.cabinet.add.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.activity.DrugMsgActivity
import com.cannan.cabinet.add.activity.DrugMsgByScanActivity
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.presenter.DrawerPresenter
import com.cannan.cabinet.camera.CameraManager
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.utils.aop.AlertEditUtil
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.ActivityStackManager
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drawer_add.*
import java.lang.StringBuilder
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/20
 *
 */
class DrawerFragment(
    var bean: UnAddBillAll?,
    var position: Int,
    var drawerBean: DrawerBean,
    var unAddBillBean: UnAddBillBean?,
    var cabinetList: MutableList<AddCabinetBean>
) : BaseMVPFragment<DrawerPresenter>() {
    lateinit var adapter2: DrawerGridAdapter
    lateinit var future: ScheduledFuture<*>
    var needAddNum = 0
    var gridList = arrayListOf<Boolean>()
    var lock = true
    var lockNum = 0
    var backNum = 0
    var finish = false
    var batch: String = ""
    var validity: String = ""
    var factory: String = ""
    var firstGridList = mutableListOf<GridBean>()

    override fun getLayoutId(): Int {
        return R.layout.fragment_drawer_add
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        if (unAddBillBean != null) {
            needAddNum = unAddBillBean?.num!! - unAddBillBean?.addedNum!!
        }
        need_add_num.text = needAddNum.toString()
        all.text = drawerBean.allNum.toString()
        empty.text = drawerBean.emptyNum.toString()

        inputTV.clickSingle {
            var intent = Intent(activity, DrugMsgActivity::class.java)
            intent.putExtra("type", 0)
            if (batch != "" && batch != null) {
                intent.putExtra("batch", batch)
                intent.putExtra("validity", validity)
                intent.putExtra("factory", factory)
            }
            requestDataLauncher2.launch(intent)
        }

        scanInputTV.clickSingle {

            AlertEditUtil.Builder(activity as MainActivity)
                .setTitle("请确认条形码")
                .setHint("请扫码")
                .setCenter("确认")
                .setCenterClickListener { alertDialog, s ->
                    alertDialog.dismiss()
                    var intent = Intent(activity, DrugMsgByScanActivity::class.java)
                    intent.putExtra("type", 0)
                    intent.putExtra("qrcode", s)
                    requestDataLauncher2.launch(intent)
                }
                .build()
                .show()
        }

        name.text = drawerBean.drugName
        kind.text = "${drawerBean.kindName}(${drawerBean.unitName})"
    }


    override fun initData() {
        getGridStatus()
        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = DrawerGridAdapter()
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)
        showDrawer()
        cabinet_name.text = drawerBean.cabinetName
    }

    fun showGridList(list: MutableList<GridBean>) {
        if (firstGridList.isEmpty()) {
            firstGridList = list
        }
        adapter2.setData(list)
    }

    fun getGridStatus() {
        future = poolWith(0, 200) {
            var pickNum = 0
            (activity as MainActivity).getGridStatus(position + 1) {
                if (!finish) {
                    var butten = StringBuilder()
                    it.forEachIndexed { index, b ->
                        if (!b) {
                            butten.append(index.toString() + ",")
                        }
                    }
                    var calculateList: MutableList<Boolean>
                    if (drawerBean.width == 2 && drawerBean.height == 9) {
                        calculateList = CabinetConversion(CabinetConversion.Type.A).calculate(it)
                    } else {
                        calculateList = it
                    }
                    if (adapter2.list.size == 0) {
                        return@getGridStatus
                    }
                    if (gridList.size > 0 && calculateList.size > 0 && (gridList.toString() == calculateList.toString())) {
                        return@getGridStatus
                    }
                    //取药报警
//                    var isWarning = false
//                    LogUtil.e("长度", calculateList.toString())
//                    calculateList.forEachIndexed { index, b ->
//                        val gridBean = firstGridList[index]
//                        LogUtil.e("gridBean", gridBean)
//                        if (gridBean.validity != "" && gridBean.batch != "" && gridBean.factory != "" && !b) {
//                            isWarning = true
//                        }
//                        if (index == calculateList.size - 2) {
//                            return@forEachIndexed
//                        }
//                    }
//
//                    LogUtil.e("开报警")
//                    if (isWarning) {
//                        LogUtil.e("开报警")
//                        (activity as MainActivity).startWarningLight()
//                    } else {
//                        LogUtil.e("关报警")
//                        (activity as MainActivity).stopWarning()
//                    }

                    LogUtil.e("111111")
                    gridList = calculateList

                    var addNum = 0
                    adapter2.list.forEach {
                        if (it.put || it.finish) {
                            addNum++
                        }
                    }
//                if (unAddBillBean != null && addNum >= needAddNum) {
//                    return@getGridStatus
//                }

                    var list = adapter2.list
                    calculateList.forEachIndexed { index, b ->
                        if (index < list.size) {
                            val bean = list[index]
                            if (!bean.put && !bean.finish && bean.batch != "" && bean.validity != "" && bean.factory != "" && !bean.input) {

                            } else if (!bean.put && !bean.finish && bean.batch != "" && bean.validity != "" && bean.factory != "" && bean.input) {
                                bean.put = false
                                bean.finish = true
                            } else if (bean.finish && !b) {
//                            bean.batch = ""
//                            bean.validity = ""
//                            bean.factory = ""
                                bean.put = false
                                bean.finish = false
                            } else if (bean.put && !b) {
//                            bean.batch = ""
//                            bean.validity = ""
//                            bean.factory = ""
                                bean.put = false
                                bean.finish = false
                            } else {
                                bean.put = b
                            }
                        }
                    }

                    list.forEach {
                        if (it.put || it.finish) {
                            pickNum++
                        }
                    }
                    MainLooper.runOnUiThread {
                        if (added_num?.text?.toString() == "null") {
                            return@runOnUiThread
                        }
                        if (added_num?.text?.toString()?.toInt() != pickNum) {
                            added_num?.text = pickNum.toString()
                            empty.text = (drawerBean.emptyNum - pickNum).toString()
                        }
                        adapter2.setData(list)
                    }
                }
            }
            var open = true
            //关抽屉感应
            (activity as MainActivity).getDrawerStatus {
                if (!finish) {
                    if (it[position] && !lock) {
                        adapter2.list.forEach {
                            if (it.put || it.finish || it.clicked) {
                                open = false
                                return@forEach
                            }
                        }
                        if (open) {
                            if (backNum >= 4) {
                                MainLooper.runOnUiThread {
                                    LogUtil.e("1111")
                                    SplashActivity.mTts?.startSpeaking(
                                        (position + 1).toString() + "号抽屉关闭",
                                        null
                                    )
                                    activity?.onBackPressed()
                                }
                            } else {
                                backNum++
                            }
                            return@getDrawerStatus
                        }
                        backNum = 0
                        if (!ActivityStackManager.instance.containActivity(DrugMsgActivity::class.java) && !ActivityStackManager.instance.containActivity(
                                VerifyActivity::class.java
                            )
                        ) {
                            if (lockNum >= 3) {
                                lock = it[position]
                                adapter2.list.forEach {
                                    if (it.put && !it.finish) {
                                        LogUtil.e("1111")
                                        SplashActivity.mTts?.startSpeaking(
                                            (position + 1).toString() + "号抽屉关闭",
                                            null
                                        )
                                        var intent = Intent(activity, DrugMsgActivity::class.java)
                                        intent.putExtra("type", 1)
                                        requestDataLauncher2.launch(intent)
                                        return@getDrawerStatus
                                    }
                                }
                                p?.verify()
                            }
                            lockNum++
                        } else {
                            lockNum = 0
                        }

                    } else if (!it[position] && lock) {
                        lock = it[position]
                    }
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
        val intent = Intent(activity, VerifyActivity::class.java)
        intent.putExtra(DATA, list)
        intent.putExtra(DATA2, drawerBean)
        intent.putExtra(DATA3, unAddBillBean)
        intent.putExtra(DATA4, position - 1)
        intent.putExtra(DATA5, bean)
        requestDataLauncher.launch(intent)
    }


    private val requestDataLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == OPEN_DRAWER) {
                (activity as MainActivity).openDrawer(position)
            }
        }

    private val requestDataLauncher2 =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == OPEN_DRAWER) {
                (activity as MainActivity).openDrawer(position)
            } else if (result.resultCode == PUT) {
                batch = result.data?.getStringExtra("batch").toString()
                validity = result.data?.getStringExtra("validity").toString()
                factory = result.data?.getStringExtra("factory").toString()
                val qrcode = result.data?.getStringExtra("qrcode")
                val type = result.data?.getIntExtra("type", 0)
                var position = 0;
                adapter2.list.forEach {
                    if ((it.put && !it.finish) || (it.clicked && it.finish)) {
                        it.batch = batch
                        it.validity = validity
                        it.factory = factory
                        it.qrcode = qrcode.toString() + position
                        it.input = true
                        it.put = false
                        it.finish = true
                        position++
                    }
                }
                adapter2.notifyDataSetChanged()
                if (type == 1) {
                    p?.verify()
                }
            } else if (result.resultCode == PUTSCAN) {
                batch = result.data?.getStringExtra("batchbyscan").toString()
                validity = result.data?.getStringExtra("validitybyscan").toString()
                factory = result.data?.getStringExtra("factorybyscan").toString()
                val qrcode = result.data?.getStringExtra("qrcode")
                val type = result.data?.getIntExtra("type", 0)
                adapter2.list.forEach {
                    if ((it.put && !it.finish) || (it.clicked && it.finish)) {
                        it.batch = batch
                        it.validity = validity
                        it.factory = factory
                        it.qrcode = qrcode.toString()
                        it.input = true
                        it.put = false
                        it.finish = true
                    }
                }
                adapter2.notifyDataSetChanged()
                if (type == 1) {
                    p?.verify()
                }
            }
        }


    override fun onDestroy() {
        super.onDestroy()
        if (::future.isInitialized) {
            future.cancel(false)
        }
        finish = true
        (activity as MainActivity).closeGridLight(position)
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
