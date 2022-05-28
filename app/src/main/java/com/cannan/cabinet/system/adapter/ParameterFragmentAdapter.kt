package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.toKind
import com.cannan.lib.toUnit

/**
 * @author Ming
 * 2022/5/10
 *
 */
class ParameterFragmentAdapter : RecyclerView.Adapter<ParameterFragmentAdapter.Holder>() {
    var list: MutableList<ParameterBean> = mutableListOf()


    fun setData(list: MutableList<ParameterBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParameterFragmentAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.parameter_fragment_item, parent, false))
    }

    override fun onBindViewHolder(holder: ParameterFragmentAdapter.Holder, position: Int) {
        holder.key.text = list[position].key
        holder.value.text = list[position].v.toString()
        holder.remark.text = list[position].descrip
        holder.type.text = Constant.getPostKey()[list[position].keyValue].toString()
        holder.order.text = list[position].orderNum.toString()

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var key = itemView.findViewById<TextView>(R.id.key)
        var value = itemView.findViewById<TextView>(R.id.value)
        var remark = itemView.findViewById<TextView>(R.id.remark)
        var type = itemView.findViewById<TextView>(R.id.type)
        var order = itemView.findViewById<TextView>(R.id.order)
        var edit = itemView.findViewById<TextView>(R.id.edit)
        var del = itemView.findViewById<TextView>(R.id.del)
    }
}