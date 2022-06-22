package com.cannan.cabinet.utils.aop

import android.app.AlertDialog
import android.content.Context
import android.icu.text.Transliterator
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle

/**
 * @author Ming
 * 2022/6/4
 *
 */
class AlertCheckUtil(var context: Context) {
    var width = 172
    var checkPosition = -1
    var isDimAmout = false
    var itemList = mutableListOf<String>()
    var imgList = mutableListOf<ImageView>()
    lateinit var dialog: AlertDialog
    lateinit var dialog_ll: LinearLayout
    lateinit var view: View
    lateinit var onClick: (String, Int, AlertDialog) -> Unit


    class Builder(context: Context) {
        var alertUtil = AlertCheckUtil(context)

        /**
         * 添加item
         */
        fun addItem(str: String): Builder {
            alertUtil.itemList.add(str)
            return this
        }

        fun addItems(str: List<String>): Builder {
            alertUtil.itemList.addAll(str)
            return this
        }


        /**
         * 初始化选中位置
         */
        fun setCheckedPosition(position: Int): Builder {
            alertUtil.checkPosition = position
            return this
        }

        /**
         * item点击监听
         */
        fun setOnItemClickListener(onClick: (String, Int, AlertDialog) -> Unit): Builder {
            alertUtil.onClick = onClick
            return this
        }

        /**
         * 是否去除蒙版
         */
        fun hideDimAmount(isDimAmout: Boolean): Builder {
            alertUtil.isDimAmout = isDimAmout
            return this
        }

        /**
         * 宽度
         */
        fun setSize(width: Int): Builder {
            alertUtil.width = width
            return this
        }

        fun build(view: View): AlertCheckUtil {
            alertUtil.view = view
            alertUtil.showInner()
            return alertUtil
        }
    }

    private fun showInner() {
        var builder = AlertDialog.Builder(context, R.style.dialog_style2)
        dialog = builder.create()
        var view = View.inflate(context, R.layout.alert_check_util_layout, null)
        dialog_ll = view.findViewById(R.id.dialog_ll)
        itemList.forEachIndexed { index, s ->
            var itemView = View.inflate(context, R.layout.alert_check_item_util_layout, null)
            val textView = itemView.findViewById<TextView>(R.id.alert_item_tv)
            val img = itemView.findViewById<ImageView>(R.id.alert_item_img)
            imgList.add(img)
            if (index == checkPosition) {
                img.visibility = View.VISIBLE
            }
            textView.text = s
            itemView.clickSingle {
                if (::onClick.isInitialized) {
                    onClick.invoke(s, index, dialog)
                }
                checkPosition = index
                changeClickedItem()
            }
            dialog_ll.addView(itemView, LinearLayout.LayoutParams.WRAP_CONTENT, 48)
        }
        changeClickedItem()
        dialog.setView(view)
    }

    private fun changeClickedItem() {
        imgList.forEachIndexed { index, imageView ->
            if (checkPosition == index) {
                imageView.visibility = View.VISIBLE
            } else {
                imageView.visibility = View.GONE
            }
        }
    }

    fun show() {
        if (dialog.isShowing) {
            return
        }
        val window = dialog.window
        window!!.setGravity(Gravity.TOP or Gravity.LEFT)
        val attr = window.attributes
        val windowLocation = IntArray(2)
        view.getLocationOnScreen(windowLocation)
        attr.x = windowLocation[0]
        attr.y = windowLocation[1]
        if (isDimAmout) {
            window.setDimAmount(0f)
        }
        window.setAttributes(attr)
        dialog.show()
        var lp = dialog_ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = width
        dialog_ll.layoutParams = lp
    }
}