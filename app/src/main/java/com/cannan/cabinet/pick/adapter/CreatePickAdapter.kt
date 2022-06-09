package com.cannan.cabinet.pick.adapter

import android.annotation.SuppressLint
import android.app.Activity
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.adapter.AddActivityListAdapter
import com.cannan.cabinet.add.adapter.CreateAddBillListAdapter
import com.cannan.cabinet.add.bean.CreateAddBillBean
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.pick.activity.CreatePickActivity
import com.cannan.cabinet.pick.bean.CreatePickBean
import com.cannan.lib.clickSingle
import com.cannan.lib.toKind
import com.cannan.lib.toUnit
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView

/**
 * @author Ming
 * 2022/5/16
 *
 */
class CreatePickAdapter(var activity: CreatePickActivity) : RecyclerView.Adapter<CreatePickAdapter.Holder>() {
    var list: MutableList<CreatePickBean> = mutableListOf()
    lateinit var onClick: (bean: CreatePickBean) -> Unit
    var drugSet = mutableSetOf<String>()


    fun setOnItemClickListener(onClick: (bean: CreatePickBean) -> Unit) {
        this.onClick = onClick
    }


    fun setData(list: MutableList<CreatePickBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CreatePickAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.create_pick_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, @SuppressLint("RecyclerView") position: Int) {
        val context = holder.itemView.context as Activity
        holder.check.clickSingle {
            list[position].checked = !list[position].checked
            notifyDataSetChanged()
        }

        holder.position.text = (position + 1).toString()
        holder.name.text = list[position].name
        holder.kind.text = list[position].kind.toKind() + " (" + list[position].unit.toUnit() + ")"
        holder.num.text = list[position].num.toString()
        holder.all.text = activity.drugToNumMap[list[position].drugCode].toString()

        if (list[position].checked) {
            holder.check_img.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.cliced))
        } else {
            holder.check_img.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.unclicked))
        }

        holder.num.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (!holder.num.text.toString().isNullOrEmpty()) {
                    list[position].num = holder.num.text.toString().toInt()
                }
            }
        })

//        holder.itemView.setOnClickListener {
//            onClick.invoke(list.get(position))
//        }
    }

    fun checkDrug(view: View) {
        BubbleWindow.Builder(activity)
                .apply {
                    drugSet.forEach {
                        val bean = activity.drugToBeanMap[it]
                        this.setItemView(TextItemView(activity, it, "${bean?.name} ${bean?.kind?.toKind()} ${bean?.unit?.toUnit()}"))
                    }
                }
                .setOnItemClick { tag, i, bubbleWindow ->
                    notifyDataSetChanged()
                    bubbleWindow.dismiss()
                }
                .setDirection(Direction.TOP)
                .build()
                .show(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var num = itemView.findViewById<TextView>(R.id.num)
        var all = itemView.findViewById<TextView>(R.id.all)
        var check = itemView.findViewById<RelativeLayout>(R.id.check)
        var check_img = itemView.findViewById<ImageView>(R.id.check_img)
    }


}