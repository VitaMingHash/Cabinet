package com.cannan.cabinet.add.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.activity.DrugMsgActivity
import com.cannan.cabinet.add.activity.DrugMsgByScanActivity
import com.cannan.cabinet.add.activity.VerifyActivity
import com.cannan.cabinet.add.adapter.*
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.presenter.DrawerPresenter
import com.cannan.cabinet.main.MainActivity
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
import kotlinx.android.synthetic.main.fragment_drawer_add.added_num
import kotlinx.android.synthetic.main.fragment_drawer_add.all
import kotlinx.android.synthetic.main.fragment_drawer_add.drawerlist
import kotlinx.android.synthetic.main.fragment_drawer_add.empty
import kotlinx.android.synthetic.main.fragment_drawer_add.kind
import kotlinx.android.synthetic.main.fragment_drawer_add.name
import kotlinx.android.synthetic.main.fragment_drawer_add.need_add_num
import kotlinx.android.synthetic.main.fragment_drawer_add.recycler
import kotlinx.android.synthetic.main.fragment_drawer_pick.*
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
    lateinit var adapter: DrawerFragmentCabinetListAdapter
    lateinit var adapter2: DrawerGridAdapter
    lateinit var future: ScheduledFuture<*>
    var needAddNum = 0
    var gridList = arrayListOf<Boolean>()
    var lock = true
    var lockNum = 0
    var backNum = 0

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
            requestDataLauncher2.launch(intent)
        }

        scanInputTV.clickSingle {
            var inputCode = EditText(activity);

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
        val manager = LinearLayoutManager(activity)
        getGridStatus()
        manager.orientation = LinearLayoutManager.HORIZONTAL
        recycler.layoutManager = manager
        adapter = DrawerFragmentCabinetListAdapter()
        recycler.adapter = adapter
        p?.getCabinetList(drawerBean, cabinetList)

        drawerlist.layoutManager = GridLayoutManager(activity, drawerBean.width)
        drawerlist.addItemDecoration(GridAdapterItemDecoration())
        adapter2 = DrawerGridAdapter()
        drawerlist.adapter = adapter2
        p?.getGridList(drawerBean)
    }


    fun showCabinetList(list: MutableList<DrawerFragmentCabinetBean>) {
        adapter.setData(list)
    }

    fun showGridList(list: MutableList<GridBean>) {
        adapter2.setData(list)
    }

    fun getGridStatus() {
        future = poolWith(0, 100) {
            var pickNum = 0
            (activity as MainActivity).getGridStatus(position + 1) {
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
                    }
                    adapter2.setData(list)
                }
            }
            var open = true
            //关抽屉感应
            (activity as MainActivity).getDrawerStatus {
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
                                activity?.onBackPressed()
                            }
                        }
                        backNum++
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
                val batch = result.data?.getStringExtra("batch")
                val validity = result.data?.getStringExtra("validity")
                val factory = result.data?.getStringExtra("factory")
                val qrcode = result.data?.getStringExtra("qrcode")
                val type = result.data?.getIntExtra("type", 0)
                var position = 0;
                adapter2.list.forEach {
                    if ((it.put && !it.finish) || (it.clicked && it.finish)) {
                        it.batch = batch.toString()
                        it.validity = validity.toString()
                        it.factory = factory.toString()
                        it.qrcode = qrcode.toString()+position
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
            }else if (result.resultCode == PUTSCAN){
                val batch = result.data?.getStringExtra("batch")
                val validity = result.data?.getStringExtra("validity")
                val factory = result.data?.getStringExtra("factory")
                val qrcode = result.data?.getStringExtra("qrcode")
                val type = result.data?.getIntExtra("type", 0)
                adapter2.list.forEach {
                    if ((it.put && !it.finish) || (it.clicked && it.finish)) {
                        it.batch = batch.toString()
                        it.validity = validity.toString()
                        it.factory = factory.toString()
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
    }
}
