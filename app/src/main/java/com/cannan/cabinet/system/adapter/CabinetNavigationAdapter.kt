package com.cannan.cabinet.system.adapter

import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.R
import com.cannan.cabinet.view.multisteList.ViewHolder

class CabinetNavigationAdapter(items: List<List<Pair<String, String>>>) : BaseRecyclerAdapter<List<Pair<String, String>>>(items) {
    var selectedPagePostion: Int = -1
    var selectedItemPostion = selectedPagePostion
    var mOnSelectedListener: OnCabinetSelectedListener? = null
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

        mItems!![position].let {

            for (name in it.withIndex()) {
                with(holder.itemView as LinearLayout) {
                    val nav_item_view = layoutInflate(R.layout.layout_item_nav, this)
                    val nav_tv: TextView = nav_item_view.findViewById(R.id.item_nav_tv)
                    val nav_img: ImageView = nav_item_view.findViewById(R.id.item_nav_img)
                    nav_tv.setText(name.value.first)
                    nav_img.setImageDrawable(
                            getDrawable(R.mipmap.ic_more_black)
                    )
                    nav_item_view.setTag(R.id.item_index, name.index)
                    nav_item_view.setTag(R.id.item_device_code, name.value.second)
                    nav_item_view.tag = name
                    nav_item_view.setOnClickListener {
                        if (it.isSelected) {
                            return@setOnClickListener
                        }
                        val itemIndex = it.tag as Int
                        if (selectedItemPostion == position && selectedItemPostion != itemIndex) {
                            val lastItemView = (it.parent as ViewGroup).getChildAt(selectedItemPostion)
                            setItemSelected(false, lastItemView)
                        }
                        selectedPagePostion = position
                        selectedItemPostion = itemIndex
                        setItemSelected(true, it)
                    }
                    addView(nav_item_view)
                    if (selectedPagePostion == position && selectedItemPostion == name.index) {
                        setItemSelected(true, nav_item_view)
                    }
                }
            }
        }

    }

    private fun setItemSelected(isSelected: Boolean, view: View) {
        (view as ViewGroup).let {
            it.isSelected = isSelected
            val nav_tv = it.getChildAt(0) as TextView
            val nav_img = it.getChildAt(1) as ImageView
            if (isSelected) {
                nav_tv.setTextColor(Color.WHITE)
                nav_img.setImageDrawable(getDrawable(R.mipmap.ic_more_white))
                mOnSelectedListener?.onSelected(view.getTag(R.id.item_device_code) as String)
            } else {
                nav_tv.setTextColor(getColor("#262A30"))
                nav_img.setImageDrawable(getDrawable(R.mipmap.ic_more_black))
            }

        }


    }

    interface OnCabinetSelectedListener {

        fun onSelected(deviceCode: String)

    }
}