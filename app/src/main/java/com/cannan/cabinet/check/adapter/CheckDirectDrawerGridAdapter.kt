package com.cannan.cabinet.check.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.DrawerBean
import com.cannan.cabinet.check.bean.CheckBean
import com.cannan.cabinet.check.bean.CheckDrawerBean
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.login_fragment.*
import java.math.BigDecimal
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CheckDirectDrawerGridAdapter(
    var activity: MainActivity,
    var clickItem: (CheckBean, Int) -> Unit
) : RecyclerView.Adapter<CheckDirectDrawerGridAdapter.Holder>() {
    var emptyNum = 0
    var list: MutableList<CheckBean> = mutableListOf()

    fun setData(emptyNum: Int, list: MutableList<CheckBean>) {
        this.list = list
        this.emptyNum = emptyNum
        notifyDataSetChanged()
    }

    fun setData(list: MutableList<CheckBean>) {
        this.list = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_check_drawer_grid, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, @SuppressLint("RecyclerView") position: Int) {
        holder.drawerName.text = list[position].drawerName
        holder.clear_empty.clickSingle {
            if (list[position].type == 4) {
                activity.openDrawer(position)
            }
        }

        if (list[position].type == 4) {
            holder.fixed.visibility = View.GONE
            holder.normal.visibility = View.GONE
            holder.err.visibility = View.GONE
        } else {
            if (list[position].finish) {
                holder.fixed.visibility = View.VISIBLE
                holder.normal.visibility = View.GONE
                holder.err.visibility = View.GONE

                var allCheck = true
                list[position].dataList.forEach {
                    if (it.result != 0) {
                        allCheck = false
                    }
                }
                if (allCheck) {
                    holder.fixed.text = "已修改"
                } else {
                    holder.fixed.text = "部分修改"
                }
            } else {
                if (list[position].err) {
                    holder.fixed.visibility = View.GONE
                    holder.normal.visibility = View.GONE
                    holder.err.visibility = View.VISIBLE
                } else {
                    holder.fixed.visibility = View.GONE
                    holder.normal.visibility = View.VISIBLE
                    holder.err.visibility = View.GONE
                }
            }
        }


        if (list[position].type == 4) {
            holder.drawerEmpty.visibility = View.VISIBLE
            holder.emptyll.visibility = View.GONE
            holder.clear_empty.visibility = View.GONE

            holder.drugll1.visibility = View.GONE
            holder.drugrl.visibility = View.GONE
            holder.num.text = emptyNum.toString()
        } else {
            holder.drawerEmpty.visibility = View.GONE
            holder.emptyll.visibility = View.GONE
            holder.clear_empty.visibility = View.GONE

            holder.drugll1.visibility = View.VISIBLE
            holder.drugrl.visibility = View.VISIBLE


            holder.name.text = list[position].drugName
            holder.kind.text = "${list[position].kindName} (${list[position].unitName})"


            var proNum = 0
            if (list[position].allNum != 0) {
                val b1 = BigDecimal(list[position].converNum * 100)
                val b2 = BigDecimal(list[position].allNum)
                val b3 = b1.divide(b2, BigDecimal.ROUND_HALF_UP)
                proNum = b3.toInt()
            }
            holder.progress.progress = proNum
            holder.content.text = "${list[position].converNum}/${list[position].allNum}"
            if (list[position].emptyNum == 0) {
                holder.full.visibility = View.VISIBLE
            } else {
                holder.full.visibility = View.GONE
            }

            holder.itemView.clickSingle {
                if (list[position].type == 4) {
                    ToastUtil.create(ToastType.COMMON, "该抽屉为回收抽屉", holder.itemView.context)
                    return@clickSingle
                }
                if (!list[position].err) {
                    ToastUtil.create(ToastType.COMMON, "该抽屉数据正常", holder.itemView.context)
                    return@clickSingle
                } else {
                    if (!list[position].finish) {

                    } else {
                        var allCheck = true
                        list[position].dataList.forEach {
                            if (it.result != 0) {
                                allCheck = false
                            }
                        }
                        if (allCheck) {
                            ToastUtil.create(ToastType.COMMON, "该抽屉数据已修复", holder.itemView.context)
                        } else {
                            ToastUtil.create(ToastType.COMMON, "该抽屉数据部分修复", holder.itemView.context)
                            return@clickSingle
                        }
                    }
                }

                activity.openDrawer(position)
                clickItem.invoke(list[position], position)
            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var drawerName = itemView.findViewById<TextView>(R.id.drawerName)
        var name = itemView.findViewById<TextView>(R.id.name)
        var kind = itemView.findViewById<TextView>(R.id.kind)
        var progress = itemView.findViewById<ProgressBar>(R.id.progress)
        var content = itemView.findViewById<TextView>(R.id.content)
        var full = itemView.findViewById<TextView>(R.id.full)
        var bg = itemView.findViewById<RelativeLayout>(R.id.bg)

        var drugll1 = itemView.findViewById<LinearLayout>(R.id.drugll1)
        var drugrl = itemView.findViewById<RelativeLayout>(R.id.drugrl)

        var drawerEmpty = itemView.findViewById<TextView>(R.id.drawerEmpty)
        var emptyll = itemView.findViewById<LinearLayout>(R.id.emptyll)
        var clear_empty = itemView.findViewById<TextView>(R.id.clear_empty)
        var num = itemView.findViewById<TextView>(R.id.num)
        var normal = itemView.findViewById<TextView>(R.id.normal)
        var err = itemView.findViewById<TextView>(R.id.err)
        var fixed = itemView.findViewById<TextView>(R.id.fixed)
    }

}