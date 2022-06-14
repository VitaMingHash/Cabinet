package com.cannan.cabinet.recycle.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddFragmentMainListAdapter
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.TimeUtil

/**
 * @author Ming
 * 2022/6/14
 *
 */
class RecycleMainFragmentAdapter() :
    RecyclerView.Adapter<RecycleMainFragmentAdapter.Holder>() {
    var list: MutableList<String> = mutableListOf()
    var clickPosition = 0
    lateinit var cabinetData: CabinetData

    fun setData(list: MutableList<String>, cabinetData: CabinetData) {
        this.list.clear()
        this.list.addAll(list)
        this.cabinetData = cabinetData
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.recyclerfragment_main_item_layout2, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.tv.text = cabinetData.cabinetCodeToBean[list[position]]?.deviceName.toString()
        if (clickPosition == position) {
            holder.tv.setTextColor(ContextCompat.getColor(holder.tv.context, R.color.white))
            holder.tv.background =
                ContextCompat.getDrawable(holder.tv.context, R.drawable.cabinet_bg)
        } else {
            holder.tv.setTextColor(ContextCompat.getColor(holder.tv.context, R.color.color_262A30))
            holder.tv.background = null
        }

        holder.itemView.clickSingle {
            clickPosition = position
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
