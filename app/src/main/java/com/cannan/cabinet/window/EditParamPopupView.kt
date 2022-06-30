package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.*
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.cabinet.view.time.hour.TimeHourAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.layout_edit_param.view.*

class EditParamPopupView(
    context: Context,
    var str: String,
    var argumentMap: MutableMap<String, ArgumentBean>,
    var setTemHum: () -> Unit
) : BaseEditPopupView(context) {
    var isTemp = false
    var mDataUpdateListener: DataUpdateListener? = null

    lateinit var mTempDownEdit: EditText
    lateinit var edit_p_tem: EditText
    lateinit var edit_p_hum: EditText
    lateinit var edit_p_otime: EditText
    lateinit var mTempUpEdit: EditText
    lateinit var mHumpDownEdit: EditText
    lateinit var mHumpUpEdit: EditText
    lateinit var mTimePointEdit: TextView
    lateinit var edit_p_point_content: EditText
    lateinit var param_time_content: LinearLayout
    lateinit var mTimeAheadEdit: EditText
    lateinit var mCompanyEdit: EditText
    lateinit var mCallEdit: EditText
    lateinit var mParamEdit: EditText

    var mCurrentEdit: EditText? = null

    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_param
    }


    override fun saveEditInfo() {
        dialog.dismiss()
        var updataList = mutableListOf<ArgumentBean>()
        when (str) {
            "温度控制" -> {
                var tem = argumentMap[SYSTEM_TEM]
                tem?.value = edit_aftersale_setting_tem_ed.text.toString()
                if (tem != null) {
                    updataList.add(tem)
                }
            }

            "大门未关报警(秒)" -> {
                var tem = argumentMap[CABINET_DOOR_OPEN_TIME]
                tem?.value = edit_aftersale_cabinet_door_open_ed.text.toString()
                if (tem != null) {
                    updataList.add(tem)
                }
            }

            "温度监控" -> {
                var temup = argumentMap[WARNING_TEM_UP]
                temup?.value = mTempUpEdit.text.toString()
                var temdown = argumentMap[WARNING_TEM_DOWN]
                temdown?.value = mTempDownEdit.text.toString()
                var temtime = argumentMap[WARNING_TEM_TIME]
                temtime?.value = edit_p_tem.text.toString()
                if (temup != null) {
                    updataList.add(temup)
                }
                if (temdown != null) {
                    updataList.add(temdown)
                }
                if (temtime != null) {
                    updataList.add(temtime)
                }
            }
            "湿度监控" -> {
                var humup = argumentMap[WARNING_HUM_UP]
                humup?.value = mHumpUpEdit.text.toString()
                var humdown = argumentMap[WARNING_HUM_DOWN]
                humdown?.value = mHumpDownEdit.text.toString()
                var humtime = argumentMap[WARNING_HUM_TIME]
                humtime?.value = edit_p_hum.text.toString()
                if (humup != null) {
                    updataList.add(humup)
                }
                if (humdown != null) {
                    updataList.add(humdown)
                }
                if (humtime != null) {
                    updataList.add(humtime)
                }
            }
            "操作超时" -> {
                try {
                    if (edit_p_otime.text.toString().toInt() <= 10) {
                        ToastUtil.create(ToastType.FALSE, "时间过短", context)
                        return
                    }
                } catch (e: Exception) {
                    ToastUtil.create(ToastType.FALSE, "类型错误", context)
                    return
                }
                var funciton_time = argumentMap[WARNING_FUNCTION_TIMEOVER]
                funciton_time?.value = edit_p_otime.text.toString()
                if (funciton_time != null) {
                    updataList.add(funciton_time)
                }
            }
            "药品效期报警" -> {
                var time_ahead = argumentMap[TIME_AHEAD]
                time_ahead?.value = mTimeAheadEdit.text.toString()
                var point_ahead = argumentMap[POINT_AHEAD]
                point_ahead?.value = mTimePointEdit.text.toString()
                if (time_ahead != null) {
                    updataList.add(time_ahead)
                }
                if (point_ahead != null) {
                    updataList.add(point_ahead)
                }
            }
            "药品过期报警" -> {
                var funciton_time = argumentMap[TIME_OVER]
                funciton_time?.value = mTimePointEdit.text.toString()
                if (funciton_time != null) {
                    updataList.add(funciton_time)
                }
            }

            "公司名称" -> {
                var funciton_time = argumentMap[COMPANAY]
                funciton_time?.value = edit_p_point_content.text.toString()
                if (funciton_time != null) {
                    updataList.add(funciton_time)
                }
            }

            "售后电话" -> {
                var funciton_time = argumentMap[AFTER_SALE_CALL]
                funciton_time?.value = mCallEdit.text.toString()
                if (funciton_time != null) {
                    updataList.add(funciton_time)
                }
            }

            "视频信息" -> {
                val name = argumentMap[CAMERA_NAME]
                val ip = argumentMap[CAMERA_IP]
                val port = argumentMap[CAMERA_PORT]
                val username = argumentMap[CAMERA_USERNAME]
                val pwd = argumentMap[CAMERA_PWD]
                name?.value = edit_aftersale_ip_name.text.toString()
                ip?.value = edit_aftersale_ip.text.toString()
                port?.value = edit_aftersale_ip_port.text.toString()
                username?.value = edit_aftersale_ip_username.text.toString()
                pwd?.value = edit_aftersale_ip_pwd.text.toString()
                if (name != null) {
                    updataList.add(name)
                }
                if (ip != null) {
                    updataList.add(ip)
                }
                if (port != null) {
                    updataList.add(port)
                }
                if (username != null) {
                    updataList.add(username)
                }
                if (pwd != null) {
                    updataList.add(pwd)
                }
            }

            "回收上限" -> {
                var tem = argumentMap[RECYCLE_MUN_WARNING]
                tem?.value = edit_aftersale_recycle_num_ed.text.toString()
                if (tem != null) {
                    updataList.add(tem)
                }
            }
        }
        if (updataList.isNotEmpty()) {
            Pool.instance.schedule {
                Bs.instance.getArgumentDao().update(updataList)
                if (str == "温湿度设置") {
                    setTemHum.invoke()
                }
            }
        }
    }

    override fun getTitle(): String {
        return "编辑参数"
    }

