package com.cannan.cabinet.add.activity

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.CreateAddBillListAdapter
import com.cannan.cabinet.add.bean.CreateAddBillBean
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.cannan.lib.utils.TimeUtil
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import kotlinx.android.synthetic.main.activity_create_add_bill.*

class CreateAddBillActivity : BaseActivity() {
    lateinit var adapter: CreateAddBillListAdapter
    lateinit var drugList: MutableList<DrugBean>
    var list = mutableListOf<CreateAddBillBean>()

    override fun getLayoutId(): Int {
        return R.layout.activity_create_add_bill
    }

    override fun initView() {

        add_bill_record_back.clickSingle {
            finish()
        }

        /**
         * 新增
         */
        create_bill_add.clickSingle {
            checkDrug(create_bill_add)
        }

        /**
         * 删除
         */
        create_bill_del.clickSingle {
            var removeList: MutableList<CreateAddBillBean> = mutableListOf()
            adapter.list.forEach {
                if (it.clicked) {
                    removeList.add(it)
                }
            }
            if (!removeList.isNullOrEmpty()) {
                adapter.list.removeAll(removeList)
                adapter.notifyDataSetChanged()
            }
        }

        /**
         * 完成
         */
        create_bill_ok.clickSingle {
            var iscommit = false
            adapter.list.forEach {
                if (it.drugCode == "" || it.kind == "" || it.name == "" || it.unit == "") {
                    iscommit = true
                    return@forEach
                }
            }
            if (iscommit) {
                DialogTool.Build(this)
                        .setContentType(ContentType.STR)
                        .setContentStr("请录入药品信息")
                        .setCenterButtonMsg(ClickBean("确认") {
                            DialogTool@ it.dismiss()
                        })
                        .setSize(300, 150)
                        .build()
                        ?.show()
            } else {
                adapter.list.forEach { bean ->
                    drugList.forEach {
                        if (bean.name == it.name && bean.kind == it.kind.toKind() && bean.unit == it.unit.toUnit()) {
                            bean.drugCode = it.drugCode
                            return@forEach
                        }
                    }
                }
                saveBill()
                finish()
            }

        }
    }

    private fun saveBill() {
        pool {
            if (adapter.list.size == 0) {
                finish()
            }
            var bean = AddBillBean(TimeUtil.getCurrentTime(), "00001", "张三", "张三", System.currentTimeMillis(), 0, System.currentTimeMillis(), 1, 0)
            Bs.instance.getAddBillDao().insert(bean)
            var unAddBillList: MutableList<UnAddBillBean> = mutableListOf()
            adapter.list.forEach {
                var unbean = UnAddBillBean(bean.addBillCode, bean.personCode, it.drugCode, it.name, it.kind.toKind(), it.unit.toUnit(), it.num, 0)
                unAddBillList.add(unbean)
            }
            Bs.instance.getUnAddBillDao().insert(unAddBillList.toMutableList())
            finish()
        }
    }


    override fun initData() {
        Bs.instance.getDrugDao().getAllDrug().observe(this@CreateAddBillActivity) {
            drugList = it.toMutableList()
            adapter = CreateAddBillListAdapter(drugList)
            create_bill_recyclerview.layoutManager = LinearLayoutManager(this)
            create_bill_recyclerview.adapter = adapter
            adapter.setData(list)
        }

    }

    private fun checkDrug(view: View) {
        BubbleWindow.Builder(this)
                .apply {
                    adapter.drugSet.forEach {
                        this.setItemView(TextItemView(this@CreateAddBillActivity, it, it))
                    }
                }
                .setOnItemClick { tag, i, bubbleWindow ->
                    var bean = CreateAddBillBean()
                    bean.name = drugList[i].name
                    bean.drugCode = drugList[i].drugCode
                    bean.kind = drugList[i].kind.toKind()
                    adapter.list.add(bean)
                    adapter.notifyDataSetChanged()
                    bubbleWindow.dismiss()
                }
                .setDirection(Direction.TOP)
                .build()
                .show(view)
    }


}