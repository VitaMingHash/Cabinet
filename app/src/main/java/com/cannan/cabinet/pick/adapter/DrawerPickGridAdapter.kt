package com.cannan.cabinet.pick.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.GridBean
import com.cannan.cabinet.add.bean.PutBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool

/**
 * @author Ming
 * 2022/5/10
 *
 */
class DrawerPickGridAdapter: RecyclerView.Adapter<DrawerPickGridAdapter.Holder>() {
    var list: MutableList<GridBean> = mutableListOf()


    fun setData(list: MutableList<GridBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.pick_putgrid_item_layout, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        if (list[position].code < 10) {
            holder.code.text = "0${list[position].code}"
        } else {
            holder.code.text = list[position].code.toString()
        }
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = "${list[position].factory}"



        if (list[position].batch == "" && list[position].validity == "" && list[position].factory == "") {
            holder.emptytv.visibility = View.VISIBLE
            holder.putTV.visibility = View.GONE
            holder.contain.visibility = View.GONE
            holder.code.setTextColor(
                ContextCompat.getColor(
                    holder.code.context,
                    R.color.color_262A30
                )
            )
        } else {
            if (list[position].put) {
                holder.emptytv.visibility = View.GONE
                holder.putTV.visibility = View.VISIBLE
                holder.code.setTextColor(
                    ContextCompat.getColor(
                        holder.code.context,
                        R.color.color_27C777
                    )
                )
                holder.contain.visibility = View.GONE
            } else {
                holder.emptytv.visibility = View.GONE
                holder.putTV.visibility = View.GONE
                holder.contain.visibility = View.VISIBLE

                holder.code.setTextColor(
                    ContextCompat.getColor(
                        holder.code.context,
                        R.color.color_262A30
                    )
                )
            }
        }
        holder.itemView.clickSingle {
            AlertUtil.Builder(holder.itemView.context)
                .setTitle("药品信息")
                .setContent("批号："+list[position].batch+"\n"+"效期："+list[position].validity+"\n"+"厂家："+
                        list[position].factory)
                .setCenter("确认")
                .setCenterClickListener {
                    it.dismiss()
                }
                .build()
                .show()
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
        var emptytv = itemView.findViewById<TextView>(R.id.emptytv)
        var detailll = itemView.findViewById<LinearLayout>(R.id.detailll)
        var contain = itemView.findViewById<TextView>(R.id.contain)

    }
}