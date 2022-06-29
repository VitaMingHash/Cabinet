package com.cannan.cabinet.pick.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.KIND
import com.cannan.cabinet.R
import com.cannan.cabinet.UNIT
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.lib.clickSingle

/**
 * @author Ming
 * 2022/5/10
 *
 */
class StartPickDrugGridAdapter(var click: (UnPickBillBean) -> Unit) :
    RecyclerView.Adapter<StartPickDrugGridAdapter.Holder>() {
    var list: MutableList<UnPickBillBean> = mutableListOf()
    var map = mutableMapOf<String, DrugBean>()
    var parMap = mutableMapOf<String, MutableMap<Int, ParameterBean>>()

    fun setData(
        list: MutableList<UnPickBillBean>,
        map: MutableMap<String, DrugBean>,
        parMap: MutableMap<String, MutableMap<Int, ParameterBean>>
    ) {
        this.list = list
        this.map = map
        this.parMap = parMap
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_start_pick_drug_grid, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, @SuppressLint("RecyclerView") position: Int) {
        holder.position.text = "00${position + 1}"
        holder.code.text = list[position].drugCode
        holder.name.text = list[position].name
        holder.kind.text =
            "${parMap[KIND]?.get(map[list[position].drugCode]?.kind)?.key} (${parMap[UNIT]?.get(map[list[position].drugCode]?.unit)?.key})"
        holder.num.text = list[position].num.toString()

        if (list[position].clicked) {
            holder.parrl.background =
                ContextCompat.getDrawable(holder.itemView.context, R.mipmap.addbill1)
            holder.tv1.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_70_white
                )
            )
            holder.tv2.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_70_white
                )
            )
            holder.tv3.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_70_white
                )
            )
            holder.tv4.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_70_white
                )
            )
            holder.tv5.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_70_white
                )
            )

            holder.position.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
            holder.code.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
            holder.name.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
            holder.kind.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))
            holder.num.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))

        } else {
            holder.parrl.background =
                ContextCompat.getDrawable(holder.itemView.context, R.mipmap.addbill2)

            holder.tv1.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_959BA3
                )
            )
            holder.tv2.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_959BA3
                )
            )
            holder.tv3.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_959BA3
                )
            )
            holder.tv4.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_959BA3
                )
            )
            holder.tv5.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_959BA3
                )
            )

            holder.position.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_262A30
                )
            )
            holder.code.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_262A30
                )
            )
            holder.name.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_262A30
                )
            )
            holder.kind.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_262A30
                )
            )
            holder.num.setTextColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_262A30
                )
            )
        }

        if (list[position].pickedNum == 0) {
            holder.status.text = "未完成"
            holder.addedNum.visibility = View.GONE
            if (list[position].clicked) {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
            } else {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_297FF9
                    )
                )
            }
        } else if (list[position].pickedNum < list[position].num) {
            holder.status.text = "完成部分"
            holder.addedNum.visibility = View.VISIBLE
            holder.addedNum.text = "实取药品 +${list[position].pickedNum}"
            if (list[position].clicked) {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
                holder.addedNum.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
            } else {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_27C777
                    )
                )
                holder.addedNum.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_27C777
                    )
                )
            }
        } else if (list[position].pickedNum >= list[position].num) {
            holder.status.text = "已完成"
            holder.addedNum.visibility = View.GONE
            if (list[position].clicked) {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.white
                    )
                )
            } else {
                holder.status.setTextColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_27C777
                    )
                )
            }
        }

        holder.itemView.clickSingle {
            if (list[position].clicked) {
                return@clickSingle
            }
            click.invoke(list[position])
            list.forEach {
                it.clicked = false
            }
            list[position].clicked = true
            notifyDataSetChanged()
        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var code = itemView.findViewById<TextView>(R.id.code)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var num = itemView.findViewById<TextView>(R.id.num)
        var status = itemView.findViewById<TextView>(R.id.status)
        var addedNum = itemView.findViewById<TextView>(R.id.addedNum)
        var parrl = itemView.findViewById<RelativeLayout>(R.id.parrl)
        var tv1 = itemView.findViewById<TextView>(R.id.tv1)
        var tv2 = itemView.findViewById<TextView>(R.id.tv2)
        var tv3 = itemView.findViewById<TextView>(R.id.tv3)
        var tv4 = itemView.findViewById<TextView>(R.id.tv4)
        var tv5 = itemView.findViewById<TextView>(R.id.tv5)
    }


}