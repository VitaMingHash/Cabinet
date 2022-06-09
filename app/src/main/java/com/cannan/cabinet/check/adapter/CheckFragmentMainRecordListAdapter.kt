package com.cannan.cabinet.check.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.CheckDrugBean
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CheckFragmentMainRecordListAdapter(var onClick: (CheckDrugBean) -> Unit) : RecyclerView.Adapter<CheckFragmentMainRecordListAdapter.Holder>() {
    var list: MutableList<CheckDrugBean> = mutableListOf()

    fun setData(list: MutableList<CheckDrugBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CheckFragmentMainRecordListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.check_fragment_main_item_layout2, parent, false))
    }

    override fun onBindViewHolder(holder: CheckFragmentMainRecordListAdapter.Holder, position: Int) {
        holder.position.text = (position + 1).toString()
        holder.time.text = TimeUtil.getYMD(list[position].createTime)
        holder.name.text = list[position].personName
        holder.cabinetname.text = list[position].cabinetName
        if (list[position].result == 1) {
            holder.img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.drawable.drawer_point2))
            holder.result.text = "正常"
            holder.result.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.color_27C777))
        } else {
            holder.img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.drawable.drawer_point3))
            holder.result.text = "异常"
            holder.result.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.color_DC5C1C))
        }
        holder.itemView.clickSingle {
            onClick.invoke(list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var time = itemView.findViewById<TextView>(R.id.time)
        var name = itemView.findViewById<TextView>(R.id.name)
        var cabinetname = itemView.findViewById<TextView>(R.id.cabinetname)
        var img = itemView.findViewById<ImageView>(R.id.img)
        var result = itemView.findViewById<TextView>(R.id.result)
    }
}
