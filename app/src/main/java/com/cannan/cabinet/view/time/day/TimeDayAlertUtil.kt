package com.cannan.cabinet.view.time.day

import android.app.AlertDialog
import android.content.Context
import android.view.View
import com.cannan.cabinet.R
import com.cannan.cabinet.view.time.hour.TimeHourAdapter1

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

    fun create(context: Context, onClick: (Array<String>) -> Unit): TimeDayAlertUtil {
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_time_day, null)






        return this
    }
}