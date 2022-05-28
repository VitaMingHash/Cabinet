package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.KIND
import com.cannan.cabinet.R
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.DrugBean

/**
 * @author Ming
 * 2022/5/10
 *
 */
class DrugFragmentAdapter : RecyclerView.Adapter<DrugFragmentAdapter.Holder>() {
    var list: MutableList<DrugBean> = mutableListOf()
    var parameterData = ParameterData()

    fun setData(list: MutableList<DrugBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrugFragmentAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.drug_fragment_item, parent, false))
    }

    override fun onBindViewHolder(holder: DrugFragmentAdapter.Holder, position: Int) {
        holder.id.text = list[position].id.toString()
        holder.code.text = list[position].drugCode
        holder.name.text = list[position].name
//        holder.type.text = parameterData.valueToParameterMapIntMap[KIND]?.get(list[position].kind)?.key
        holder.weight.text = list[position].weight.toString()
//        holder.unit.text = parameterData.valueToParameterMapIntMap[UNIT]?.get(list[position].unit)?.key
        holder.status.text = list[position].status.toString()
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var id = itemView.findViewById<TextView>(R.id.id)
        var code = itemView.findViewById<TextView>(R.id.code)
        var name = itemView.findViewById<TextView>(R.id.name)
        var type = itemView.findViewById<TextView>(R.id.type)
        var weight = itemView.findViewById<TextView>(R.id.weight)
        var unit = itemView.findViewById<TextView>(R.id.unit)
        var status = itemView.findViewById<TextView>(R.id.status)
    }
}