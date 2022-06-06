package com.cannan.cabinet.window

import android.view.View
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition
import com.lxj.xpopup.interfaces.OnSelectListener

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
                .asCustom(OptionListView(
                        view.context,
                        optoins, onSelectListener)).show()

    }

}