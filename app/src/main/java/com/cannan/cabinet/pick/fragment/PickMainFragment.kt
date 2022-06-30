package com.cannan.cabinet.pick.fragment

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
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.activity.PickBillActivity
import com.cannan.cabinet.pick.activity.PickBillDetailActivity
import com.cannan.cabinet.pick.activity.PickBillRecordDetailActivity
import com.cannan.cabinet.pick.adapter.PickFragmentMainListAdapter
import com.cannan.cabinet.pick.adapter.PickFragmentMainRecordListAdapter
import com.cannan.cabinet.pick.presenter.PickMainPresenter
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import kotlinx.android.synthetic.main.fragment_pick_main.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class PickMainFragment : BaseMVPFragment<PickMainPresenter>() {
    var clicked = 1
    var startTime = 0L
    lateinit var adapter: PickFragmentMainListAdapter
    lateinit var adapter2: PickFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_pick_main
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

        pick_bill.clickSingle {
            activity?.startActivity(Intent(activity, PickBillActivity::class.java))
        }

        directAdd.clickSingle {

            (activity as MainActivity).showFragment(DirectPickFragment())
        }

        back.clickSingle {
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        recycler_add.layoutManager = LinearLayoutManager(activity)
        adapter = PickFragmentMainListAdapter {
            var intent = Intent(activity, PickBillDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_add.adapter = adapter

        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter2 = PickFragmentMainRecordListAdapter {
            var intent = Intent(activity, PickBillRecordDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_record_add.adapter = adapter2
        p?.getAddBill()
    }

    fun showPickBillList(list: List<UnPickBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            pick_empty.visibility = View.VISIBLE
            pick_unempty.visibility = View.GONE
            title1.visibility = View.GONE
        } else {
            pick_empty.visibility = View.GONE
            pick_unempty.visibility = View.VISIBLE
            title1.visibility = View.VISIBLE
        }
        adapter.setData(list.toMutableList(), map)
    }

    fun showPickedBill(list: List<UnPickBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            pick_record_empty.visibility = View.VISIBLE
            pick_record_unempty.visibility = View.GONE
            title2.visibility = View.GONE
        } else {
            pick_record_empty.visibility = View.GONE
            pick_record_unempty.visibility = View.VISIBLE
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
                MainActivity.userBean?.userName.toString(),
                MainActivity.userBean?.codeName.toString(),
                PICKDRUG,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }

}