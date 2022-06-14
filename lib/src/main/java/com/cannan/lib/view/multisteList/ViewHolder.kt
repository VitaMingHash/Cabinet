package com.cannan.cabinet.view.multisteList

import android.graphics.drawable.Drawable
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * @author Ming
 * 2022/5/9
 *
 */
class ViewHolder(var view: View) : RecyclerView.ViewHolder(view) {

    fun setText(resourceId: Int, s: String?) {
        val textView = view.findViewById<TextView>(resourceId)
        textView.text = s
    }

    fun setBackgroundColor(resourceId: Int, color: Int) {
        val textView = view.findViewById<TextView>(resourceId)
        textView.setBackgroundColor(color)
    }

    fun setBackground(resourceId: Int, bg: Drawable?) {
        val v = view.findViewById<View>(resourceId)
        v.background = bg
    }

    fun setTextColor(resourceId: Int, color: Int) {
        val textView = view.findViewById<TextView>(resourceId)
        textView.setTextColor(color)
    }

    fun setImageDrawable(resourceId: Int, drawable: Drawable?) {
        val imageView = view.findViewById<ImageView>(resourceId)
        imageView.setImageDrawable(drawable)
    }

    fun setVisibility(resourceId: Int, visibility: Int) {
        val view = view.findViewById<View>(resourceId)
        view.visibility = visibility
    }


    /**
     * 通过id获取控件
     *
     * @param resourceId
     * @return
     */
    fun getView(resourceId: Int): View? {
        return view.findViewById(resourceId)
    }
}