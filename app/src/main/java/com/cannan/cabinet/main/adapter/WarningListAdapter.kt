package com.cannan.cabinet.main.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.lib.clickSingle
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/10
 *
 */
class WarningListAdapter(var onItemClick:(WarnBillBean)-> Unit) : RecyclerView.Adapter<WarningListAdapter.Holder>() {
    var list: MutableList<WarnBillBean> = mutableListOf()


    fun setData(list: MutableList<WarnBillBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.warning_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        if (list[position].status == 0) {
            holder.status.text = "未处理"
            holder.status_img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.drawable.drawer_point3))
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.color_DC5C1C))
            holder.bg.background = ContextCompat.getDrawable(holder.itemView.context,R.drawable.item_radius_10_white_2_dc5c1c)
        } else {
            holder.status.text = "已处理"
            holder.status_img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.drawable.drawer_point2))
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.color_27C777))
            holder.bg.background = ContextCompat.getDrawable(holder.itemView.context,R.drawable.item_radius_10_white_2_27c777)
        }
        holder.time.text = TimeUtil.getYMDHms(list[position].createTime)
        holder.detail.text = Constant.getWarningType(list[position].type)
        holder.itemView.clickSingle {
            onItemClick.invoke(list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var status_img = itemView.findViewById<ImageView>(R.id.status_img)
        var status = itemView.findViewById<TextView>(R.id.status)
        var time = itemView.findViewById<TextView>(R.id.time)
        var detail = itemView.findViewById<TextView>(R.id.detail)
        var bg = itemView.findViewById<LinearLayout>(R.id.bg)
    }
}