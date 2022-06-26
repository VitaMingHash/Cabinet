package com.cannan.cabinet.add.adapter

import android.annotation.SuppressLint
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.cabinet.add.bean.VerifyBean

/**
 * @author Ming
 * 2022/5/10
 *
 */
class VerifyAdapter() : RecyclerView.Adapter<VerifyAdapter.Holder>() {
    var list: MutableList<VerifyBean> = mutableListOf()


    fun setData(list: MutableList<VerifyBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VerifyAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_verifty, parent, false))
    }

    override fun onBindViewHolder(holder: VerifyAdapter.Holder, @SuppressLint("RecyclerView") position: Int) {
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = "\t${list[position].factory}"
        holder.num.text = "该批号 +${list[position].num}"
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var batch = itemView.findViewById<TextView>(R.id.batch)
        var validity = itemView.findViewById<TextView>(R.id.validity)
        var factory = itemView.findViewById<TextView>(R.id.factory)
        var num = itemView.findViewById<TextView>(R.id.num)
    }


}