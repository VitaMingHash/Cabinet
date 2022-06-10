package com.cannan.cabinet.main.activity

import android.view.Gravity
import android.view.WindowManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.add.adapter.AddBillGridAdapter
import com.cannan.cabinet.add.adapter.VerifyAdapter
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.add.fragments.StartAddFragment
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil
import kotlinx.android.synthetic.main.activity_change_pwd.*
import org.greenrobot.eventbus.EventBus

class ChangePwdActivity : BaseActivity() {
    lateinit var adapter: VerifyAdapter
    lateinit var gridBeanList: GridBeanList
    lateinit var drawerBean: DrawerBean
    var position: Int = -1
    var unAddBillBean: UnAddBillBean? = null

    override fun getLayoutId(): Int {
        return R.layout.activity_change_pwd
    }

    override fun initView() {
        close.clickSingle {
            finish()
        }
        save.clickSingle {
            if (edit1.text.toString() != MainActivity.userBean?.pwd) {
                toastTrue("密码错误")
            } else if (edit1.text.toString() == "" || edit2.text.toString() == "" || edit3.text.toString() == "") {
                toastTrue("输入内容不能为空")
            } else if (edit2.text.toString() != edit3.text.toString()) {
                toastTrue("密码不相同")
            } else {
                save(edit2.text.toString())
            }
        }
    }

    override fun initData() {
        changeWindow()
    }

    private fun changeWindow() {
        var win = this.window
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.RIGHT
        win.setAttributes(lp)
    }

    private fun save(newpwd: String) {
        var userBean = MainActivity.userBean
        if (userBean != null) {
            userBean?.pwd = newpwd
            pool {
                Bs.instance.getUserDao().update(userBean)
                finish()
            }
        } else {
            finish()
        }
    }
}