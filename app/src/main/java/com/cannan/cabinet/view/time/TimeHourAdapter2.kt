package com.cannan.cabinet.view.time

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.lib.clickSingle
import com.cannan.lib.toKind
import com.cannan.lib.toUnit

/**
 * @author Ming
 * 2022/5/10
 *
 */
class TimeHourAdapter2 : RecyclerView.Adapter<TimeHourAdapter2.Holder>() {
    var show = true
    var checkedPosition = 2
    var list: MutableList<String> = mutableListOf()

    init {
        list = TimeConstant.list2
    }

    fun setData(list: MutableList<String>) {

        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_time_hour2, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.time.text = list[position]
        if (position == checkedPosition && show) {
            holder.time.setTextColor(ContextCompat.getColor(holder.time.context, R.color.color_297FF9))
        } else {
            holder.time.setTextColor(ContextCompat.getColor(holder.time.context, R.color.color_959BA3))
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var time = itemView.findViewById<TextView>(R.id.time)
    }
}