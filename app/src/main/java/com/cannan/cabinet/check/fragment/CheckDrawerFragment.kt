package com.cannan.cabinet.check.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.check.activity.*
import com.cannan.cabinet.check.adapter.CheckDrawerGridAdapter
import com.cannan.cabinet.check.bean.ChangeGridBean
import com.cannan.cabinet.check.bean.CheckBean
import com.cannan.cabinet.check.bean.CheckGridBean
import com.cannan.cabinet.check.bean.CheckResultBean
import com.cannan.cabinet.check.presenter.CheckDrawerPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.CabinetConversion
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_drawer_check.*
import org.greenrobot.eventbus.EventBus
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/20
 *
 */
class CheckDrawerFragment(
    var cabinetName: String,
    var position: Int,
    var drawerBean: CheckBean
) : BaseMVPFragment<CheckDrawerPresenter>() {
    lateinit var adapter: DrawerFragmentCabinetListAdapter
    lateinit var adapter2: CheckDrawerGridAdapter
    var gridList = arrayListOf<Boolean>()
    var lock = true
    var success = true
    var statusList = mutableListOf<Boolean>()
    var backNum = 0
    var lockNum = 0
    lateinit var gridTask: ScheduledFuture<*>

    override fun getLayoutId(): Int {
        return R.layout.fragment_drawer_check
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        all.text = drawerBean.allNum.toString()
        var errNum = 0
        drawerBean.dataList.forEach {
            if (it.result != 0) {
                errNum++
            }
        }
        err.text = errNum.toString()
    }


    override fun initData() {
        val manager = LinearLayoutManager(activity)
        getGridStatus()
        manager.orientation = LinearLayoutManager.HORIZONTAL

        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = CheckDrawerGridAdapter() { position, result ->
            var intent = Intent(activity, CheckVerifyActivity::class.java)
            intent.putExtra(DATA, position)
            intent.putExtra(DATA2, result)
            requestDataLauncher.launch(intent)
        }
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)

        showDrawer()
        cabinet_name.text = drawerBean.cabinetName
    }


    private val requestDataLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == CHECK_CODE) {
                val data: Int? = result.data?.getIntExtra(DATA, 0)
                val data2: Int? = result.data?.getIntExtra(DATA2, 0)
                if (data == WITHOUT && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 3
                    adapter2.notifyDataSetChanged()
                } else if (data == HAS && data2 != null) {
                    //感应到无药，实际有药
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 4
                    adapter2.list[data2].batch = result.data?.getStringExtra(DATA3).toString()
                    adapter2.list[data2].validity = result.data?.getStringExtra(DATA4).toString()
                    adapter2.list[data2].factory = result.data?.getStringExtra(DATA5).toString()
                    adapter2.notifyDataSetChanged()
                } else if (data == ERR && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 5
                    adapter2.notifyDataSetChanged()
                } else if (data == ERR_MOVE && data2 != null) {
                    adapter2.list[data2].finish = true
                    adapter2.list[data2].result = 6
                    val position = result.data?.getIntExtra(DATA3, 0)
                    if (position != 0) {
                        adapter2.list[position!!].batch = adapter2.list[data2].batch
                        adapter2.list[position].validity = adapter2.list[data2].validity
                        adapter2.list[position].factory = adapter2.list[data2].factory
                        adapter2.list[position].finish = true
                        adapter2.list[position].result = 6

                        val oldData = adapter2.list[data2].dataBean
                        if (oldData != null) {
                            var dataBean = DataBean(
                                oldData.billCode,
                                oldData.cabinetCode,
                                oldData.drawerCode,
                                position + 1,
                                oldData.drugCode,
                                oldData.type,
                                oldData.num,
                                oldData.qrcode,
                                oldData.batch,
                                oldData.validity,
                                oldData.factory,
                                oldData.createTime,
                                oldData.createPerson
                            )
                            adapter2.list[position].dataBean = dataBean
                        }
                        adapter2.list[data2].batch = ""
                        adapter2.list[data2].validity = ""
                        adapter2.list[data2].factory = ""
                    }
                    adapter2.notifyDataSetChanged()
                }
            }
        }

    fun showCabinetList(list: MutableList<DrawerFragmentCabinetBean>) {
        adapter.setData(list)
    }

    fun showGridList(list: MutableList<CheckGridBean>) {
        adapter2.setData(list)
    }

    fun getGridStatus() {
        gridTask = poolAt(0, 100) {
            (activity as MainActivity).getGridStatus(position + 1) {
                var calculateList: MutableList<Boolean>
                if (drawerBean.width == 2 && drawerBean.height == 9) {
                    calculateList = CabinetConversion(CabinetConversion.Type.A).calculate(it)
                } else {
                    calculateList = it
                }

                if (statusList == calculateList) {
                    return@getGridStatus
                }
                if (statusList.isEmpty()) {
                    statusList = calculateList
                    return@getGridStatus
                }
                calculateList.forEachIndexed { index, b ->
                    if (!statusList[index] && b) {
                        EventBus.getDefault().post(ChangeGridBean(index + 1))
                    }
                }
                statusList = calculateList
            }

            var open = true
            (activity as MainActivity).getDrawerStatus {
                if (it[position] && !lock) {
                    if (success) {
                        if (lockNum >= 3) {
                            lock = it[position]
                            success = false

                            var com = false
                            adapter2.list.forEach {
                                if (it.result != 0 && !it.finish) {
                                    com = true
                                    return@forEach
                                }
                            }
                            if (com) {
                                SplashActivity.mTts?.startSpeaking(
                                    (position + 1).toString() + "号抽屉关闭",
                                    null
                                )
                                MainLooper.runOnUiThread {
                                    AlertUtil.Builder(activity as MainActivity)
                                        .setTitle("提示")
                                        .setContent("错误未被纠正，是否退出")
                                        .setLeft("取消")
                                        .setRight("确认")
                                        .setLeftClickListener {
                                            it.dismiss()
                                            (activity as MainActivity).openDrawer(position)
                                            success = true
                                        }
                                        .setRightClickListener {
                                            it.dismiss()
                                            pool {
                                                ver()
                                            }
                                        }
                                        .build()
                                        .show()
                                }
                            } else {
                                pool {
                                    SplashActivity.mTts?.startSpeaking(
                                        (position + 1).toString() + "号抽屉关闭",
                                        null
                                    )
                                    ver()
                                }
                            }

                        }
                        lockNum++
                    } else {
                        lockNum = 0
                    }

                    if (open) {
                        if (backNum >= 4) {
                            adapter2.list.forEach {
                                if (it.result != 0 && !it.finish) {
//                                    if (!alert.dialog.isShowing) {
//                                        alert.show()
//                                    }

                                }
                            }
                        }
                        backNum++
                        return@getDrawerStatus
                    }
                    backNum = 0

//                    if (!ActivityStackManager.instance.containActivity(DrugMsgActivity::class.java) && !ActivityStackManager.instance.containActivity(
//                            VerifyActivity::class.java
//                        )
//                    ) {
//                        if (lockNum >= 3) {
//                            lock = it[position]
//                            // TODO: 提交
//
//                        }
//                        lockNum++
//                    } else {
//                        lockNum = 0
//                    }
                } else if (!it[position] && lock) {
                    lock = it[position]
                }
            }
        }
    }


