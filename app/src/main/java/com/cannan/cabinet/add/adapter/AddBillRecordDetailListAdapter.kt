package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddBillDetailBean

/**
 * @author Ming
 * 2022/5/10
 *
 */
class AddBillRecordDetailListAdapter : RecyclerView.Adapter<AddBillRecordDetailListAdapter.Holder>() {
    var list: MutableList<AddBillDetailBean> = mutableListOf()


    fun setData(list: MutableList<AddBillDetailBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddBillRecordDetailListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.addbillrecorddetail_layout, parent, false))
    }

    override fun onBindViewHolder(holder: AddBillRecordDetailListAdapter.Holder, position: Int) {
        holder.position.text = (position + 1).toString()
        holder.drugCode.text = list[position].drugCode
        holder.name.text = list[position].name
        holder.kind.text = list[position].kind
        holder.unit.text = list[position].unit
        holder.num.text = list[position].num.toString()
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = list[position].factory
        holder.location.text = list[position].location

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
        var location = itemView.findViewById<TextView>(R.id.location)
    }
}