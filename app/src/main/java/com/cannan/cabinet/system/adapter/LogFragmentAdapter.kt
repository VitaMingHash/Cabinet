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
            holder.setText(R.id.log_number_tv, (position + 1).toString())
            holder.setText(R.id.log_time_tv, TimeUtil.getYMDHm(it.startTime))
            holder.setText(R.id.log_name_tv, it.personName)
            holder.setText(R.id.log_content_tv, it.content)
        }


    }

}