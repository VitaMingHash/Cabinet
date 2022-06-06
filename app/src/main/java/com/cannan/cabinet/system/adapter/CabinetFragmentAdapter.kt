package com.cannan.cabinet.system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R

class CabinetFragmentAdapter : RecyclerView.Adapter<CabinetFragmentAdapter.Holder>() {


    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {



    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(LayoutInflater.from(parent.context).inflate(R.layout.cabinet_fragment_item, parent, false))
    }


    override fun onBindViewHolder(holder: Holder, position: Int) {
    }

    override fun getItemCount(): Int {
        return 0
    }
}