package com.cannan.cabinet.pick.activity

import android.content.Intent
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddActivity
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddBillMainAdapter
import com.cannan.cabinet.add.adapter.AddBillRecordListAdapter
import com.cannan.cabinet.add.adapter.PickBillMainAdapter
import com.cannan.cabinet.add.adapter.PickBillRecordListAdapter
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.add.bean.CreateAddBillBean
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.pick.presenter.PickMainPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.view.multisteList.BaseMultisteBean
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import kotlinx.android.synthetic.main.activity_pick_main.*


class PickMainActivity : BaseMVPActivity<PickMainPresenter>() {
    var adapter: PickBillMainAdapter? = null
    var adapter2: PickBillRecordListAdapter? = null
    var position = 0


    override fun getLayoutId(): Int {
        return R.layout.activity_pick_main
    }

    override fun initView() {
        add_bill.setOnClickListener {
            startActivity(Intent(this, CreatePickActivity::class.java))
        }

        add_check.setOnClickListener {
            var checkBean: PickBillMainBean<UnPickBillBean>? = null
            adapter?.showList?.forEach {
                if (it is BaseMultisteBean<*> && (it as PickBillMainBean<*>).status == 1) {
                    checkBean = it as PickBillMainBean<UnPickBillBean>
                }
            }
            if (checkBean == null) {
                DialogTool.Build(this)
                        .setContentType(ContentType.STR)
                        .setContentStr("请选择取药单")
                        .setCenterButtonMsg(ClickBean("确认") {
                            DialogTool@ it.dismiss()
                        })
                        .setSize(300, 150)
                        .build()
                        ?.show()
            } else {
                var addIntent = Intent(this, PickActivity::class.java)
                addIntent.putExtra(DATA, checkBean)
                startActivity(addIntent)
            }
        }

        add_finish.setOnClickListener {
            finish()
        }
    }

    override fun initData() {
        p?.getUnPickList()
        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = PickBillMainAdapter()
        recyclerview.adapter = adapter

        p?.getRecordList()
        recyclerview2.layoutManager = LinearLayoutManager(this)
        adapter2 = PickBillRecordListAdapter()
        recyclerview2.adapter = adapter2


        adapter2?.setOnItemClickListener {

        }

        add_bill_btn.setOnClickListener {
            if (position == 0) {
                return@setOnClickListener
            }
            top1.visibility = View.VISIBLE
            top2.visibility = View.GONE
            add_record_btn.setBackgroundResource(R.drawable.item_radius_5_white)
            add_bill_btn.setBackgroundResource(R.drawable.item_radius_5_b0)
            position = 0
            recyclerview.visibility = View.VISIBLE
            recyclerview2.visibility = View.GONE
        }
        add_record_btn.setOnClickListener {
            if (position == 1) {
                return@setOnClickListener
            }
            top1.visibility = View.GONE
            top2.visibility = View.VISIBLE
            position = 1
            add_record_btn.setBackgroundResource(R.drawable.item_radius_5_b0)
            add_bill_btn.setBackgroundResource(R.drawable.item_radius_5_white)
            recyclerview.visibility = View.GONE
            recyclerview2.visibility = View.VISIBLE
        }
    }

    fun showList(list: MutableList<PickBillMainBean<UnPickBillBean>>) {
        adapter?.setData(list.toMutableList())
    }

    fun showRecordList(list: MutableList<PickBillAll>) {
        adapter2?.setData(list)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == 1) {
            if (resultCode == 1) {
                var list = data?.getBundleExtra(DATA)?.getParcelableArrayList<CreateAddBillBean>(DATA)
                LogUtil.e("123", list.toString())
                super.onActivityResult(requestCode, resultCode, data)
            }
        }
    }

    override fun onRestart() {
        super.onRestart()
        p?.getUnPickList()
        p?.getRecordList()
    }

}