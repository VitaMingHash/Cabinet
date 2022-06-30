package com.cannan.cabinet.check.fragment

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.check.adapter.CheckFragmentMainListAdapter
import com.cannan.cabinet.check.adapter.CheckFragmentMainRecordListAdapter
import com.cannan.cabinet.check.presenter.CheckMainPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.CheckDrugBean
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.fragment_add_main.*
import kotlinx.android.synthetic.main.fragment_check_main.*
import kotlinx.android.synthetic.main.fragment_check_main.back
import kotlinx.android.synthetic.main.fragment_check_main.content1
import kotlinx.android.synthetic.main.fragment_check_main.content2
import kotlinx.android.synthetic.main.fragment_check_main.ll1
import kotlinx.android.synthetic.main.fragment_check_main.ll2
import kotlinx.android.synthetic.main.fragment_check_main.recycler_record_add

/**
 * @author Ming
 * 2022/5/20
 *
 */
class CheckMainFragment : BaseMVPFragment<CheckMainPresenter>() {
    var clicked = 1
    var startTime = 0L
    lateinit var adapter: CheckFragmentMainListAdapter
    lateinit var adapter2: CheckFragmentMainRecordListAdapter

    override fun getLayoutId(): Int {
        return R.layout.fragment_check_main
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

        back.clickSingle {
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
        if (list.isEmpty()) {
            check_record_empty.visibility = View.VISIBLE
            title.visibility = View.GONE
            check_record_unempty.visibility = View.GONE
        } else {
            check_record_empty.visibility = View.GONE
            title.visibility = View.VISIBLE
            check_record_unempty.visibility = View.VISIBLE
        }
        adapter2.setData(list.toMutableList())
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
                CHECKDRUG,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }

}