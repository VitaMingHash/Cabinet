package com.cannan.cabinet.check.adapter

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
import com.cannan.cabinet.check.bean.CheckGridBean
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.check_fragment_main_item_layout2.view.*

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CheckDrawerGridAdapter(var onItemClick: (Int, Int) -> Unit) :
    RecyclerView.Adapter<CheckDrawerGridAdapter.Holder>() {
    var list: MutableList<CheckGridBean> = mutableListOf()


    fun setData(list: MutableList<CheckGridBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.check_putgrid_item_layout, parent, false)
        )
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

        if (!list[position].finish && list[position].result == 0) {
            if (list[position].dataBean?.batch == "" && list[position].dataBean?.validity == "" && list[position].dataBean?.factory == "" || list[position].dataBean?.type == "0") {
                holder.detailll.visibility = View.GONE
                holder.emptytv.visibility = View.VISIBLE
                holder.err.visibility = View.GONE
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
                holder.detailll.visibility = View.VISIBLE
                holder.emptytv.visibility = View.GONE
                holder.err.visibility = View.GONE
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
                holder.detailll.visibility = View.VISIBLE
                holder.emptytv.visibility = View.GONE
                holder.err.visibility = View.GONE
                holder.title_bg.setBackgroundColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_10_27C777
                    )
                )
            }
        } else if (list[position].finish) {

        } else {

        }

        if (list[position].result != 0 && !list[position].finish) {
            if (list[position].result == 1) {
                holder.detailll.visibility = View.GONE
            } else {
                holder.detailll.visibility = View.VISIBLE
            }
            holder.emptytv.visibility = View.GONE
            holder.err.visibility = View.VISIBLE
        }

        //有药品
        if (list[position].finish && list[position].result == 4) {
            holder.detailll.visibility = View.VISIBLE
            holder.emptytv.visibility = View.GONE
            holder.err.visibility = View.GONE
            holder.errGrid.visibility = View.GONE
        }
        //无药品
        if (list[position].finish && list[position].result == 3) {
            holder.detailll.visibility = View.GONE
            holder.emptytv.visibility = View.VISIBLE
            holder.err.visibility = View.GONE
            holder.errGrid.visibility = View.GONE
        }
        //光感异常
        if (list[position].finish && list[position].result == 5) {
            holder.detailll.visibility = View.GONE
            holder.emptytv.visibility = View.GONE
            holder.err.visibility = View.GONE
            holder.errGrid.visibility = View.VISIBLE
        }

        //光感异常
        if (list[position].finish && list[position].result == 6) {
            if (list[position].batch != "" && list[position].validity != "" && list[position].factory != "") {
                holder.detailll.visibility = View.VISIBLE
                holder.emptytv.visibility = View.GONE
                holder.err.visibility = View.GONE
                holder.errGrid.visibility = View.GONE
            } else {
                holder.detailll.visibility = View.GONE
                holder.emptytv.visibility = View.GONE
                holder.err.visibility = View.GONE
                holder.errGrid.visibility = View.VISIBLE
            }
        }


        holder.itemView.clickSingle {
            if (!list[position].finish && list[position].result != 0) {
                onItemClick.invoke(position, list[position].result)
            }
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
        var err = itemView.findViewById<TextView>(R.id.err)
        var errGrid = itemView.findViewById<TextView>(R.id.errGrid)
    }
}