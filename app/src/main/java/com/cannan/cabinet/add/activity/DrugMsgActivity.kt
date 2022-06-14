package com.cannan.cabinet.add.activity

import android.content.Intent
import android.view.Gravity
import android.view.WindowManager
import com.cannan.cabinet.*
import com.cannan.cabinet.Constant.Companion.getPostType
import com.cannan.cabinet.add.bean.VerifyBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.dao.ParameterDao
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.cabinet.view.time.day.TimeDayAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import kotlinx.android.synthetic.main.activity_drugmsg.*

class DrugMsgActivity : BaseActivity() {
    var type: Int = 0
    var clickPosition = 0
    var year = ""
    var month = ""
    var day = ""
    lateinit var parameterList: List<ParameterBean>

    override fun getLayoutId(): Int? {
        return R.layout.activity_drugmsg
    }

    override fun initView() {
        validityEd.text = "请选择日期"
        validityEd.setOnClickListener {
            if (year == "" && month == "" && day == "") {
                TimeDayAlertUtil.create(this) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    validityEd.text = "${year}-${month}-${day}"
                }.show()
            } else {
                TimeDayAlertUtil.create(this) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    validityEd.text = "${year}-${month}-${day}"
                }.setTime(year, month, day).show()
            }

        }

        close.clickSingle {
            fail()
        }

        ok.clickSingle {
            if (validityEd.text == "请选择日期") {
                ToastUtil.create(ToastType.FALSE, "请选择日期", this)
                return@clickSingle
            }
            if (batchEd.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入批号", this)
                return@clickSingle
            }
            if (factoryEd.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入生产厂家", this)
                return@clickSingle
            }
            success()
        }

        choice_factory.setOnClickListener {
            if (!::parameterList.isInitialized || parameterList.isEmpty()) {
                return@setOnClickListener
            }
            var alert = AlertCheckUtil.Builder(this)
                .setCheckedPosition(clickPosition)
                .hideDimAmount(true)
                .apply {
                    parameterList.forEach {
                        this.addItem(it.key)
                    }
                }
                .setOnItemClickListener { s, i, alertDialog ->
                    factoryEd.setText(s)
                    clickPosition = i
                    alertDialog.dismiss()
                }
                .build(it)
            alert.show()
        }
    }

    private fun fail() {
        var intent = Intent()
        setResult(OPEN_DRAWER, intent)
        finish()
    }

    private fun success() {
        if (::parameterList.isInitialized && parameterList.isNotEmpty()) {
            parameterList.toMutableList().fc({
                it.key == factoryEd.text.toString()
            }, {
                return@fc
            }, {
                pool {
                    var parameterBean = ParameterBean(
                        factoryEd.text.toString(),
                        0,
                        factoryEd.text.toString(),
                        getPostType().get(FACTORY)!!,
                        1,
                        true
                    )
                    Bs.instance.getParameterDao().insert(parameterBean)
                }
            })
        }


        var intent = Intent()
        intent.putExtra("batch", batchEd.text.toString())
        intent.putExtra("validity", validityEd.text.toString())
        intent.putExtra("factory", factoryEd.text.toString())
        if (type == 1) {
            intent.putExtra("type", type)
        }
        setResult(PUT, intent)
        finish()
    }

    override fun initData() {
        getFactory()
        type = intent.getIntExtra("type", 0)
        var win = this.window
        win.setDimAmount(0f)
        win.getDecorView().setPadding(0, 0, 0, 0);
        var lp: WindowManager.LayoutParams = win.getAttributes();
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.RIGHT;
        win.setAttributes(lp);
    }


    fun getFactory() {
        pool {
            parameterList =
                Bs.instance.getParameterDao().getByKeyValue(getPostType().get(FACTORY)!!)
        }
    }
}