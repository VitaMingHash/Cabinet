package com.cannan.cabinet.system.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.EditCabineMangerPop
import com.cannan.cabinet.window.EditCabinetPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.LogUtil
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition

class CabinetNavigationAdapter(items: List<List<CabinetBean>>) :
    BaseRecyclerAdapter<List<CabinetBean>>(items) {
    var selectedPagePostion: Int = -1
    var selectedItemPostion = selectedPagePostion
    var mOnSelectedListener: OnCabinetSelectedListener? = null
    var isInit = true


    override fun createItemView(parent: ViewGroup): View {
        val itemView = LinearLayout(mContext)
        itemView.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        itemView.orientation = LinearLayout.HORIZONTAL
        return itemView
    }

    fun setOnItemSelectedListener(listener: OnCabinetSelectedListener) {
        mOnSelectedListener = listener
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        (holder.itemView as ViewGroup).removeAllViews()
        mItems!![position].let {

            for (item in it.withIndex()) {
                with(holder.itemView as LinearLayout) {
                    val nav_item_view =
                        LayoutInflater.from(mContext).inflate(R.layout.layout_item_nav, this, false)
                    val nav_tv: TextView = nav_item_view.findViewById(R.id.item_nav_tv)
                    val nav_img: ImageView = nav_item_view.findViewById(R.id.item_nav_img)
                    nav_tv.setText(item.value.deviceName)
                    nav_img.setImageDrawable(
                        getDrawable(R.mipmap.ic_more_black)
                    )
                    nav_item_view.setTag(R.id.item_index, item.index)
                    nav_item_view.setTag(R.id.item_device_code, item.value.deviceCode)
                    nav_item_view.setOnLongClickListener { v ->
                        PopManager.showEditPop(EditCabinetPopupView(context).apply {
                            cabinetBean = item.value
                        })
                        true
                    }
                    nav_item_view.clickSingle {
                        if (nav_item_view.isSelected) {
                            return@clickSingle
                        }
                        val itemIndex = nav_item_view.getTag(R.id.item_index) as Int
                        AppLOG.printMessage("itemIndex___" + itemIndex + "___selectedItemPostion__" + selectedItemPostion)
                        if (selectedPagePostion == position && selectedItemPostion != itemIndex) {
                            val lastItemView =
                                (nav_item_view.parent as ViewGroup).getChildAt(selectedItemPostion)
                            if (lastItemView != null) {
                                setItemSelected(false, lastItemView)
                            }
                        }
                        selectedPagePostion = position
                        selectedItemPostion = itemIndex
                        setItemSelected(true, nav_item_view)
                    }
                    addView(nav_item_view)
                    if (selectedPagePostion == position && selectedItemPostion == item.index) {
                        nav_item_view.post {
                            nav_item_view.performClick()
                        }
//                        setItemSelected(true, nav_item_view)
                    } else {
                        if (isInit && item.index == 0) {
                            isInit = false
                            nav_item_view.post {
                                nav_item_view.performClick()
                            }
                        } else {

                        }
                    }


                }
            }
        }

    }

    private fun showCabinetManagerPop(item: CabinetBean, view: View) = XPopup.Builder(mContext)
        .popupPosition(
            PopupPosition.Bottom
        ).atView(view).asCustom(
            EditCabineMangerPop(mContext, item, view.isSelected)
        ).show()

    fun setItemSelected(isSelected: Boolean, view: View) {
        (view as ViewGroup).let {
            it.isSelected = isSelected
            val nav_tv = it.getChildAt(0) as TextView
            val nav_img = it.getChildAt(1) as ImageView
            if (isSelected) {
                nav_tv.paint.isFakeBoldText = true
                nav_tv.setTextColor(Color.WHITE)
                nav_img.setImageDrawable(getDrawable(R.mipmap.ic_more_white))
                mOnSelectedListener?.onSelected(
                    view.getTag(R.id.item_device_code) as String,
                    selectedPagePostion,
                    selectedItemPostion
                )
            } else {
                nav_tv.setTextColor(getColor("#262A30"))
                nav_tv.paint.isFakeBoldText = false
                nav_img.setImageDrawable(getDrawable(R.mipmap.ic_more_black))
            }

        }


    }


    interface OnCabinetSelectedListener {

        fun onSelected(deviceCode: String, pagePositoin: Int, itemPosition: Int)

    }
}