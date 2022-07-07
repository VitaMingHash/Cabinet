package com.cannan.cabinet.add.adapter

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
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool
import kotlinx.android.synthetic.main.putgrid_item_layout.view.*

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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context).inflate(R.layout.putgrid_item_layout, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        if (list[position].code < 10) {
            holder.code.text = "0${list[position].code}"
        } else {
            holder.code.text = list[position].code.toString()
        }
        holder.batch.visibility = View.GONE
        holder.batch.text = list[position].batch
        holder.validity.text = list[position].validity
        holder.factory.text = "${list[position].factory}"

        if (list[position].batch == "" && list[position].validity == "" && list[position].factory == "") {
            holder.emptytv.visibility = View.VISIBLE
            holder.contain.visibility = View.GONE
            holder.puted.visibility = View.GONE
            holder.title_bg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
            holder.gridbg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_F7F8FA
                )
            )
        } else if (list[position].input && !list[position].finish) {
            holder.emptytv.visibility = View.VISIBLE
            holder.contain.visibility = View.GONE
            holder.puted.visibility = View.GONE
            holder.title_bg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
            holder.gridbg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_F7F8FA
                )
            )
        } else if (!list[position].finish && !list[position].put) {
            holder.emptytv.visibility = View.GONE
            holder.contain.visibility = View.VISIBLE
            holder.puted.visibility = View.GONE
            holder.title_bg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
            holder.gridbg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.white
                )
            )
        } else {
            holder.emptytv.visibility = View.GONE
            holder.title_bg.setBackgroundColor(
                ContextCompat.getColor(
                    holder.itemView.context,
                    R.color.color_10_27C777
                )
            )
        }

        if (list[position].finish) {
            holder.check_img.visibility = View.VISIBLE
            if (list[position].clicked) {
                holder.check_img.setImageDrawable(
                    ContextCompat.getDrawable(
                        holder.itemView.context,
                        R.mipmap.success_icon
                    )
                )
            } else {
                holder.check_img.setImageDrawable(
                    ContextCompat.getDrawable(
                        holder.itemView.context,
                        R.mipmap.checkedicon
                    )
                )
            }
            holder.putTV.visibility = View.GONE
            holder.emptytv.visibility = View.GONE
            holder.puted.visibility = View.VISIBLE
            holder.contain.visibility = View.GONE
            holder.code.setTextColor(
                ContextCompat.getColor(
                    holder.code.context,
                    R.color.color_27C777
                )
            )
//            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_2_27c777)
        } else if (list[position].put) {
            holder.check_img.visibility = View.GONE
            holder.putTV.visibility = View.VISIBLE
            holder.emptytv.visibility = View.GONE
            holder.puted.visibility = View.GONE
            holder.contain.visibility = View.GONE
            holder.code.setTextColor(
                ContextCompat.getColor(
                    holder.code.context,
                    R.color.color_262A30
                )
            )
//            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_2_27c777)
        } else {
            holder.check_img.visibility = View.GONE
            holder.putTV.visibility = View.GONE
            holder.puted.visibility = View.GONE
            holder.code.setTextColor(
                ContextCompat.getColor(
                    holder.code.context,
                    R.color.color_262A30
                )
            )
//            holder.gridbg.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.item_radius_10_white_2_e9ecf0)
        }

        holder.itemView.clickSingle {
            if (!list[position].finish) {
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
                return@clickSingle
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
        var title_bg = itemView.findViewById<RelativeLayout>(R.id.title_bg)
        var check_img = itemView.findViewById<ImageView>(R.id.check_img)
        var detailll = itemView.findViewById<LinearLayout>(R.id.detailll)
        var emptytv = itemView.findViewById<TextView>(R.id.emptytv)
        var puted = itemView.findViewById<TextView>(R.id.puted)
        var contain = itemView.findViewById<TextView>(R.id.contain)
    }
}