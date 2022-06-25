package com.cannan.cabinet.reback.fragment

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
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.reback.activity.RebackBillRecordDetailActivity
import com.cannan.cabinet.reback.adapter.RebackFragmentMainRecordListAdapter
import com.cannan.cabinet.reback.presenter.RebackMainPresenter
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.aop.click.ClickSingle
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import kotlinx.android.synthetic.main.fragment_reback_main.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class RebackMainFragment : BaseMVPFragment<RebackMainPresenter>() {
    var clicked = 1
    lateinit var adapter2: RebackFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_reback_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {

        add_bill.clickSingle {
            (activity as MainActivity).showFragment(DirectRebackFragment())
        }

        back.clickSingle {
            activity?.onBackPressed()
        }
        createLog()
    }

    override fun initData() {

        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter2 = RebackFragmentMainRecordListAdapter {
            var intent = Intent(activity, RebackBillRecordDetailActivity::class.java)
            intent.putExtra(DATA, it)
            activity?.startActivity(intent)
        }
        recycler_record_add.adapter = adapter2
        p?.getAddBill()
    }

    fun showAddedBill(list: List<UnAddBillAll>, map: MutableMap<String, DrugBean>) {
        if (list.isEmpty()) {
            reback_record_empty.visibility = View.VISIBLE
            reback_record_unempty.visibility = View.GONE
            title.visibility = View.GONE
        } else {
            reback_record_empty.visibility = View.GONE
            reback_record_unempty.visibility = View.VISIBLE
            title.visibility = View.VISIBLE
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
                BACKDRUG,
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }
}