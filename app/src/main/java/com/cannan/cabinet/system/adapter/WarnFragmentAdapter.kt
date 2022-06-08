package com.cannan.cabinet.system.adapter

import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.HandleWarnPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil

class WarnFragmentAdapter(items: List<WarnBillBean>) : BaseRecyclerAdapter<WarnBillBean>(items) {
    override fun getItemLayoutRes(): Int {

        return R.layout.layout_item_warn
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = mItems!![position]
        val numberStr = (position + 1).toString()
        holder.setText(R.id.warn_number_tv, numberStr)
        holder.setText(R.id.warn_time_tv, TimeUtil.getYMDHm(item.createTime))
        holder.setText(R.id.warn_type_tv, Constant.getWarningType(item.type))
        holder.setText(R.id.warn_content_tv, item.detail)
        holder.setText(R.id.warn_handle_time_tv, TimeUtil.getYMDHm(item.updateTime))
        holder.setText(R.id.log_suggest_tv, item.remark)
        if (item.status == 1) {
            holder.setBackground(R.id.warn_status_v, getDrawable(R.drawable.shape_circle_green))
            holder.setTextColor(R.id.warn_status_tv, getColor("#27C777"))
            holder.setText(R.id.warn_status_tv, "已处理")
            holder.itemView.setOnClickListener {
                PopManager.showEditPop(HandleWarnPopupView(mContext, numberStr, item))
            }
        } else {
            holder.setBackground(R.id.warn_status_v, getDrawable(R.drawable.shape_circle_gray))
            holder.setTextColor(R.id.warn_status_tv, getColor("#959BA3"))
            holder.setText(R.id.warn_status_tv, "未处理")
            holder.itemView.setOnClickListener(null)
        }


        (mContext as BaseActivity).pool {

            val user = Bs.instance.getUserDao().getUserByCodeName(item.personCode)
            MainLooper.runOnUiThread {
                holder.setText(R.id.warn_handle_person_tv, user.name)

            }

        }
    }


}