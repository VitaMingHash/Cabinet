package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.MainActivity2
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.window.BaseEditPopupView
import com.cannan.cabinet.window.EditParamPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/5/10
 *
 */
class ParameterFragmentAdapter : RecyclerView.Adapter<ParameterFragmentAdapter.Holder>(),
    BaseEditPopupView.DataUpdateListener {
    var list: MutableList<ArgumentBean> = mutableListOf()


    fun setData(list: MutableList<ArgumentBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.layout_parameter_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.numTv.setText((position + 1).toString())
        val item = list[position]
        item.let {
            holder.keyTV.text = it.key
            holder.valueTv.text = it.value
            holder.desTv.text = it.description
            holder.checkBox.isChecked = it.status == 1
        }
        holder.editTv.setOnClickListener { v ->
            PopManager.showEditPop(EditParamPopupView(v.context, list[position]).apply {
                mDataUpdateListener = this@ParameterFragmentAdapter
            })
        }
        holder.checkBox.setOnCheckedChangeListener { buttonView, isChecked ->


            (buttonView.context as BaseActivity).pool {
                item.status = if (isChecked) 1 else 0
                Bs.instance.getArgumentDao().update(item)
                MainLooper.runOnUiThread {
                    notifyDataSetChanged()
                }

            }

        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val numTv: TextView = itemView.findViewById(R.id.param_item_num)
        val keyTV: TextView = itemView.findViewById(R.id.param_item_key)
        val valueTv: TextView = itemView.findViewById(R.id.param_item_value)
        val desTv: TextView = itemView.findViewById(R.id.param_item_des)
        val checkBox: CheckBox = itemView.findViewById(R.id.param_item_cb)
        val editTv: TextView = itemView.findViewById(R.id.param_item_edit)
    }

    override fun update() {
        MainLooper.runOnUiThread {
            notifyDataSetChanged()
        }

    }
}