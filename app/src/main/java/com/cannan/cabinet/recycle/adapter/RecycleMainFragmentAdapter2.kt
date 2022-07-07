package com.cannan.cabinet.recycle.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle

/**
 * @author Ming
 * 2022/6/14
 *
 */
class RecycleMainFragmentAdapter2(
    var onRecyclerClick: (CabinetBean?) -> Unit,
    var onClearClick: (CabinetBean?) -> Unit
) :
    RecyclerView.Adapter<RecycleMainFragmentAdapter2.Holder>() {
    var list: MutableList<CabinetBean> = mutableListOf()
    var mutableMap: MutableMap<String, List<DataBean>> = mutableMapOf()
    var currentnumMap: MutableMap<String, Int> = mutableMapOf()

    fun setData(list: MutableList<CabinetBean>, mutableMap: MutableMap<String, List<DataBean>>) {
        this.list.clear()
        this.list.addAll(list)
        this.mutableMap = mutableMap
        mutableMap.forEach {
            var n = currentnumMap[it.key]
            if (n == null) {
                currentnumMap[it.key] = it.value.size
            }
        }
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.recyclerfragment_main_item_layout, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        holder.title.text = list[position].deviceName
        holder.num.text = mutableMap[list[position].deviceCode]?.size.toString()
        if (mutableMap[list[position].deviceCode]?.size == 0) {
            currentnumMap[list[position].deviceCode] = 0
            holder.currentnum.text = "0"
        } else {
            holder.currentnum.text =
                (mutableMap[list[position].deviceCode]?.size?.minus(currentnumMap[list[position].deviceCode]!!)).toString()
        }
        holder.recycler.clickSingle {
//            if (holder.num.text == "0") {
//                ToastUtil.create(ToastType.COMMON, "该抽屉空瓶数量为0", holder.num.context)
//                return@clickSingle
//            }
            onRecyclerClick.invoke(list[position])
        }
        holder.clear.clickSingle {
            if (holder.num.text == "0") {
                ToastUtil.create(ToastType.COMMON, "该抽屉空瓶数量为0", holder.num.context)
                return@clickSingle
            }
            onClearClick.invoke(list[position])
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var recycler = itemView.findViewById<TextView>(R.id.recycler)
        var clear = itemView.findViewById<TextView>(R.id.clear)
        var num = itemView.findViewById<TextView>(R.id.num)
        var currentnum = itemView.findViewById<TextView>(R.id.currentnum)
        var title = itemView.findViewById<TextView>(R.id.title)
    }
}
