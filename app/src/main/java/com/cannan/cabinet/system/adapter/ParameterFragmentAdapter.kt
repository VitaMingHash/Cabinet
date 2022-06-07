package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.event.ParamEvent
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.window.EditParamPopupView
import com.cannan.cabinet.window.PopManager
import org.greenrobot.eventbus.EventBus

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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.layout_parameter_item, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {

//        holder.key.text = list[position].key
//        holder.value.text = list[position].v.toString()
//        holder.remark.text = list[position].descrip
//        holder.type.text = Constant.getPostKey()[list[position].keyValue].toString()
//        holder.order.text = list[position].orderNum.toString()
        holder.numTv.setText((position + 1).toString())
        list[position].let {
            holder.nameTV.setText(it.key)
            holder.desTv.setText(it.descrip)
            holder.checkBox.isEnabled = it.status
        }
        holder.editTv.setOnClickListener {
            PopManager.showEditPop(EditParamPopupView(it.context, list[position]))
        }
        holder.checkBox.setOnCheckedChangeListener { buttonView, isChecked ->
            list[position].status = isChecked
            notifyDataSetChanged()
        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val numTv: TextView = itemView.findViewById(R.id.param_item_num)
        val nameTV: TextView = itemView.findViewById(R.id.param_item_name)
        val desTv: TextView = itemView.findViewById(R.id.param_item_des)
        val checkBox: CheckBox = itemView.findViewById(R.id.param_item_cb)
        val editTv: TextView = itemView.findViewById(R.id.param_item_edit)
    }
}