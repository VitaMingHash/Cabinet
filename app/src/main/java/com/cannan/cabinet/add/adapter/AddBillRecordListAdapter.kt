package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.lib.dt
import com.cannan.lib.log
import com.cannan.lib.utils.DtUtil

/**
 * @author Ming
 * 2022/5/10
 *
 */
class AddBillRecordListAdapter() : RecyclerView.Adapter<AddBillRecordListAdapter.Holder>() {
    var list: MutableList<AddBillAll> = mutableListOf()
    lateinit var onClick: (bean: AddBillAll) -> Unit

    fun setOnItemClickListener(onClick: (bean: AddBillAll) -> Unit){
        this.onClick = onClick
    }


    fun setData(list: MutableList<AddBillAll>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddBillRecordListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.addbillrecord_layout, parent, false))
    }

    override fun onBindViewHolder(holder: AddBillRecordListAdapter.Holder, position: Int) {
        holder.sendTime.text = list.get(position).billBean.createTime.dt()
        holder.add_person.text = list.get(position).billBean.personName
        holder.drug_name.text = getDrug(list.get(position).detailList.toMutableList())
        holder.itemView.clickSingle {
            onClick.invoke(list.get(position))
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var sendTime = itemView.findViewById<TextView>(R.id.sendTime)
        var add_person = itemView.findViewById<TextView>(R.id.add_person)
        var drug_name = itemView.findViewById<TextView>(R.id.drug_name)
    }

    fun getDrug(list: MutableList<AddDetailBean>): String {
        list.log()
        var set = mutableSetOf<String>()
        list.forEach {
            set.add(it.drugBean!!.name)
        }
        return DtUtil.converToString(set)
    }
}