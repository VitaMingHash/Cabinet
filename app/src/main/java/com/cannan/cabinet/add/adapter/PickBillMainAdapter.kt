package com.cannan.cabinet.add.adapter

import androidx.core.content.ContextCompat
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.pick.bean.PickBillMainBean

import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.room.bean.UnPickBillBean
import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.lib.dt
import com.cannan.lib.toKind
import com.cannan.lib.toUnit

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PickBillMainAdapter : BaseSecondListAdapter<UnPickBillBean>() {
    override fun setLayout(): Int {
        return R.layout.addbill_main_item1
    }

    override fun setSecondLayout(): Int {
        return R.layout.addbill_main_item2
    }

    override fun setSecondTitleLayout(): Int {
        return R.layout.addbill_title_layout
    }

    override fun onBind(holder: ViewHolder, position: Int, viewType: Int) {
        when (viewType) {
            FIRST -> {
                var bean = showList[position] as PickBillMainBean<UnPickBillBean>
                holder.setText(R.id.addbill_main_item1_createTime, bean.billCreateTime.dt())
                holder.setText(R.id.addbill_main_item1_addBillCode, bean.addBillCode)
                holder.setText(R.id.addbill_main_item1_drugCode, bean.drug)
                holder.setText(R.id.addbill_main_item1_billCreatePerson, bean.billCreatePerson)
                if(bean.status == 1){
                    holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, com.cannan.lib.R.color.color_00FFCC))
                }else{
                    holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, com.cannan.lib.R.color.color_white))
                }
            }
            SECOND -> {
                var bean = showList[position] as UnPickBillBean
                holder.setText(R.id.addbill_main_item2_drugCode, bean.drugCode)
                holder.setText(R.id.addbill_main_item2_kind, bean.kind.toKind())
                holder.setText(R.id.addbill_main_item2_num, bean.num.toString())
                holder.setText(R.id.addbill_main_item2_unit, bean.unit.toUnit())
            }
        }
    }


}