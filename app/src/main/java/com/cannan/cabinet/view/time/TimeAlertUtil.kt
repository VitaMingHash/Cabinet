package com.cannan.cabinet.view.time

import android.app.AlertDialog
import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper

/**
 * @author Ming
 * 2022/6/10
 *
 */
object TimeAlertUtil {
    var hour = ""
    var minute = ""
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout
    lateinit var adapter1: TimeHourAdapter1
    lateinit var adapter2: TimeHourAdapter2
    lateinit var recyclerview1: RecyclerView
    lateinit var recyclerview2: RecyclerView
    val HEIGHT = 40

    fun create(context: Context, onClick: (Array<String>) -> Unit): TimeAlertUtil {
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_time_hour, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        recyclerview1 = view.findViewById(R.id.recyclerview1)
        recyclerview2 = view.findViewById(R.id.recyclerview2)
        var cancel = view.findViewById<TextView>(R.id.cancel)
        var success = view.findViewById<TextView>(R.id.success)
        adapter1 = TimeHourAdapter1()
        adapter2 = TimeHourAdapter2()
        cancel.setOnClickListener {
            dialog.dismiss()
        }
        success.setOnClickListener {
            onClick(arrayOf(adapter1.list[adapter1.checkedPosition], adapter2.list[adapter2.checkedPosition]))
            dialog.dismiss()
        }
        setMaxFlingVelocity(recyclerview1)
        setMaxFlingVelocity(recyclerview2)
        var layoutManager1 = SmoothLinearLayoutManager(context)
        recyclerview1.layoutManager = layoutManager1
        recyclerview1.adapter = adapter1
        recyclerview1.setOnTouchListener { v, event ->
            when (event.getAction()) {
                MotionEvent.ACTION_DOWN -> {
                    adapter1.show = false
                }
                MotionEvent.ACTION_UP -> {
                    adapter1.show = true
                    val position = movePosition(recyclerview1.computeVerticalScrollOffset())
                    Pool.instance.scheduleMain(0) {
                        recyclerview1.smoothScrollToPosition(position)
                    }
                }
            }
            false
        }
        recyclerview1.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                change1List(layoutManager1.findFirstVisibleItemPosition() + 2, adapter1)
            }
        })

        var layoutManager2 = SmoothLinearLayoutManager(context)
        recyclerview2.layoutManager = layoutManager2
        recyclerview2.adapter = adapter2
        recyclerview2.setOnTouchListener { v, event ->
            when (event.getAction()) {
                MotionEvent.ACTION_DOWN -> {
                    adapter2.show = false
                }
                MotionEvent.ACTION_UP -> {
                    adapter2.show = true
                    val position = movePosition(recyclerview2.computeVerticalScrollOffset())
                    Pool.instance.scheduleMain(0) {
                        recyclerview2.smoothScrollToPosition(position)
                    }
                }
            }
            false
        }
        recyclerview2.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                change2List(layoutManager2.findFirstVisibleItemPosition() + 2, adapter2)
            }
        })

        dialog.setView(view)
        return this
    }

    fun setTime(hour: String, minute: String): TimeAlertUtil {
        var adapter1Position = adapter1.list.indexOf(hour) + 2
        adapter1.checkedPosition = adapter1Position - 2
        Pool.instance.scheduleMain(0) {
            recyclerview1.scrollToPosition(adapter1Position)
        }
        var adapter1Position2 = adapter2.list.indexOf(minute) + 2
        adapter2.checkedPosition = adapter1Position2 - 2
        Pool.instance.scheduleMain(0) {
            recyclerview2.scrollToPosition(adapter1Position2)
        }
        return this
    }

    fun getTime(): Array<String> {
        return arrayOf(adapter1.list[adapter1.checkedPosition], adapter2.list[adapter2.checkedPosition])
    }

    fun show(): TimeAlertUtil {
        dialog.show()
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 480
        lp.height = 400
        dialog_ll.layoutParams = lp
        adapter1.notifyDataSetChanged()
        adapter2.notifyDataSetChanged()
        return this
    }

    private fun setMaxFlingVelocity(recyclerView: RecyclerView) {
        try {
            var field = recyclerView::class.java.getDeclaredField("mMaxFlingVelocity")
            field.setAccessible(true)
            field.set(recyclerView, 0)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun movePosition(size: Int): Int {
        var position = size / HEIGHT
        var remainder = size % HEIGHT
        if (remainder >= HEIGHT / 2) {
            position++
        }
        return position
    }

    private fun change1List(position: Int, adapter: TimeHourAdapter1) {
        adapter.checkedPosition = position
        adapter.notifyDataSetChanged()
    }

    private fun change2List(position: Int, adapter: TimeHourAdapter2) {
        adapter.checkedPosition = position
        adapter.notifyDataSetChanged()
    }
}