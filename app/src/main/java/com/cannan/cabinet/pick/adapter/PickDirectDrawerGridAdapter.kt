package com.cannan.cabinet.pick.adapter

import android.annotation.SuppressLint
import android.app.AlertDialog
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
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.UnAddBillAll
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.login_fragment.*
import java.math.BigDecimal
import java.util.concurrent.ScheduledFuture

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PickDirectDrawerGridAdapter(
    var bean: UnAddBillAll?,
    var activity: MainActivity,
    var clickItem: (DrawerBean, Int) -> Unit
) : RecyclerView.Adapter<PickDirectDrawerGridAdapter.Holder>() {
    var emptyNum = 0
    var list: MutableList<DrawerBean> = mutableListOf()
    lateinit var future: ScheduledFuture<*>
    lateinit var future2: ScheduledFuture<*>

    fun setData(emptyNum: Int, list: MutableList<DrawerBean>) {
        this.list = list
        this.emptyNum = emptyNum
        removeFutrue()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_start_drawer_grid, parent, false)
        )
    }

    override fun onBindViewHolder(
        holder: Holder,
        @SuppressLint("RecyclerView") position: Int
    ) {
        holder.drawerName.text = list[position].drawerName

        holder.clear_empty.clickSingle {
            if (list[position].type == 4) {
                activity.openDrawer(position)
                activity.clearDrawer()
                Pool.instance.schedule {
                    var list =
                        Bs.instance.getDataDao()
                            .getEmptyDrugByDrawerCode(list[position].drawerCode)
                    list.forEach {
                        it.type = "2"
                    }
                    Bs.instance.getDataDao().updateList(list)
                    MainLooper.runOnUiThread {
                        emptyNum = 0
                    }
                }
            }
        }

        if (list[position].type == 4) {
            holder.drawerEmpty.visibility = View.VISIBLE
            holder.emptyll.visibility = View.VISIBLE
            holder.clear_empty.visibility = View.VISIBLE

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

            if (list[position].checked) {
                itemMove(holder.bg)
                holder.bg.background =
                    ContextCompat.getDrawable(holder.itemView.context, R.drawable.drawer_load)
            } else {
                holder.bg.setBackgroundColor(
                    ContextCompat.getColor(
                        holder.itemView.context,
                        R.color.color_E9ECF0
                    )
                )
            }

            holder.itemView.clickSingle {
                if (list[position].drugName == "") {
                    AlertUtil.Builder(activity)
                        .setTitle("提示")
                        .setContent("请在系统管理中配置抽屉信息")
                        .setCenter("确认")
                        .setCenterClickListener {
                            it.dismiss()
                        }
                        .build()
                        .show()
                    return@clickSingle
                }

                if (list[position].converNum == 0) {
                    ToastUtil.create(ToastType.FALSE, "该抽屉库存为0", holder.itemView.context)
                    return@clickSingle
                }

                if (list[position].checked || bean == null) {
                    activity.openDrawer(position)
                    clickItem.invoke(list[position], position)
                }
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
    }

    fun itemMove(view: View) {
        future = Pool.instance.scheduleMainWithFixedDelay(0, 1000) {
            view.animate().scaleX(1.06f).scaleY(1.06f).setDuration(1000).start()
            future2 = Pool.instance.scheduleMain(1000) {
                view.animate().scaleX(1f).scaleY(1f).setDuration(1000).start()
            }
        }
    }

    fun removeFutrue() {
        if (::future.isInitialized) {
            future.cancel(false)
        }
        if (::future2.isInitialized) {
            future2.cancel(false)
        }
    }
}