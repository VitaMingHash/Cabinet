package com.cannan.cabinet.system.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.*
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.system.fragment.DrugFragment
import com.cannan.cabinet.window.EditDrugPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus

/**
 * @author Ming
 * 2022/5/10
 *
 */
class DrugFragmentAdapter : RecyclerView.Adapter<DrugFragmentAdapter.Holder>() {
    var list: MutableList<DrugBean> = mutableListOf()
    var parameterData = ParameterData()
    var pageNum: Int = 1
    lateinit var context: Context
    var mDurgData = DrugData()


    fun setData(list: MutableList<DrugBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    fun setCurrentPageNum(pageNum: Int) {
        this.pageNum = pageNum
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        context = parent.context
        return Holder(LayoutInflater.from(context).inflate(R.layout.drug_fragment_item, parent, false))
    }

    fun getNumber(position: Int): String {
        val currentPosition = (pageNum - 1) * DrugFragment.pagePersonSize + position
        var preFix = ""
        if (currentPosition < 10) {
            preFix = "00"
        } else if (currentPosition >= 10 && currentPosition < 100) {
            preFix = "0"
        }
        return preFix + currentPosition
    }


    override fun onBindViewHolder(holder: Holder, position: Int) {
        Log.d("drug", "onBindViewHodler")
        list[position].let {
            holder.number_tv.setText(getNumber(position))
            holder.code_tv.setText(it.drugCode)
            holder.class_tv.setText(it.name)

            (context as BaseActivity).pool {
                val intMap = parameterData.getValueToParameterMapIntMap()
                val s1 = intMap[KIND]?.get(it.kind)?.key
                val s2 = intMap[UNIT]?.get(it.unit)?.key
                val value = "$s1($s2)"
                MainLooper.runOnUiThread {
                    holder.specification_tv.setText(value)
                    holder.edit_img.tag = value
                }
            }

            holder.edit_img.setOnClickListener {
                PopManager.showEditPop(EditDrugPopupView(context, list[position], it.tag as String))
            }
            holder.status_cb.setOnCheckedChangeListener { buttonView, isChecked ->
                (context as BaseActivity).pool {
                    list[position].status = if (isChecked) 1 else 0
                    EventBus.getDefault().post(UpdateDrugEvent())
                }
            }

            holder.delete_img.setOnClickListener {

                (context as BaseActivity).pool {

                    val drugBean = mDurgData.getDrugMap()[list[position].drugCode]
                    drugBean?.let {
                        val dao = Bs.instance.getDrugDao()
                        it.deleted = 1
                        dao.update(it)
                        EventBus.getDefault().post(UpdateDrugEvent())
                    }


                }

            }

        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val number_tv = itemView.findViewById<TextView>(R.id.drug_number_tv)
        val code_tv = itemView.findViewById<TextView>(R.id.drug_code_tv)
        val class_tv = itemView.findViewById<TextView>(R.id.drug_class_tv)
        val specification_tv = itemView.findViewById<TextView>(R.id.drug_specification_tv)
        val edit_img = itemView.findViewById<ImageView>(R.id.drug_item_edit)
        val delete_img = itemView.findViewById<ImageView>(R.id.drug_item_delete)
        val status_cb = itemView.findViewById<CheckBox>(R.id.durg_item_cb)
    }
}