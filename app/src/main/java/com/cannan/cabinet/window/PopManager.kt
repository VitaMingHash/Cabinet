package com.cannan.cabinet.window

import android.content.Context
import android.view.View
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition
import com.lxj.xpopup.interfaces.OnSelectListener
import kotlinx.android.synthetic.main.activity_warn.*

object PopManager {


    fun showEditPop(editView: BaseEditPopupView) {
        XPopup.Builder(editView.context)
            .popupPosition(
                PopupPosition.Right
            ).asCustom(
                editView
            ).show()
    }

    fun showOptionsPop(view: View, optoins: Array<String>, onSelectListener: OnSelectListener?) {
        XPopup.Builder(view.context)
            .atView(view)
            .offsetY(-view.measuredHeight)
            .popupPosition(PopupPosition.Bottom)
            .hasShadowBg(false)
            .asCustom(
                OptionListView(
                    view.context,
                    optoins, onSelectListener
                )
            ).show()

    }

    fun showOption(
        context: Context,
        targetView: View,
        items: List<String>,
        listener: OnItemSelectListener?
    ) {
        AlertCheckUtil.Builder(context)
            .addItems(items)
            .setSize(targetView.measuredWidth)
            .hideDimAmount(true)
            .setOnItemClickListener { s, i, dialog ->
                listener?.onItemSelected(i, s)
                dialog.dismiss()
            }
            .setCheckedPosition(0)
            .build(targetView)
            .show()

    }

    fun showOption(targetView: View, items: List<String>, listener: OnItemSelectListener?) {
        AlertCheckUtil.Builder(targetView.context)
            .addItems(items)
            .setSize(targetView.measuredWidth)
            .hideDimAmount(true)
            .setOnItemClickListener { s, i, dialog ->
                listener?.onItemSelected(i, s)
                dialog.dismiss()
            }
            .setCheckedPosition(0)
            .build(targetView)
            .show()

    }

    fun showOption(
        position: Int,
        context: Context,
        targetView: View,
        items: List<String>,
        listener: OnItemSelectListener?
    ) {
        AlertCheckUtil.Builder(context)
            .addItems(items)
            .setSize(targetView.measuredWidth)
            .hideDimAmount(true)
            .setOnItemClickListener { s, i, dialog ->
                listener?.onItemSelected(i, s)
                dialog.dismiss()
            }
            .setCheckedPosition(position)
            .build(targetView)
            .show()

    }

    interface OnItemSelectListener {
        fun onItemSelected(position: Int, content: String)
    }


}