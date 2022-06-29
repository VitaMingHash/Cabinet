package com.cannan.cabinet.utils.aop

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.cannan.lib.px
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.OnItemClick
import com.cannan.lib.view.bubblewindow.Theme
import com.cannan.lib.view.bubblewindow.itemview.BaseItemView

/**
 * @author Ming
 * 2022/5/27
 *
 */
class AlertEditUtil(var context: Context) {
    var titleStr = "提示"
    var contentStr = ""
    var hintStr = ""
    var left_tvStr = "取消"
    var center_tvStr = ""
    var right_tvStr = "确认"
    var width = 480
    var height = 280
    lateinit var leftLick: (AlertDialog, String) -> Unit
    lateinit var rightLick: (AlertDialog, String) -> Unit
    lateinit var centerLick: (AlertDialog, String) -> Unit
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout

    class Builder(context: Context) {
        var alertUtil = AlertEditUtil(context)

        fun setTitle(str: String): Builder {
            alertUtil.titleStr = str
            return this
        }

        fun setContent(str: String): Builder {
            alertUtil.contentStr = str
            return this
        }

        fun setHint(str: String): Builder {
            alertUtil.hintStr = str
            return this
        }

        fun setLeft(str: String): Builder {
            alertUtil.left_tvStr = str
            return this
        }

        fun setCenter(str: String): Builder {
            alertUtil.center_tvStr = str
            return this
        }

        fun setRight(str: String): Builder {
            alertUtil.right_tvStr = str
            return this
        }

        fun setLeftClickListener(leftLick: (AlertDialog, String) -> Unit): Builder {
            alertUtil.leftLick = leftLick
            return this
        }

        fun setRightClickListener(rightLick: (AlertDialog, String) -> Unit): Builder {
            alertUtil.rightLick = rightLick
            return this
        }

        fun setCenterClickListener(centerLick: (AlertDialog, String) -> Unit): Builder {
            alertUtil.centerLick = centerLick
            return this
        }

        fun setSize(width: Int, height: Int): Builder {
            alertUtil.width = width
            alertUtil.height = height
            return this
        }

        fun build(): AlertEditUtil {
            alertUtil.showInner()
            return alertUtil
        }
    }


    private fun showInner() {
        var builder = AlertDialog.Builder(context, R.style.dialog_style)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_edit_util_layout, null)
        dialog_ll = view.findViewById<LinearLayout>(R.id.dialog_ll)
        var title = view.findViewById<TextView>(R.id.title)
        var content = view.findViewById<EditText>(R.id.content)
        var left_tv = view.findViewById<TextView>(R.id.left_tv)
        var right_tv = view.findViewById<TextView>(R.id.right_tv)
        var center_tv = view.findViewById<TextView>(R.id.center_tv)
        var right_ll = view.findViewById<LinearLayout>(R.id.right_ll)
        var center_ll = view.findViewById<LinearLayout>(R.id.center_ll)
        title.text = titleStr
        content.setText(contentStr)
        content.hint = hintStr
        left_tv.text = left_tvStr
        right_tv.text = right_tvStr
        center_tv.text = center_tvStr
        left_tv.clickSingle() {
            if (::leftLick.isInitialized) {
                leftLick.invoke(dialog, content.text.toString())
            }
        }
        right_tv.clickSingle {
            if (::rightLick.isInitialized) {
                rightLick.invoke(dialog, content.text.toString())
            }
        }
        center_tv.clickSingle {
            if (::centerLick.isInitialized) {
                centerLick.invoke(dialog, content.text.toString())
            }
        }
        if (center_tvStr == "") {
            right_ll.visibility = View.VISIBLE
            center_ll.visibility = View.GONE
        } else {
            center_ll.visibility = View.VISIBLE
            right_ll.visibility = View.GONE
        }
        view.setOnFocusChangeListener{view,it ->
            Log.e("content",content.text.toString())
        }
        dialog.setView(view)
    }

    fun show() {
        dialog.show()
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = width
        lp.height = height
        dialog_ll.layoutParams = lp
    }
}