//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        if (requestCode == 1) {
//            if (resultCode == 1) {
//                val batch = data?.getStringExtra("batch")
//                val validity = data?.getStringExtra("validity")
//                val factory = data?.getStringExtra("factory")
//                val code = data?.getIntExtra("code", 0)
//                adapter2.list.forEach {
//                    if (code != 0 && it.code == code) {
//                        it.batch = batch.toString()
//                        it.validity = validity.toString()
//                        it.factory = factory.toString()
//                        it.put = false
//                        it.finish = true
//                    }
//                    if (code != 0 && it.put) {
//                        it.batch = ""
//                        it.validity = ""
//                        it.factory = ""
//                        it.put = false
//                        it.finish = true
//                    } else if (it.put) {
//                        it.batch = batch.toString()
//                        it.validity = validity.toString()
//                        it.factory = factory.toString()
//                        it.put = false
//                        it.finish = true
//                    }
//                }
//                adapter2.notifyDataSetChanged()
//            }
//        }
//    }


    private fun ver() {
        var updataList = mutableListOf<DataBean>()
        var addList = mutableListOf<DataBean>()
        adapter2.list.forEach {
            if (it.finish) {
                LogUtil.e("111111", it)
                if (it.result == 3) {
                    var data = it.dataBean
                    if (data == null) {
                        return@forEach
                    }
                    data?.type = "0"
                    updataList.add(data)
                }
                if (it.result == 4) {
                    var data = DataBean(
                        "",
                        cabinetName,
                        drawerBean.drawerCode,
                        it.code,
                        drawerBean.drugCode,
                        "1",
                        1,
                        "",
                        it.batch,
                        it.validity,
                        it.factory,
                        System.currentTimeMillis(),
                        MainActivity.userName
                    )
                    addList.add(data)
                }
                if (it.result == 6) {
                    if (it.batch != "" && it.validity != "" && it.factory != "") {
                        var data = DataBean(
                            "",
                            cabinetName,
                            drawerBean.drawerCode,
                            it.code,
                            drawerBean.drugCode,
                            "1",
                            1,
                            "",
                            it.batch,
                            it.validity,
                            it.factory,
                            System.currentTimeMillis(),
                            MainActivity.userName
                        )
                        addList.add(data)
                    } else {
                        var data = it.dataBean
                        if (data == null) {
                            return@forEach
                        }
                        data?.type = "0"
                        updataList.add(data)
                    }
                }
            }
        }
        Bs.instance.getDataDao().updateList(updataList)
        Bs.instance.getDataDao().insertList(addList)
        var allList = mutableListOf<DataBean>()
        allList.addAll(updataList)
        allList.addAll(addList)
        MainLooper.runOnUiThread {
            EventBus.getDefault().post(CheckResultBean(position, allList))
            activity?.onBackPressed()
        }
    }


//
//    override fun onResume() {
//        super.onResume()
//        var num = 0
//        adapter2?.list.forEach {
//            if (it.finish) {
//                num++
//            }
//        }
//    }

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

    override fun onDestroy() {
        super.onDestroy()
        if (::gridTask.isInitialized) {
            gridTask.cancel(false)
        }
        (activity as MainActivity).closeGridLight(position)
    }

}
