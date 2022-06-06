package com.cannan.cabinet.system.adapter

import com.cannan.cabinet.R
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.HandleWarnPopupView
import com.cannan.cabinet.window.PopManager

class WarnFragmentAdapter : BaseRecyclerAdapter<String>(arrayListOf("")) {
    override fun getItemLayoutRes(): Int {

        return R.layout.layout_item_warn
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        holder.setText(R.id.warn_number_tv,"")
//        holder.setText(R.id.warn_time_tv,)
//        holder.setText(R.id.warn_type_tv,)
//        holder.setText(R.id.warn_content_tv,)
//        holder.setText(R.id.warn_handle_person_tv,)
//        holder.setText(R.id.warn_handle_time_tv,)

        val isHandled = false
        if (isHandled) {
            holder.setBackground(R.id.warn_status_v, getDrawable(R.drawable.shape_circle_green))
            holder.setTextColor(R.id.warn_status_tv, getColor("#27C777"))
            holder.setText(R.id.warn_status_tv, "已处理")
        } else {
            holder.setBackground(R.id.warn_status_v, getDrawable(R.drawable.shape_circle_gray))
            holder.setTextColor(R.id.warn_status_tv, getColor("#959BA3"))
            holder.setText(R.id.warn_status_tv, "未处理")
        }

    }

    fun handleWarn(){
        PopManager.showEditPop(HandleWarnPopupView(mContext))
    }

}