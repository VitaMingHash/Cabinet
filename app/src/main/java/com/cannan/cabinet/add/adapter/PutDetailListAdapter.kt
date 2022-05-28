package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.*
import com.cannan.lib.toKind
import com.cannan.lib.toUnit

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PutDetailListAdapter(var putAddBean: PutDetailListBean) : RecyclerView.Adapter<PutDetailListAdapter.Holder>() {
    var list: MutableList<PutDetailBean> = mutableListOf()


    fun setData(list: MutableList<PutDetailBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PutDetailListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.putdetail_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: PutDetailListAdapter.Holder, position: Int) {
        holder.position.text = (position + 1).toString()
        holder.drugCode.text = putAddBean.drugCode
        holder.name.text = putAddBean.name
        holder.kind.text = putAddBean.kind.toKind()
        holder.unit.text = putAddBean.kind.toUnit()
        holder.num.text = list[position].num.toString()
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = list[position].factory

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
        var batch = itemView.findViewById<TextView>(R.id.batch)
        var validity = itemView.findViewById<TextView>(R.id.validity)
        var factory = itemView.findViewById<TextView>(R.id.factory)
    }
}