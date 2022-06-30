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
import com.cannan.cabinet.add.activity.Bluetooth.toData
import com.cannan.cabinet.main.SplashActivity
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.cabinet.view.time.day.TimeDayAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import cpcl.PrinterHelper
import kotlinx.android.synthetic.main.activity_drugmsg.*
import kotlinx.android.synthetic.main.activity_drugmsgbyscan.*


class DrugMsgActivity : BaseActivity() {
    var type: Int = 0
    var clickPosition = 0
    var year = ""
    var month = ""
    var day = ""
    var qrcode = ""
    var qrcodeNum = 1
    var batch: String = ""
    var validity: String = ""
    var factory: String = ""
    lateinit var parameterList: List<ParameterBean>
    var bluetooth: Bluetooth? = null


    override fun getLayoutId(): Int? {
        return R.layout.activity_drugmsg
    }

    override fun initView() {
        validityEd.text = "请选择日期"
        validityEd.clickSingle {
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

        connectBlue.visibility = View.GONE;
        if (!PrinterHelper.IsOpened()) {
            //自动连接蓝牙打印机
            connectBlue()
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

        connectBlue.clickSingle {
            connectBlue();
        }

        print.clickSingle {
            var str1 = validityEd.text.toString();
            var str2 = batchEd.text.toString();
            var str4 = printNumEd.text.toString();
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
            str1 = str1.substring(str1.length - 2);
            if (str2.length > 2) {
                str2 = str2.substring(str2.length - 2);
            }
            qrcode = str1 + str2;

            qrcodeNum = str4.toInt();
            if (PrinterHelper.IsOpened()) {
                for (index in 1..qrcodeNum) {
                    printLabel(qrcode + (index - 1));
                }
            }

            //打码后 自动录入信息
            //success()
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
        intent.putExtra("qrcode", qrcode)
        if (type == 1) {
            intent.putExtra("type", type)
        }
        setResult(PUT, intent)
        finish()
    }

    private fun connectBlue() {
        //获取蓝牙动态权限

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.BLUETOOTH
            ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.BLUETOOTH_ADMIN
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ToastUtil.create(ToastType.FALSE, "蓝牙权限获取失败", this)
            return@connectBlue
        }
//        var intent = Intent(this, BTActivity::class.java)
//        intent.putExtra("TAG", 0);
//        startActivityForResult(intent, 0);

        bluetooth = Bluetooth.getBluetooth(this)
        bluetooth?.doDiscovery()
        bluetooth?.getData(toData { bluetoothDevice ->
            connectBT(bluetoothDevice.address);
        })
    }

    private fun printLabel(rootstring: String) {
        PrinterHelper.printAreaSize("0", "100", "100", "150", "1");
        PrinterHelper.PageWidth("400");
        PrinterHelper.Barcode(
            PrinterHelper.BARCODE,
            PrinterHelper.code128,
            "1",
            "0",
            "50",
            "0",
            "0",
            false,
            "7",
            "0",
            "5",
            rootstring
        );
        PrinterHelper.Form();
        PrinterHelper.Print();
    }

    override fun initData() {
        SplashActivity.mTts?.startSpeaking("请输入药品信息", null)
        getFactory()
        type = intent.getIntExtra("type", 0)
        batch = intent.getStringExtra("batch").toString()
        validity = intent.getStringExtra("validity").toString()
        factory = intent.getStringExtra("factory").toString()
        if (batch != null && batch != "null" && batch != "") {
            validityEd.setText(validity)
            batchEd.setText(batch)
            factoryEd.setText(factory)
        }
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

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        var strIsConnected = "";
        if (data == null)
            return;
        if (data.getStringExtra("SelectedBDAddress") == null) {
            return;
        }
        var selectedBDAddress = data.getStringExtra("SelectedBDAddress").toString();
        Log.e("error", selectedBDAddress);
        connectBT(selectedBDAddress);
        super.onActivityResult(requestCode, resultCode, data);

    }

    fun connectBT(selectedBDAddress: String) {
        if (TextUtils.isEmpty(selectedBDAddress))

            return
        val progressDialog = ProgressDialog(this)
        progressDialog.setMessage("连接")
        progressDialog.show()
        object : Thread() {
            override fun run() {
                super.run()
                try {
                    val result = PrinterHelper.portOpenBT(applicationContext, selectedBDAddress)
                    Log.e("result", selectedBDAddress)
                    runOnUiThread {
                        if (result == 0) {
                            connectBlue.visibility = View.GONE;
                            print.visibility = View.VISIBLE;
                        }
                    }
                    progressDialog.dismiss()
                } catch (e: Exception) {
                    progressDialog.dismiss()
                }
            }
        }.start()
    }
}