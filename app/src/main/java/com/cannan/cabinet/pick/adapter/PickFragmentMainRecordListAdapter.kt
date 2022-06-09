package com.cannan.cabinet.pick.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.room.bean.AddBillAll
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.room.bean.UnPickBillAll
import com.cannan.lib.clickSingle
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
class PickFragmentMainRecordListAdapter(var onClick: (UnPickBillAll) -> Unit) : RecyclerView.Adapter<PickFragmentMainRecordListAdapter.Holder>() {
    var list: MutableList<UnPickBillAll> = mutableListOf()
    var drug = mutableMapOf<String, DrugBean>()

    fun setData(list: MutableList<UnPickBillAll>, map: MutableMap<String, DrugBean>) {
        this.list.clear()
        this.list.addAll(list)
        this.drug = map
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PickFragmentMainRecordListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.pickfragment_main_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: PickFragmentMainRecordListAdapter.Holder, position: Int) {
        holder.position.text = (position + 1).toString()
        holder.time.text = TimeUtil.getYMD(list[position].billBean.billCreateTime)
        holder.code.text = list[position].billBean.pickBillCode

        var set = mutableSetOf<String>()
        list[position].detailList.forEach {
            set.add(drug[it.drugCode]!!.name)
        }
        var name = DtUtil.converToString(set)
        holder.name.text = name
        holder.person.text = list[position].billBean.personName
        holder.click.clickSingle {
            onClick.invoke(list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var time = itemView.findViewById<TextView>(R.id.time)
        var code = itemView.findViewById<TextView>(R.id.code)
        var name = itemView.findViewById<TextView>(R.id.name)
        var person = itemView.findViewById<TextView>(R.id.person)
        var click = itemView.findViewById<TextView>(R.id.click)
    }
}
