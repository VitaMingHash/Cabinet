package com.cannan.cabinet.pick.activity

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddBillDetailGridAdapter
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.pick.adapter.PickBillDetailGridAdapter
import com.cannan.cabinet.pick.fragment.StartPickFragment
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnPickBillAll
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.activity_add_bill.*
import org.greenrobot.eventbus.EventBus

class PickBillDetailActivity : BaseActivity() {
    var bean: UnPickBillAll? = null

    lateinit var adapter: PickBillDetailGridAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_pick_bill_detail
    }

    override fun initView() {
        changeSize()
        close.clickSingle {
            finish()
        }
        add_bill.clickSingle {
            EventBus.getDefault().post(StartPickFragment(bean))
            finish()
        }
    }

    override fun initData() {
        bean = intent.getSerializableExtra(DATA) as UnPickBillAll
        var drugNum = 0
        var drugAll = 0
        bean?.detailList?.forEach {
            if (it.status == 0) {
                drugNum++
                drugAll += it.num
            }
        }
        drugNumTV.text = drugNum.toString()
        drugAllTV.text = drugAll.toString()
        showList(bean)
        recycler.layoutManager = GridLayoutManager(this, 4)
        adapter = PickBillDetailGridAdapter()
        recycler.adapter = adapter
    }

    private fun changeSize() {
        var win = this.window
        win.getDecorView().setPadding(0, 0, 0, 0);
        var lp: WindowManager.LayoutParams = win.getAttributes();
        lp.width = 1024
        lp.height = 768
        lp.gravity = Gravity.RIGHT;
        win.setAttributes(lp);
    }


    fun showList(bean: UnPickBillAll?) {
        pool {
            var map = DrugData().getDrugMap()
            var parMap = ParameterData().getValueToParameterMapIntMap()
            MainLooper.runOnUiThread {
                adapter.setData(bean?.detailList!!.toMutableList(), map, parMap)
            }
        }

    }

}