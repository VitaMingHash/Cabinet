package com.cannan.cabinet.add.adapter

import android.annotation.SuppressLint
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddBillListBean
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/10
 *
 */
class AddBillGridAdapter(var refresh: () -> Unit) :
    RecyclerView.Adapter<AddBillGridAdapter.Holder>() {
    var list: MutableList<AddBillListBean> = mutableListOf()


    fun setData(list: MutableList<AddBillListBean>) {
        this.list = list
        notifyDataSetChanged()
        refresh.invoke()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddBillGridAdapter.Holder {
        return Holder(
            LayoutInflater.from(parent.context).inflate(R.layout.item_addbill_grid, parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: AddBillGridAdapter.Holder,
        @SuppressLint("RecyclerView") position: Int
    ) {
        holder.position.text = "00${position + 1}"
        holder.code.text = list[position].drugCode
        holder.name.text = list[position].name
        holder.kind.text = "${list[position].kindName} (${list[position].unitName})"
        holder.edit.setText(list[position].num.toString())
        if (list[position].clicked) {
            holder.check_img.setImageDrawable(
                ContextCompat.getDrawable(
                    holder.itemView.context,
                    R.mipmap.add_bill_check
                )
            )
            holder.bottom_ll.visibility = View.VISIBLE
            holder.over_img.background =
                ContextCompat.getDrawable(holder.itemView.context, R.mipmap.addbill_over)
        } else {
            holder.check_img.setImageDrawable(
                ContextCompat.getDrawable(
                    holder.itemView.context,
                    R.mipmap.add_bill_unchecked
                )
            )
            holder.bottom_ll.visibility = View.GONE
            holder.over_img.background = null
        }

        holder.check_img.clickSingle {
            list[position].clicked = !list[position].clicked
            notifyDataSetChanged()
            refresh.invoke()
        }

        holder.sub.clickSingle {
            if (list[position].num == 0) {
                return@clickSingle
            }
            list[position].num -= 1
            notifyDataSetChanged()
            refresh.invoke()
        }

        holder.add.clickSingle {
            LogUtil.e("list列表", list)
            list[position].num += 1
            notifyDataSetChanged()
            refresh.invoke()
        }

        holder.edit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (holder.edit.text.toString() == "") {
                    list[position].num = 0
                } else {
                    list[position].num = holder.edit.text.toString().toInt()
                    refresh.invoke()
                }
            }
        })

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var position = itemView.findViewById<TextView>(R.id.position)
        var code = itemView.findViewById<TextView>(R.id.code)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var check_img = itemView.findViewById<ImageView>(R.id.check_img)
        var bottom_ll = itemView.findViewById<LinearLayout>(R.id.bottom_ll)
        var sub = itemView.findViewById<ImageView>(R.id.sub)
        var add = itemView.findViewById<ImageView>(R.id.add)
        var edit = itemView.findViewById<EditText>(R.id.edit)
        var over_img = itemView.findViewById<RelativeLayout>(R.id.over_img)
    }


}