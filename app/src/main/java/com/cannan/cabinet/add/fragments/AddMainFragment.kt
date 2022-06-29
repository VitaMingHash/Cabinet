package com.cannan.cabinet.add.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.activity.AddBillActivity
import com.cannan.cabinet.add.activity.AddBillDetailActivity
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddBillGridAdapter
import com.cannan.cabinet.add.adapter.AddFragmentMainListAdapter
import com.cannan.cabinet.add.adapter.AddFragmentMainRecordListAdapter
import com.cannan.cabinet.add.presenter.AddMainPresenter
import com.cannan.cabinet.add.presenter.AddPresenter
import com.cannan.lib.clickSingle
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.log
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_add_bill.*
import kotlinx.android.synthetic.main.fragment_add_main.*
import kotlinx.android.synthetic.main.fragment_add_main.add_bill

/**
 * @author Ming
 * 2022/5/20
 *
 */
class AddMainFragment : BaseMVPFragment<AddMainPresenter>() {
    var clicked = 1
    var startTime = 0L
    lateinit var adapter: AddFragmentMainListAdapter
    lateinit var adapter2: AddFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_add_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        createLog()
        startTime = System.currentTimeMillis()
        ll1.clickSingle {
            if (clicked == 1) {
                return@clickSingle
            }
            clicked = 1
            content1.visibility = View.VISIBLE
            content2.visibility = View.GONE
            ll1.background = ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
            ll2.background = null
        }

        ll2.clickSingle {
            if (clicked == 2) {
                return@clickSingle
            }
            clicked = 2
            content1.visibility = View.GONE
            content2.visibility = View.VISIBLE
            ll1.background = null
            ll2.background = ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
        }

        add_bill.clickSingle {
            activity?.startActivity(Intent(activity, AddBillActivity::class.java))
        }

        directAdd.clickSingle {
            (activity as MainActivity).showFragment(DirectAddFragment())
        }

        back.clickSingle {
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        recycler_add.layoutManager = LinearLayoutManager(activity)
        adapter = AddFragmentMainListAdapter {
            var intent = Intent(activity, AddBillDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_add.adapter = adapter


        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter2 = AddFragmentMainRecordListAdapter {
            var intent = Intent(activity, AddBillRecordDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_record_add.adapter = adapter2
        p?.getAddBill()
    }

    fun showAddBill(list: List<UnAddBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            add_empty.visibility = View.VISIBLE
            add_unempty.visibility = View.GONE
            title1.visibility = View.GONE
        } else {
            add_empty.visibility = View.GONE
            add_unempty.visibility = View.VISIBLE
            title1.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList(), map)
    }

    fun showAddedBill(list: List<UnAddBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            add_record_empty.visibility = View.VISIBLE
            add_record_unempty.visibility = View.GONE
            title2.visibility = View.GONE
        } else {
            add_record_empty.visibility = View.GONE
            add_record_unempty.visibility = View.VISIBLE
            title2.visibility = View.VISIBLE
        }
        adapter2.setData(list.toMutableList(), map)
    }

    override fun onDestroy() {
        super.onDestroy()
        (activity as MainActivity).stopTime()
    }


    private fun createLog() {
        pool {
            var logBean = LogBean(
                MainActivity.userBean?.codeName.toString(),
                MainActivity.userBean?.userName.toString(),
                ADDDRUG,
                System.currentTimeMillis(),
                System.currentTimeMillis()
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }
}