//    override fun isSaveEnable(): Boolean {
//        return true
////        if (mCurrentEdit == null) {
////            return false
////        }
////        return !isEmpty(mCurrentEdit!!)
//    }


    fun isEmpty(edit: EditText): Boolean {
        return TextUtils.isEmpty(edit.text)

    }

    override fun initView() {
        LogUtil.e("1111", str)
        save_tv?.isEnabled = true
        val paramContainer: View = findViewById(R.id.edit_param_container)
        mParamEdit = findViewById(R.id.edit_param)
        val tempContainer: View = findViewById(R.id.param_temp_container)
        mTempUpEdit = findViewById(R.id.edit_temp_up)
        mTempDownEdit = findViewById(R.id.edit_temp_down)
        val humpContainer: View = findViewById(R.id.param_hum_container)
        val time_p: View = findViewById(R.id.param_time_p_container)
        edit_p_tem = findViewById<EditText>(R.id.edit_p_point_tem)
        edit_p_hum = findViewById<EditText>(R.id.edit_p_point_hum)
        edit_p_otime = findViewById<EditText>(R.id.edit_p_point_otime)
        val time_title = findViewById<TextView>(R.id.time_title)
        mHumpUpEdit = findViewById(R.id.edit_hum_up)
        mHumpDownEdit = findViewById(R.id.edit_hum_down)


        val timePointCotainer: View = findViewById(R.id.param_time_point_container)
        mTimePointEdit = findViewById(R.id.edit_time_point)
        edit_p_point_content = findViewById(R.id.edit_p_point_content)
        param_time_content = findViewById(R.id.param_time_content)
        val timeAheadCotainer: View = findViewById(R.id.param_time_adhead_container)
        mTimeAheadEdit = findViewById(R.id.edit_time_ahead)
        val companyContainer: View = findViewById(R.id.param_company_container)
        mCompanyEdit = findViewById(R.id.edit_company)
        val callContainer: View = findViewById(R.id.param_aftersale_call_container)
        mCallEdit = findViewById(R.id.edit_aftersale_call)


        when (str) {
            "温度控制" -> {
                param_aftersale_setting_tem_ll.visibility = View.VISIBLE
                edit_aftersale_setting_tem_ed.setText(argumentMap[SYSTEM_TEM]?.value)
            }

            "大门未关报警(秒)" -> {
                param_aftersale_cabinet_door_open_ll.visibility = View.VISIBLE
                edit_aftersale_cabinet_door_open_ed.setText(argumentMap[CABINET_DOOR_OPEN_TIME]?.value)
            }

            "温度监控" -> {
                tempContainer.visibility = View.VISIBLE
                mTempUpEdit.setText(argumentMap[WARNING_TEM_UP]?.value)
                mTempDownEdit.setText(argumentMap[WARNING_TEM_DOWN]?.value)
                time_p.visibility = View.VISIBLE
                edit_p_tem.visibility = View.VISIBLE
                edit_p_hum.visibility = View.GONE
                edit_p_otime.visibility = View.GONE
                edit_p_tem.setText(argumentMap[WARNING_TEM_TIME]?.value)
            }

            "湿度监控" -> {
                humpContainer.visibility = View.VISIBLE
                mHumpUpEdit.setText(argumentMap[WARNING_HUM_UP]?.value)
                mHumpDownEdit.setText(argumentMap[WARNING_HUM_DOWN]?.value)
                time_p.visibility = View.VISIBLE
                edit_p_tem.visibility = View.GONE
                edit_p_hum.visibility = View.VISIBLE
                edit_p_otime.visibility = View.GONE
                edit_p_hum.setText(argumentMap[WARNING_HUM_TIME]?.value)
            }

            "操作超时" -> {
                time_p.visibility = View.VISIBLE
                time_title.text = "时间(秒)"
                edit_p_tem.visibility = View.GONE
                edit_p_hum.visibility = View.GONE
                edit_p_otime.visibility = View.VISIBLE
                edit_p_otime.setText(argumentMap[WARNING_FUNCTION_TIMEOVER]?.value)
            }

            "药品效期报警" -> {
                timeAheadCotainer.visibility = View.VISIBLE
                mTimeAheadEdit.setText(argumentMap[TIME_AHEAD]?.value)
                timePointCotainer.visibility = View.VISIBLE
                mTimePointEdit.setText(argumentMap[POINT_AHEAD]?.value)
            }

            "药品过期报警" -> {
                timePointCotainer.visibility = View.VISIBLE
                mTimePointEdit.setText(argumentMap[TIME_OVER]?.value)
            }

            "公司名称" -> {
                param_time_content.visibility = View.VISIBLE
                edit_p_point_content.setText(argumentMap[COMPANAY]?.value)
            }

            "售后电话" -> {
                callContainer.visibility = View.VISIBLE
                mCallEdit.setText(argumentMap[AFTER_SALE_CALL]?.value)
            }


            "视频信息" -> {
                param_aftersale_ip_name.visibility = View.VISIBLE
                param_aftersale_ip.visibility = View.VISIBLE
                param_aftersale_ip_port.visibility = View.VISIBLE
                param_aftersale_ip_username.visibility = View.VISIBLE
                param_aftersale_ip_pwd.visibility = View.VISIBLE

                edit_aftersale_ip_name.setText(argumentMap[CAMERA_NAME]?.value)
                edit_aftersale_ip.setText(argumentMap[CAMERA_IP]?.value)
                edit_aftersale_ip_port.setText(argumentMap[CAMERA_PORT]?.value)
                edit_aftersale_ip_username.setText(argumentMap[CAMERA_USERNAME]?.value)
                edit_aftersale_ip_pwd.setText(argumentMap[CAMERA_PWD]?.value)
            }

            "回收上限" -> {
                param_aftersale_recycle_num_ll.visibility = View.VISIBLE
                edit_aftersale_recycle_num_ed.setText(argumentMap[RECYCLE_MUN_WARNING]?.value)
            }
        }

        mTimePointEdit.clickSingle {
            var time = ""
            when (str) {
                "药品效期报警" -> {
                    time = argumentMap[POINT_AHEAD]?.value.toString()
                }
                "药品过期报警" -> {
                    time = argumentMap[TIME_OVER]?.value.toString()
                }
            }
            if (time != "" && time != "null") {
                var h = time!!.split(":")[0]
                var m = time!!.split(":")[1]
                TimeHourAlertUtil.create(context) {
                    mTimePointEdit.text = "${it[0]}:${it[1]}"
                }.setTime(h, m).show()
            }
        }


//        mParam?.let {
//            when (it.key) {
//                WARNING_TEM_UP, WARNING_TEM_DOWN
//                -> {
//                    isTemp = true
//                    if (it.key == WARNING_TEM_UP) {
//                        mCurrentEdit = mTempUpEdit
////                        mTempUpEdit.isEnabled = true
////                        mTempDownEdit.isEnabled = false
//                    } else {
//                        mCurrentEdit = mTempDownEdit
////                        mTempDownEdit.isEnabled = true
////                        mTempUpEdit.isEnabled = false
//                    }
//                    tempContainer.visibility = View.VISIBLE
//                }
//                TIME_POINT -> {
//                    mCurrentEdit = mTimePointEdit
//                    timePointCotainer.visibility = View.VISIBLE
//                }
//
//                TIME_AHEAD -> {
//                    mCurrentEdit = mTimeAheadEdit
//                    timeAheadCotainer.visibility = View.VISIBLE
//                }
//                COMPANAY -> {
//                    mCurrentEdit = mCompanyEdit
//                    companyContainer.visibility = View.VISIBLE
//                }
//                AFTER_SALE_CALL -> {
//                    mCurrentEdit = mCallEdit
//                    callContainer.visibility = View.VISIBLE
//                }
//                else -> {
//                    mCurrentEdit = mParamEdit
//                    paramContainer.visibility = View.VISIBLE
//                }
//            }
//        }
//        mCurrentEdit?.setText(mParam?.value ?: "")
//        mCurrentEdit?.addTextChangedListener(this)
    }
}