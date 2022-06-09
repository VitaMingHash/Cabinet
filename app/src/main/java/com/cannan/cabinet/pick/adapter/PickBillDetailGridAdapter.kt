package com.cannan.cabinet.pick.adapter

import android.annotation.SuppressLint
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.KIND
import com.cannan.cabinet.R
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.room.bean.UnPickBillBean

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PickBillDetailGridAdapter() : RecyclerView.Adapter<PickBillDetailGridAdapter.Holder>() {
    var list: MutableList<UnPickBillBean> = mutableListOf()
    var map = mutableMapOf<String, DrugBean>()
    var parMap = mutableMapOf<String, MutableMap<Int, ParameterBean>>()

    fun setData(list: MutableList<UnPickBillBean>, map: MutableMap<String, DrugBean>, parMap: MutableMap<String, MutableMap<Int, ParameterBean>>) {
        this.list = list
        this.map = map
        this.parMap = parMap
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PickBillDetailGridAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_pickbill_detail_grid, parent, false))
    }

    override fun onBindViewHolder(holder: PickBillDetailGridAdapter.Holder, @SuppressLint("RecyclerView") position: Int) {
        holder.position.text = "00${position + 1}"
        holder.code.text = list[position].drugCode
        holder.name.text = list[position].name
        holder.kind.text = "${parMap[KIND]?.get(map[list[position].drugCode]?.kind)?.key} (${parMap[UNIT]?.get(map[list[position].drugCode]?.unit)?.key})"
        holder.num.text = list[position].num.toString()
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var code = itemView.findViewById<TextView>(R.id.code)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var num = itemView.findViewById<TextView>(R.id.num)
    }


}