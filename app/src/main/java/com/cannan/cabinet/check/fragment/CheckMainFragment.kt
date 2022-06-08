package com.cannan.cabinet.check.fragment

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.check.adapter.CheckFragmentMainListAdapter
import com.cannan.cabinet.check.adapter.CheckFragmentMainRecordListAdapter
import com.cannan.cabinet.check.presenter.CheckMainPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.CheckDrugBean
import com.cannan.lib.framework.BaseMVPFragment
import kotlinx.android.synthetic.main.fragment_check_main.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class CheckMainFragment : BaseMVPFragment<CheckMainPresenter>() {
    var clicked = 1
    lateinit var adapter: CheckFragmentMainListAdapter
    lateinit var adapter2: CheckFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_check_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        ll1.setOnClickListener {
            if (clicked == 1) {
                return@setOnClickListener
            }
            clicked = 1
            content1.visibility = View.VISIBLE
            content2.visibility = View.GONE
            ll1.background = ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
            ll2.background = null
        }

        ll2.setOnClickListener {
            if (clicked == 2) {
                return@setOnClickListener
            }
            clicked = 2
            content1.visibility = View.GONE
            content2.visibility = View.VISIBLE
            ll1.background = null
            ll2.background = ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
        }

        back.setOnClickListener {
            activity?.onBackPressed()
        }
    }

    override fun initData() {
        var linearLayoutManager = LinearLayoutManager(activity)
        linearLayoutManager.orientation = LinearLayoutManager.HORIZONTAL
        recycler1.layoutManager = linearLayoutManager
        adapter = CheckFragmentMainListAdapter { position, it ->
            (activity as MainActivity).showFragment(DirectCheckFragment(position, it))
        }
        recycler1.adapter = adapter


        recycler_record_add.layoutManager = LinearLayoutManager(activity)
        adapter2 = CheckFragmentMainRecordListAdapter {
//            var intent = Intent(activity, AddBillRecordDetailActivity::class.java)
//            intent.putExtra(DATA, it)
//            activity?.startActivity(intent)
        }
        recycler_record_add.adapter = adapter2
        p?.getCheckedBill()
    }

    fun showCabinet(list: List<CabinetBean>) {
        adapter.setData(list.toMutableList())
    }

    fun showCheckedList(list: List<CheckDrugBean>) {
        adapter2.setData(list.toMutableList())
    }

    override fun onDestroy() {
        super.onDestroy()
        (activity as MainActivity).stopTime()
    }

}