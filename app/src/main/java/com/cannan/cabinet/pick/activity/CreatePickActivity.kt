package com.cannan.cabinet.pick.activity

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.pick.adapter.CreatePickAdapter
import com.cannan.cabinet.pick.bean.CreatePickBean
import com.cannan.cabinet.pick.presenter.CreatePickPresenter
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.lib.clickSingle
import com.cannan.lib.fd
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView
import kotlinx.android.synthetic.main.activity_create_add_bill.*
import kotlinx.android.synthetic.main.activity_create_pick.*

class CreatePickActivity : BaseMVPActivity<CreatePickPresenter>() {
    lateinit var adapter: CreatePickAdapter
    lateinit var drugSet: MutableSet<String>
    lateinit var drugToBeanMap: MutableMap<String, DrugBean>
    lateinit var drugToNumMap: MutableMap<String, Int>

    override fun getLayoutId(): Int {
        return R.layout.activity_create_pick
    }

    override fun initView() {
        add.clickSingle {
            add(add)
        }
        del.clickSingle {
            adapter.list.fd({
                it.checked
            },{
                adapter.list.removeAll(it)
            })
            adapter.notifyDataSetChanged()
        }
        ok.clickSingle {
            p?.createUnPickBill()
        }
    }

    override fun initData() {
        p?.getDrugList()


        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = CreatePickAdapter(this)
        recyclerview.adapter = adapter
    }

    private fun add(view: View) {
        BubbleWindow.Builder(this)
                .apply {
                    drugSet.forEach {
                        val bean = drugToBeanMap[it]
                        this.setItemView(TextItemView(this@CreatePickActivity, it, "${bean?.name} ${bean?.kind?.toKind()} ${bean?.unit?.toUnit()}"))
                    }
                }
                .setOnItemClick { tag, i, bubbleWindow ->
                    var bean = CreatePickBean()
                    bean.kind = drugToBeanMap[tag]!!.kind
                    bean.unit = drugToBeanMap[tag]!!.unit
                    bean.name = drugToBeanMap[tag]!!.name
                    bean.drugCode = drugToBeanMap[tag]!!.drugCode
                    adapter.list.add(bean)
                    adapter.notifyDataSetChanged()
                    bubbleWindow.dismiss()
                }
                .setDirection(Direction.TOP)
                .build()
                .show(view)
    }

    fun initList(drugSet: MutableSet<String>, drugToBeanMap: MutableMap<String, DrugBean>, drugToNumMap: MutableMap<String, Int>) {
        this.drugToNumMap = drugToNumMap
        this.drugToBeanMap = drugToBeanMap
        this.drugSet = drugSet
        LogUtil.e("111",drugToNumMap)
    }


}


