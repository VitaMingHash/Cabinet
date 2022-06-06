package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.view.multisteList.ViewHolder

class DictionaryFragmentAdapter : RecyclerView.Adapter<DictionaryFragmentAdapter.Holder>() {


    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val type_tv: TextView = itemView.findViewById(R.id.dictionary_item_type)
        val arrow_img: ImageView = itemView.findViewById(R.id.dictionary_item_arrow)
        val extend_rlv: RecyclerView = itemView.findViewById(R.id.dictionary_item_extend_rlv)


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(
                R.layout.layout_dictionary_item,
                parent,
                false
        ))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
//        holder.type_tv
//        holder.arrow_img
        holder.itemView.setOnClickListener {
            holder.extend_rlv.apply {
                if (visibility == View.VISIBLE) {
                    visibility = View.GONE
                } else {
                    visibility = View.VISIBLE
                }
            }

        }
//        holder.extend_rlv = ExtendAdapter()
    }

    override fun getItemCount(): Int {
        return 0
    }

    inner class ExtendAdapter(items: List<String>) : BaseRecyclerAdapter<String>(items) {
        override fun getItemLayoutRes(): Int {
            return R.layout.layout_dictionary_extend_item
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//            holder.setText(R.id.dictionary_item_num,)
//            holder.setText(R.id.dictionary_item_value,)
//            holder.setText(R.id.dictionary_item_mean,)
//            (holder.getView(R.id.dictionary_item_cb) as CheckBox).isEnabled
            holder.getView(R.id.dictionary_item_edit)?.setOnClickListener {


            }
            holder.getView(R.id.dictionary_item_delete)?.setOnClickListener {

            }


        }

    }

}