package com.cannan.cabinet.add.adapter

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
import com.cannan.cabinet.add.bean.CreateAddBillBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.lib.clickSingle
import com.cannan.lib.toKind
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CreateAddBillListAdapter(var drugList: MutableList<DrugBean>) : RecyclerView.Adapter<CreateAddBillListAdapter.Holder>() {
    var list: MutableList<CreateAddBillBean> = mutableListOf()
    lateinit var onClick: (bean: CreateAddBillBean) -> Unit
    var drugSet = mutableSetOf<String>()

    init {
        drugList.forEach {
            drugSet.add(it.name + " " + it.kind.toKind())
        }
    }

    fun setOnItemClickListener(onClick: (bean: CreateAddBillBean) -> Unit) {
        this.onClick = onClick
    }


    fun setData(list: MutableList<CreateAddBillBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CreateAddBillListAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.createbillrecord_layout, parent, false))
    }

    override fun onBindViewHolder(holder: CreateAddBillListAdapter.Holder, @SuppressLint("RecyclerView") position: Int) {
        val context = holder.itemView.context as Activity
        holder.unit.clickSingle {
            BubbleWindow.Builder(context)
                    .setItemView(TextItemView(context, "支", "支"))
                    .setItemView(TextItemView(context, "盒", "盒"))
                    .setOnItemClick { tag, i, bubbleWindow ->
                        list[position].unit = tag
                        holder.unit.text = tag
                        bubbleWindow.dismiss()
                    }
                    .setDirection(Direction.BOTTOM)
                    .build()
                    .show(holder.unit)
        }
        holder.kind.clickSingle {
            checkDrug(holder.kind, context, holder, position)
        }

        holder.name.clickSingle {
            checkDrug(holder.name, context, holder, position)
        }
        holder.check.clickSingle {
            list[position].clicked = !list[position].clicked
            notifyDataSetChanged()
        }
        holder.position.text = (position + 1).toString()
        holder.name.text = list[position].name
        holder.kind.text = list[position].kind
        holder.unit.text = list[position].unit
        holder.num.text = list[position].num.toString()
        if (list[position].clicked) {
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

    fun checkDrug(view: View, context: Activity, holder: CreateAddBillListAdapter.Holder, position: Int) {
        BubbleWindow.Builder(context)
                .apply {
                    drugSet.forEach {
                        this.setItemView(TextItemView(context, it, it))
                    }
                }
                .setOnItemClick { tag, i, bubbleWindow ->
                    list[position].name = drugList[i].name
                    list[position].kind = drugList[i].kind.toKind()
                    holder.name.text = drugList[i].name
                    holder.kind.text = drugList[i].kind.toKind()
                    bubbleWindow.dismiss()
                }
                .setDirection(Direction.BOTTOM)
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
        var unit = itemView.findViewById<TextView>(R.id.unit)
        var num = itemView.findViewById<TextView>(R.id.num)
        var check = itemView.findViewById<RelativeLayout>(R.id.check)
        var check_img = itemView.findViewById<ImageView>(R.id.check_img)
    }


}