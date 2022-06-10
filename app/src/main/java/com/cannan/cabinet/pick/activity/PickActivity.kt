package com.cannan.cabinet.pick.activity

import android.content.Intent
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.DATA
import com.cannan.cabinet.R
import com.cannan.cabinet.add.activity.DrawerActivity
import com.cannan.cabinet.add.adapter.AddActivityListAdapter
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.add.presenter.AddPresenter
import com.cannan.cabinet.pick.bean.PickBillMainBean
import com.cannan.cabinet.pick.presenter.PickPresenter
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import kotlinx.android.synthetic.main.activity_add.*

class PickActivity : BaseMVPActivity<PickPresenter>() {
    lateinit var checkBean: PickBillMainBean<UnPickBillBean>
    lateinit var adapter: AddActivityListAdapter

    override fun getLayoutId(): Int {
        return R.layout.activity_pick
    }

    override fun initView() {
        var bean: PutAddBean? = null
        add_check.clickSingle {
            adapter.list.forEach {
                if (it.checked) {
                    bean = it
                    bean?.addBillCode = checkBean.addBillCode
                    bean?.cabinetName =
                            return@forEach
                }
            }
            if (bean == null) {
                DialogTool.Build(this)
                        .setContentType(ContentType.STR)
                        .setContentStr("请选择药品")
                        .setCenterButtonMsg(ClickBean("确认") {
                            DialogTool@ it.dismiss()
                        })
                        .setSize(300, 150)
                        .build()
                        ?.show()
            } else {
                var drIntent = Intent(this, DrawerActivity::class.java)
                drIntent.putExtra(DATA, bean)
                startActivityForResult(drIntent, 1)
            }
        }

        add_finish.clickSingle {
            finish()
        }
    }

    override fun initData() {
        checkBean = intent?.getSerializableExtra(DATA) as PickBillMainBean<UnPickBillBean>
        LogUtil.e("111",checkBean)
//        p?.measureDrawer(checkBean)
        add_activity_recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = AddActivityListAdapter()
        add_activity_recyclerview.adapter = adapter
    }

    fun showList(list: MutableList<PutAddBean>) {
        MainLooper.runOnUiThread {
            adapter.setData(list)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1) {
            if (resultCode == 1) {

            }
        }

    }

    override fun onRestart() {
        super.onRestart()
        p?.reload()
    }


}