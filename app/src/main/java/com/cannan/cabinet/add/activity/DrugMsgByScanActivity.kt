package com.cannan.cabinet.add.activity

import android.Manifest
import android.app.ProgressDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.text.TextUtils
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import androidx.core.app.ActivityCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.Constant.Companion.getPostType
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.cabinet.view.time.day.TimeDayAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import kotlinx.android.synthetic.main.activity_drugmsgbyscan.*


class DrugMsgByScanActivity : BaseActivity() {
    var type: Int = 0
    var clickPosition = 0
    var year = ""
    var month = ""
    var day = ""
    var qrcode = ""
    lateinit var parameterList: List<ParameterBean>
    lateinit var scandata: DataBean

    override fun getLayoutId(): Int? {
        return R.layout.activity_drugmsgbyscan
    }

    override fun initView() {
        validityEdbyscan.text = "请选择日期"
        validityEdbyscan.clickSingle {
            if (year == "" && month == "" && day == "") {
                TimeDayAlertUtil.create(this) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    validityEdbyscan.text = "${year}-${month}-${day}"
                }.show()
            } else {
                TimeDayAlertUtil.create(this) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    validityEdbyscan.text = "${year}-${month}-${day}"
                }.setTime(year, month, day).show()
            }

        }

        closebyscan.clickSingle {
            fail()
        }

        okbyscan.clickSingle {
            if (validityEdbyscan.text == "请选择日期") {
                ToastUtil.create(ToastType.FALSE, "请选择日期", this)
                return@clickSingle
            }
            if (batchEdbyscan.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入批号", this)
                return@clickSingle
            }
            if (factoryEdbyscan.text.toString() == "") {
                ToastUtil.create(ToastType.FALSE, "请输入生产厂家", this)
                return@clickSingle
            }
            success()
        }





        choice_factorybyscan.setOnClickListener {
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
                    factoryEdbyscan.setText(s)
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
                it.key == factoryEdbyscan.text.toString()
            }, {
                return@fc
            }, {
                pool {
                    var parameterBean = ParameterBean(
                        factoryEdbyscan.text.toString(),
                        0,
                        factoryEdbyscan.text.toString(),
                        getPostType().get(FACTORY)!!,
                        1,
                        true
                    )
                    Bs.instance.getParameterDao().insert(parameterBean)
                }
            })
        }


        var intent = Intent()
        intent.putExtra("batchbyscan", batchEdbyscan.text.toString())
        intent.putExtra("validitybyscan", validityEdbyscan.text.toString())
        intent.putExtra("factorybyscan", factoryEdbyscan.text.toString())
        intent.putExtra("qrcode",qrcode)
        if (type == 1) {
            intent.putExtra("type", type)
        }
        setResult(PUTSCAN, intent)
        finish()
    }

    override fun initData() {
        type = intent.getIntExtra("type", 0)
        qrcode = intent.getStringExtra("qrcode").toString()
        getFactory()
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
            //扫码数据查询
            scandata = Bs.instance.getDataDao().getDataByQrcode(qrcode)
            validityEdbyscan.setText(scandata.validity)
            batchEdbyscan.setText(scandata.batch)
            factoryEdbyscan.setText(scandata.factory)
        }
    }
}