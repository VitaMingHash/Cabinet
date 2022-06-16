package com.cannan.cabinet.view.time.day

import android.app.AlertDialog
import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.view.time.hour.SmoothLinearLayoutManager
import com.cannan.cabinet.view.time.hour.TimeHourAlertUtil.HEIGHT
import com.cannan.lib.clickSingle
import com.cannan.lib.threadpool.Pool

/**
 * @author Ming
 * 2022/6/10
 *
 */
object TimeDayAlertUtil {
    lateinit var dialog: AlertDialog
    lateinit var adapter1: TimeDayAdapter1
    lateinit var adapter2: TimeDayAdapter2
    lateinit var adapter3: TimeDayAdapter3
    lateinit var dialog_ll: LinearLayout
    lateinit var recyclerview1: RecyclerView
    lateinit var recyclerview2: RecyclerView
    lateinit var recyclerview3: RecyclerView

    fun create(context: Context, onClick: (Array<String>) -> Unit): TimeDayAlertUtil {
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_time_day, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        recyclerview1 = view.findViewById(R.id.recyclerview1)
        recyclerview2 = view.findViewById(R.id.recyclerview2)
        recyclerview3 = view.findViewById(R.id.recyclerview3)
        var cancel = view.findViewById<TextView>(R.id.cancel)
        var success = view.findViewById<TextView>(R.id.success)
        adapter1 = TimeDayAdapter1()
        adapter2 = TimeDayAdapter2()
        adapter3 = TimeDayAdapter3()
        cancel.clickSingle {
            dialog.dismiss()
        }
        success.clickSingle {
            onClick(arrayOf(adapter1.list[adapter1.checkedPosition], adapter2.list[adapter2.checkedPosition], adapter3.list[adapter3.checkedPosition]))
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
                change1List(layoutManager1.findFirstVisibleItemPosition() + 2,
                    adapter1
                )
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
                change2List(layoutManager2.findFirstVisibleItemPosition() + 2,
                    adapter2
                )
            }
        })

        var layoutManager3 = SmoothLinearLayoutManager(context)
        recyclerview3.layoutManager = layoutManager3
        recyclerview3.adapter = adapter3
        recyclerview3.setOnTouchListener { v, event ->
            when (event.getAction()) {
                MotionEvent.ACTION_DOWN -> {
                    adapter3.show = false
                }
                MotionEvent.ACTION_UP -> {
                    adapter3.show = true
                    val position = movePosition(recyclerview3.computeVerticalScrollOffset())
                    Pool.instance.scheduleMain(0) {
                        recyclerview3.smoothScrollToPosition(position)
                    }
                }
            }
            false
        }
        recyclerview3.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                change3List(layoutManager3.findFirstVisibleItemPosition() + 2,
                    adapter3
                )
            }
        })

        dialog.setView(view)
        return this
    }

    fun setTime(year: String, month: String, day: String): TimeDayAlertUtil {
        var adapter1Position = adapter1.list.indexOf(year) + 2
        adapter1.checkedPosition = adapter1Position - 2
        Pool.instance.scheduleMain(0) {
            recyclerview1.scrollToPosition(adapter1Position)
        }
        var adapter1Position2 = adapter2.list.indexOf(month) + 2
        adapter2.checkedPosition = adapter1Position2 - 2
        Pool.instance.scheduleMain(0) {
            recyclerview2.scrollToPosition(adapter1Position2)
        }
        var adapter1Position3 = adapter3.list.indexOf(day) + 2
        adapter3.checkedPosition = adapter1Position3 - 2
        Pool.instance.scheduleMain(0) {
            recyclerview3.scrollToPosition(adapter1Position3)
        }
        return this
    }

    fun getTime(): Array<String> {
        return arrayOf(adapter1.list[adapter1.checkedPosition], adapter2.list[adapter2.checkedPosition])
    }

    fun show(): TimeDayAlertUtil {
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

    private fun change1List(position: Int, adapter: TimeDayAdapter1) {
        adapter.checkedPosition = position
        adapter.notifyDataSetChanged()
    }

    private fun change2List(position: Int, adapter: TimeDayAdapter2) {
        adapter2.checkedPosition = position
        adapter2.notifyDataSetChanged()
    }

    private fun change3List(position: Int, adapter: TimeDayAdapter3) {
        adapter3.checkedPosition = position
        adapter3.notifyDataSetChanged()
    }
}