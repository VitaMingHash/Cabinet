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
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.window.EditDrugPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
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
        return Holder(
            LayoutInflater.from(context).inflate(R.layout.drug_fragment_item, parent, false)
        )
    }

    private fun getNumber(position: Int): String {

        var preFix = ""
        if (position < 10) {
            preFix = "00"
        } else if (position in 10..99) {
            preFix = "0"
        }
        return preFix + position
    }


    override fun onBindViewHolder(holder: Holder, position: Int) {
        Log.d("drug", "onBindViewHodler")
        list[position].let {
//            holder.number_tv.setText(getNumber(if (it.id > 0) it.id else itemCount + 1))
            holder.code_tv.setText(it.drugCode)
            holder.class_tv.setText(it.name)
            (holder.status_cb as CheckBox).isChecked = (it.status == 1)


            (context as BaseActivity).pool {
                val intMap = parameterData.getValueToParameterMapIntMap()
                val s1 = intMap[KIND]?.get(it.kind)?.key
                val s2 = intMap[UNIT]?.get(it.unit)?.key
                val value = "$s1($s2)"
                MainLooper.runOnUiThread {
                    holder.specification_tv.setText(value)
                }
            }

            holder.edit_img.clickSingle() {
                PopManager.showEditPop(EditDrugPopupView(context, it))
            }
            holder.status_cb.setTag(list[position])
            holder.status_cb.setOnCheckedChangeListener { buttonView, isChecked ->
                (context as BaseActivity).pool {
                    val item = buttonView.getTag() as DrugBean
                    item.status = if (isChecked) 1 else 0
                    Bs.instance.getDrugDao().update(item)
                }
            }

            holder.delete_img.clickSingle {

                AlertUtil.Builder(holder.delete_img.context)
                    .setContent("药品代码：[" + list[position].drugCode + "] 确认要删除改药品吗?")
                    .setLeft("取消")
                    .setLeftClickListener {
                        it.dismiss()
                    }
                    .setRight("确认")
                    .setRightClickListener {
                        it.dismiss()
                        (context as BaseActivity).pool {

                            val drugBean = mDurgData.getDrugMap()[list[position].drugCode]
                            drugBean?.let {
                                val dao = Bs.instance.getDrugDao()
                                it.deleted = 1
                                dao.update(it)
                                list.remove(it)
                                refreshData()
                            }


                        }

                    }
                    .build()
                    .show()

            }

        }
    }

    fun notifyNewItem(item: DrugBean) {
        if (list.size < DRUG_PER_PAGE_COUNT) {
            list.add(item)
            notifyDataSetChanged()
        }

    }

    fun refreshData() {
        MainLooper.runOnUiThread {
            notifyDataSetChanged()
        }
    }


    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        //        val number_tv = itemView.findViewById<TextView>(R.id.drug_number_tv)
        val code_tv = itemView.findViewById<TextView>(R.id.drug_code_tv)
        val class_tv = itemView.findViewById<TextView>(R.id.drug_class_tv)
        val specification_tv = itemView.findViewById<TextView>(R.id.drug_specification_tv)
        val edit_img = itemView.findViewById<ImageView>(R.id.drug_item_edit)
        val delete_img = itemView.findViewById<ImageView>(R.id.drug_item_delete)
        val status_cb = itemView.findViewById<CheckBox>(R.id.durg_item_cb)
    }
}