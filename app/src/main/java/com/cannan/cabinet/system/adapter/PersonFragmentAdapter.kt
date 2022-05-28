package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.KIND
import com.cannan.cabinet.POSITION
import com.cannan.cabinet.R
import com.cannan.cabinet.ROLE
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.lib.toKind
import com.cannan.lib.toUnit

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PersonFragmentAdapter : RecyclerView.Adapter<PersonFragmentAdapter.Holder>() {
    var list: MutableList<UserBean> = mutableListOf()
    var parameterData = ParameterData()

    fun setData(list: MutableList<UserBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonFragmentAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.person_fragment_item, parent, false))
    }

    override fun onBindViewHolder(holder: PersonFragmentAdapter.Holder, position: Int) {
        holder.code.text = list[position].codeName
        holder.username.text = list[position].userName
        holder.name.text = list[position].name
//        holder.role.text = parameterData.valueToParameterMapIntMap[ROLE]?.get(list[position].role)?.key
//        holder.position.text = parameterData.valueToParameterMapIntMap[POSITION]?.get(list[position].post)?.key
//        if (list[position].fingerToken == "") holder.figger.text = "未录入" else holder.figger.text = "已录入"
        if (list[position].faceToken == "") holder.face.text = "未录入" else holder.face.text = "已录入"
        if (list[position].status) holder.status.text = "启用" else holder.status.text = "禁用"
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var code = itemView.findViewById<TextView>(R.id.code)
        var username = itemView.findViewById<TextView>(R.id.username)
        var name = itemView.findViewById<TextView>(R.id.name)
        var role = itemView.findViewById<TextView>(R.id.role)
        var position = itemView.findViewById<TextView>(R.id.position)
        var figger = itemView.findViewById<TextView>(R.id.figger)
        var face = itemView.findViewById<TextView>(R.id.face)
        var status = itemView.findViewById<TextView>(R.id.status)
    }
}