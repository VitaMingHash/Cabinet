package com.cannan.cabinet.pick.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.*
import com.cannan.cabinet.main.MainActivity
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.wbliot.smart.SmartControlEntrance
import com.wbliot.smart.bean.SmartSendInfo

/**
 * @author Ming
 * 2022/5/10
 *
 */
class StartPickDrugContentListAdapter(var click: (Int) -> Unit) : RecyclerView.Adapter<StartPickDrugContentListAdapter.Holder>() {
    var list: MutableList<CabinetBean> = mutableListOf()


    fun setData(list: MutableList<CabinetBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StartPickDrugContentListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.startcontent_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: StartPickDrugContentListAdapter.Holder, position: Int) {
        holder.tv.text = list[position].cabinetName

        if (list[position].clicked) {
            holder.tv.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.cabinet_bg)
            holder.tv.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
        } else {
            holder.tv.background = null
            holder.tv.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.color_262A30))
        }
        holder.tv.setOnClickListener {
            if (list[position].clicked) {
                return@setOnClickListener
            }
            list.forEach {
                it.clicked = false
            }
            list[position].clicked = true
            click.invoke(position)
            notifyDataSetChanged()
        }


    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tv = itemView.findViewById<TextView>(R.id.tv)
    }
}