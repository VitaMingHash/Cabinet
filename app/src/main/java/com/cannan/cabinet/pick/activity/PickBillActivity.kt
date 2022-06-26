package com.cannan.cabinet.pick.activity

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddBillGridAdapter
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.cabinet.add.presenter.AddBillPresenter
import com.cannan.cabinet.pick.adapter.PickBillGridAdapter
import com.cannan.cabinet.pick.bean.PickBillListBean
import com.cannan.cabinet.pick.presenter.PickBillPresenter
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPActivity
import kotlinx.android.synthetic.main.activity_add_bill.*

class PickBillActivity : BaseMVPActivity<PickBillPresenter>() {
    lateinit var adapter: PickBillGridAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_add_bill
    }

    override fun initView() {
        changeSize()
        close.clickSingle {
            finish()
        }
        add_bill.clickSingle {
            var checkNum = 0
            adapter.list.forEach {
                if (it.clicked) {
                    checkNum += it.num
                }
            }
            if (checkNum == 0) {
                ToastUtil.create(ToastType.FALSE, "取药数量为0", this)
                return@clickSingle
            }
            createBill()
        }
    }

    private fun createBill() {
        var removeList = mutableListOf<PickBillListBean>()
        adapter.list.forEach {
            if (it.num == 0) {
                removeList.add(it)
            }
        }
        adapter.list.removeAll(removeList)
        p?.addBill(adapter.list)
    }

    override fun initData() {
        p?.getDrugList()
        recycler.layoutManager = GridLayoutManager(this, 4)
        adapter = PickBillGridAdapter {
            refreshData()
        }
        recycler.adapter = adapter
    }

    private fun changeSize() {
        var win = this.window
        win.getDecorView().setPadding(0, 0, 0, 0)
        win.setDimAmount(0f)
        var lp: WindowManager.LayoutParams = win.getAttributes()
        lp.width = 1024
        lp.height = 768
        lp.gravity = Gravity.RIGHT
        win.setAttributes(lp)
    }

    fun showList(list: MutableList<PickBillListBean>) {
        adapter.setData(list)
    }

    fun refreshData() {
        var drugNum = 0
        var drugAll = 0
        adapter.list.forEach {
            if (it.clicked) {
                drugNum++
                drugAll += it.num
            }
        }
        drugNumTV.text = drugNum.toString()
        drugAllTV.text = drugAll.toString()
    }

}