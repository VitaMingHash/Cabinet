package com.cannan.cabinet.add.adapter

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
class AddActivityListAdapter : RecyclerView.Adapter<AddActivityListAdapter.Holder>() {
    var list: MutableList<PutAddBean> = mutableListOf()


    fun setData(list: MutableList<PutAddBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddActivityListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.addactivity_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: AddActivityListAdapter.Holder, position: Int) {
        holder.position.text = (position + 1).toString()
        holder.drugCode.text = list[position].drugCode
        holder.name.text = list[position].name
        holder.kind.text = list[position].kind.toKind()
        holder.unit.text = list[position].unit.toUnit()
        holder.num.text = list[position].num.toString()
        holder.location.text = list[position].position
        holder.status.text = list[position].status

        holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, com.cannan.lib.R.color.color_white))
        if (list[position].status == "未完成") {
            if (list[position].checked) {
                holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, com.cannan.lib.R.color.color_00FFCC))
            } else {
                holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, com.cannan.lib.R.color.color_white))
            }
            holder.itemView.clickSingle {
                if (list[position].checked) {
                    list[position].checked = false
                } else {
                    list.forEach {
                        it.checked = false
                    }
                    list[position].checked = true
                }
                notifyDataSetChanged()
            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var drugCode = itemView.findViewById<TextView>(R.id.drugCode)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var unit = itemView.findViewById<TextView>(R.id.unit)
        var num = itemView.findViewById<TextView>(R.id.num)
        var location = itemView.findViewById<TextView>(R.id.location)
        var status = itemView.findViewById<TextView>(R.id.status)
    }
}