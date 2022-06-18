package com.cannan.cabinet.system.adapter

import android.text.TextUtils
import android.view.View
import android.widget.CheckBox
import android.widget.CompoundButton
import com.cannan.cabinet.*
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateDrawerEvent
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.EditCabinetPopupView
import com.cannan.cabinet.window.EditDrawerPoupView
import com.cannan.cabinet.window.EditDrugPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus
import java.sql.ParameterMetaData

class CabinetFragmentAdapter(drugMap: Map<String, DrugBean>, items: List<CabinetBean>) :
    BaseRecyclerAdapter<CabinetBean>(items) {

    val mDrugMap: Map<String, DrugBean>

    var mParamMap: MutableMap<String, MutableMap<Int, ParameterBean>>? = null

    init {
        mDrugMap = drugMap
    }


    override fun getItemLayoutRes(): Int {
        return R.layout.cabinet_fragment_item
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        mItems?.let {
            val item = it[position]

            holder.setText(R.id.cabinet_drawer_num, item.deviceName)
            holder.setText(
                R.id.cabinet_item_code,
                if (!TextUtils.isEmpty(item.drugCode)) item.drugCode else "-"
            )

            if (item.type == 4) {
                holder.setVisibility(R.id.empty_tv, View.VISIBLE)
            } else {
                holder.setVisibility(R.id.empty_tv, View.GONE)
            }

            holder.setText(R.id.cabinet_item_class, "-")
            holder.setText(R.id.cabinet_item_specification, "-")
            holder.setText(R.id.cabinet_item_layout, item.layout)
            if (mDrugMap.size > 0) {
                val drugBean = mDrugMap[item.drugCode]
                drugBean?.let {
                    holder.setText(R.id.cabinet_item_class, it.name)
                    (mContext as BaseActivity).pool {
                        if (mParamMap == null) {
                            mParamMap = ParameterData().getValueToParameterMapIntMap()
                        }
                        val s1 = mParamMap!![KIND]?.get(it.kind)?.key
                        val s2 = mParamMap!![UNIT]?.get(it.unit)?.key
                        val value = "$s1($s2)"
                        MainLooper.runOnUiThread {
                            holder.setText(R.id.cabinet_item_specification, value)
                        }
                    }
                }
            }
            holder.getView(R.id.person_item_edit)?.clickSingle {
                Pool.instance.schedule {
                    var cabinetData = CabinetData().getData()
                    MainLooper.runOnUiThread {
                        PopManager.showEditPop(
                            EditDrawerPoupView(
                                mContext,
                                mItems!![position],
                                mDrugMap[item.drugCode],
                                cabinetData
                            )
                        )
                    }
                }

            }
            (holder.getView(R.id.cabinet_item_cb) as CheckBox).apply {

                isChecked = item.status == 1
                setOnCheckedChangeListener { _, isChecked ->
                    (mContext as BaseActivity).pool {
                        val cabinetDao = Bs.instance.getCabinetDao()
                        item.status = if (isChecked) 1 else 0
                        cabinetDao.update(item)
                        EventBus.getDefault().post(UpdateDrawerEvent(item))
                    }
                }
            }

        }


    }


}