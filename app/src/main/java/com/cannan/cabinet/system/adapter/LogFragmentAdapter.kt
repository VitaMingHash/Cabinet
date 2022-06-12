package com.cannan.cabinet.system.adapter

import android.graphics.Color
import android.util.TimeUtils
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.lib.utils.TimeUtil

class LogFragmentAdapter(loginList: List<LogBean>) : BaseRecyclerAdapter<LogBean>(loginList) {


    override fun getItemLayoutRes(): Int {


        return R.layout.layout_item_system_log
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        mItems!![position].let {
            holder.setText(R.id.log_number_tv, (it.id + 1).toString())
            holder.setText(R.id.log_time_tv, TimeUtil.getYMDHm(it.createTime))
            holder.setText(R.id.log_name_tv, it.name)
            holder.setText(R.id.log_content_tv, it.content)
            if (it.status == 1) {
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

}