package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.cannan.cabinet.room.bean.PutMsgBean

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PutMsgAdapter(var onClickItem: (putmsg: PutMsgBean) -> Unit) : RecyclerView.Adapter<PutMsgAdapter.Holder>() {
    var list: MutableList<PutMsgBean> = mutableListOf()


    fun setData(list: MutableList<PutMsgBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PutMsgAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.putmsg_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: PutMsgAdapter.Holder, position: Int) {
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = list[position].factory

        holder.itemView.clickSingle {
            onClickItem.invoke(list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var batch = itemView.findViewById<TextView>(R.id.batch)
        var validity = itemView.findViewById<TextView>(R.id.validity)
        var factory = itemView.findViewById<TextView>(R.id.factory)
    }
}