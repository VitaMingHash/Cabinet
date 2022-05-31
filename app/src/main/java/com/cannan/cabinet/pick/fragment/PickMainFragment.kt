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
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.AddBillActivity
import com.cannan.cabinet.add.activity.AddBillDetailActivity
import com.cannan.cabinet.add.activity.AddBillRecordDetailActivity
import com.cannan.cabinet.add.adapter.AddBillGridAdapter
import com.cannan.cabinet.add.adapter.AddFragmentMainListAdapter
import com.cannan.cabinet.add.adapter.AddFragmentMainRecordListAdapter
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.add.presenter.AddMainPresenter
import com.cannan.cabinet.add.presenter.AddPresenter
import com.cannan.cabinet.login.fragment.LoginFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pick.activity.PickBillActivity
import com.cannan.cabinet.pick.activity.PickBillDetailActivity
import com.cannan.cabinet.pick.activity.PickBillRecordDetailActivity
import com.cannan.cabinet.pick.adapter.PickFragmentMainListAdapter
import com.cannan.cabinet.pick.adapter.PickFragmentMainRecordListAdapter
import com.cannan.cabinet.pick.presenter.PickMainPresenter
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnPickBillAll
import com.cannan.lib.framework.BaseMVPFragment
import kotlinx.android.synthetic.main.fragment_add_main.*
import kotlinx.android.synthetic.main.fragment_pick_main.*
import kotlinx.android.synthetic.main.fragment_pick_main.content1
import kotlinx.android.synthetic.main.fragment_pick_main.content2
import kotlinx.android.synthetic.main.fragment_pick_main.directAdd
import kotlinx.android.synthetic.main.fragment_pick_main.ll1
import kotlinx.android.synthetic.main.fragment_pick_main.ll2
import kotlinx.android.synthetic.main.fragment_pick_main.recycler_add

/**
 * @author Ming
 * 2022/5/20
 *
 */
class PickMainFragment : BaseMVPFragment<PickMainPresenter>() {
    var clicked = 1
    lateinit var adapter: PickFragmentMainListAdapter
    lateinit var adapter2: PickFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_pick_main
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

        pick_bill.setOnClickListener {
            activity?.startActivity(Intent(activity, PickBillActivity::class.java))
        }

        directAdd.setOnClickListener {
            (activity as MainActivity).showFragment(StartAddFragment(null))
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
        adapter.setData(list.toMutableList(), map)
    }

    fun showPickedBill(list: List<UnPickBillAll>, map: MutableMap<String, DrugBean>) {
        adapter2.setData(list.toMutableList(), map)
    }

}