package com.cannan.cabinet.system.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.window.BaseEditPopupView
import com.cannan.cabinet.window.EditParamPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/10
 *
 */
class ParameterFragmentAdapter(
    var activity: MainActivity,
    var argumentMap: MutableMap<String, ArgumentBean>
) :
    RecyclerView.Adapter<ParameterFragmentAdapter.Holder>(),
    BaseEditPopupView.DataUpdateListener {
    var list: MutableList<String> = mutableListOf()

//    fun setData(list: MutableList<ArgumentBean>) {
//        this.list.clear()
//        this.list.addAll(list)
//        notifyDataSetChanged()
//    }

    fun setData(list: MutableList<String>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.layout_parameter_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.numTv.setText((position + 1).toString())
        var argument: ArgumentBean? = null
        val item = list[position]
        when (item) {
            "温度控制" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[SYSTEM_TEM_HUM_OPEN]
                argument = argumentMap[SYSTEM_TEM_HUM_OPEN]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "温度:${argumentMap[SYSTEM_TEM]?.value}"
            }

            "大门未关报警(秒)" -> {
                holder.checkBox.visibility = View.GONE
                holder.valueTv.text = argumentMap[CABINET_DOOR_OPEN_TIME]?.value
            }

            "温度监控" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[WARNING_TEM]
                argument = argumentMap[WARNING_TEM]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "温度下限:${argumentMap[WARNING_TEM_DOWN]?.value},温度上限:${argumentMap[WARNING_TEM_UP]?.value}"
            }

            "湿度监控" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[WARNING_HUM]
                argument = argumentMap[WARNING_HUM]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "湿度下限:${argumentMap[WARNING_HUM_DOWN]?.value},湿度上限:${argumentMap[WARNING_HUM_UP]?.value}"
            }

            "操作超时" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[WARNING_FUNCTION]
                argument = argumentMap[WARNING_FUNCTION]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "时间:${argumentMap[WARNING_FUNCTION_TIMEOVER]?.value}秒"
            }

            "药品效期报警" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[AHEAD]
                argument = argumentMap[AHEAD]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "提前报警天数:${argumentMap[TIME_AHEAD]?.value}天,报警时间点:${argumentMap[POINT_AHEAD]?.value}"
            }

            "药品过期报警" -> {
                holder.checkBox.visibility = View.VISIBLE
                val tem = argumentMap[OVER]
                argument = argumentMap[OVER]
                holder.checkBox.isChecked = tem?.value == "1"
                holder.valueTv.text =
                    "报警时间点:${argumentMap[TIME_OVER]?.value}"
            }

            "公司名称" -> {
                holder.checkBox.visibility = View.GONE
                holder.valueTv.text = argumentMap[COMPANAY]?.value
            }

            "售后电话" -> {
                holder.checkBox.visibility = View.GONE
                holder.valueTv.text = argumentMap[AFTER_SALE_CALL]?.value
            }

            "视频信息" -> {
                holder.checkBox.visibility = View.GONE
                val ip = argumentMap[CAMERA_IP]?.value
                val port = argumentMap[CAMERA_PORT]?.value
                holder.valueTv.text = "IP地址  $ip:$port"
            }

            "回收上限" -> {
                holder.checkBox.visibility = View.GONE
                holder.valueTv.text = argumentMap[RECYCLE_MUN_WARNING]?.value
            }
        }
        holder.keyTV.text = item
        holder.editTv.clickSingle() {
            PopManager.showEditPop(
                EditParamPopupView(
                    holder.editTv.context,
                    list[position],
                    argumentMap
                ) {
                    activity.setTemHum()
                }.apply {
                    mDataUpdateListener = this@ParameterFragmentAdapter
                })
        }

        holder.checkBox.clickSingle {
            Pool.instance.schedule {
                if (holder.checkBox.isChecked) {
                    argument?.value = "1"
                } else {
                    argument?.value = "0"
                }
                if (argument != null) {
                    LogUtil.e("刷新", argument)
                    Bs.instance.getArgumentDao().update(argument!!)
                }
            }
        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val numTv: TextView = itemView.findViewById(R.id.param_item_num)
        val keyTV: TextView = itemView.findViewById(R.id.param_item_key)
        val valueTv: TextView = itemView.findViewById(R.id.param_item_value)
        val desTv: TextView = itemView.findViewById(R.id.param_item_des)
        val checkBox: CheckBox = itemView.findViewById(R.id.param_item_cb)
        val editTv: TextView = itemView.findViewById(R.id.param_item_edit)
    }

    override fun update() {
        MainLooper.runOnUiThread {
            notifyDataSetChanged()
        }

    }
}