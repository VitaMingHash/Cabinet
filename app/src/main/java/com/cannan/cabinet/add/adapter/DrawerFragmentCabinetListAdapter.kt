package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.DrawerFragmentCabinetBean
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.TimeUtil
import com.cannan.lib.view.bubblewindow.OnItemClick

/**
 * @author Ming
 * 2022/5/10
 *
 */
class DrawerFragmentCabinetListAdapter() : RecyclerView.Adapter<DrawerFragmentCabinetListAdapter.Holder>() {
    var list: MutableList<DrawerFragmentCabinetBean> = mutableListOf()

    fun setData(list: MutableList<DrawerFragmentCabinetBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrawerFragmentCabinetListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.cabinet_fragment_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: DrawerFragmentCabinetListAdapter.Holder, position: Int) {
        holder.name.text = list[position].name
        if (list[position].num != 0) {
            when (list[position].num) {
                1 -> {
                    setChecked(holder.tv1)
                }
                2 -> {
                    setChecked(holder.tv2)
                }
                3 -> {
                    setChecked(holder.tv3)
                }
                4 -> {
                    setChecked(holder.tv4)
                }
                5 -> {
                    setChecked(holder.tv5)
                }
                6 -> {
                    setChecked(holder.tv6)
                }
            }
        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tv1 = itemView.findViewById<TextView>(R.id.tv1)
        var tv2 = itemView.findViewById<TextView>(R.id.tv2)
        var tv3 = itemView.findViewById<TextView>(R.id.tv3)
        var tv4 = itemView.findViewById<TextView>(R.id.tv4)
        var tv5 = itemView.findViewById<TextView>(R.id.tv5)
        var tv6 = itemView.findViewById<TextView>(R.id.tv6)
        var name = itemView.findViewById<TextView>(R.id.name)
    }

    fun setChecked(view: TextView) {
        view.background = ContextCompat.getDrawable(view.context, R.drawable.item_radius_2_297ff9)
        view.setTextColor(ContextCompat.getColor(view.context, R.color.white))
    }
}
