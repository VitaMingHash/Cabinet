package com.cannan.cabinet.system.adapter

import android.graphics.Color
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.view.multisteList.ViewHolder

class LogFragmentAdapter(loginList: List<LogBean>) : BaseRecyclerAdapter<LogBean>(loginList) {


    override fun getItemLayoutRes(): Int {


        return R.layout.layout_item_system_log
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        holder.setText(R.id.log_number_tv,)
//        holder.setText(R.id.log_time_tv,"")
//        holder.setText(R.id.log_name_tv,)
//        holder.setText(R.id.log_ip_tv,)
//        holder.setText(R.id.log_object_type_tv,)
//        holder.setText(R.id.log_object_name_tv,)
//        holder.setText(R.id.log_audit_classification_tv,)
//        holder.setText(R.id.log_operation_type_tv,)

        val isSuccess = false
        if (isSuccess) {
            holder.setTextColor(R.id.log_result_tv, Color.parseColor("#27C777"))
            holder.setText(R.id.log_result_tv, "成功")
            holder.setBackground(R.id.log_result_v, mContext.resources.getDrawable(R.drawable.shape_circle_green, null))
        } else {
            holder.setTextColor(R.id.log_result_tv, Color.parseColor("##DC5C1C"))
            holder.setText(R.id.log_result_tv, "失败")
            holder.setBackground(R.id.log_result_v, mContext.resources.getDrawable(R.drawable.shape_circle_orange, null))
        }

    }

}