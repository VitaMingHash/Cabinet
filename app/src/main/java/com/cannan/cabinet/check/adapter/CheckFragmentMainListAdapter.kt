package com.cannan.cabinet.check.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddCabinetBean
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.lib.clickSingle

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CheckFragmentMainListAdapter(var onClick: (String, CabinetBean) -> Unit) : RecyclerView.Adapter<CheckFragmentMainListAdapter.Holder>() {
    var list: MutableList<CabinetBean> = mutableListOf()

    fun setData(list: MutableList<CabinetBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CheckFragmentMainListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.checkfragment_main_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: CheckFragmentMainListAdapter.Holder, position: Int) {
        holder.cabinet_name.text = list[position].deviceName
        holder.itemView.clickSingle {
            onClick.invoke(list[position].deviceName, list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var cabinet_name = itemView.findViewById<TextView>(R.id.cabinet_name)
    }
}
