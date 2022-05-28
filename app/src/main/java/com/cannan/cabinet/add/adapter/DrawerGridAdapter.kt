package com.cannan.cabinet.add.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.GridBean
import com.cannan.cabinet.add.bean.PutBean
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool

/**
 * @author Ming
 * 2022/5/10
 *
 */
class DrawerGridAdapter() : RecyclerView.Adapter<DrawerGridAdapter.Holder>() {
    var list: MutableList<GridBean> = mutableListOf()


    fun setData(list: MutableList<GridBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrawerGridAdapter.Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.putgrid_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: DrawerGridAdapter.Holder, position: Int) {
        if (list[position].code < 10) {
            holder.code.text = "0${list[position].code}"
        } else {
            holder.code.text = list[position].code.toString()
        }
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = "     ${list[position].factory}"

        if (list[position].finish) {
            holder.check_img.visibility = View.VISIBLE
            if (list[position].clicked) {
                holder.check_img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.mipmap.success_icon))
            } else {
                holder.check_img.setImageDrawable(ContextCompat.getDrawable(holder.itemView.context, R.mipmap.checkedicon))
            }
            holder.putTV.visibility = View.GONE
            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_2_27c777)
        } else if (list[position].put) {
            holder.check_img.visibility = View.GONE
            holder.putTV.visibility = View.VISIBLE
            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_2_27c777)
        } else {
            holder.check_img.visibility = View.GONE
            holder.putTV.visibility = View.GONE
            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_white_2_e9ecf0)
        }


        //模拟光电
        holder.itemView.setOnClickListener {
            if (!list[position].finish) {
                return@setOnClickListener
            }
            list[position].clicked = !list[position].clicked
            notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var code = itemView.findViewById<TextView>(R.id.code)
        var batch = itemView.findViewById<TextView>(R.id.batch)
        var validity = itemView.findViewById<TextView>(R.id.validity)
        var factory = itemView.findViewById<TextView>(R.id.factory)
        var putTV = itemView.findViewById<TextView>(R.id.putTV)
        var gridbg = itemView.findViewById<RelativeLayout>(R.id.gridbg)
        var check_img = itemView.findViewById<ImageView>(R.id.check_img)
    }
}