package com.cannan.cabinet.system.adapter

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.view.multisteList.ViewHolder

abstract class BaseRecyclerAdapter<T>(items: List<T>) : RecyclerView.Adapter<ViewHolder>() {

    var mItems: List<T>? = null
    lateinit var mContext: Context

    init {

        mItems = items

    }

    fun updateItem(item: T) {
        item?.let {
            val position = mItems?.indexOf(it)

            position?.let { it1 ->
                if (position < 0) {
                    notifyDataSetChanged()
                    return
                }
                notifyItemChanged(it1)
            }

        }


    }


    fun updateItems(items: List<T>) {
        mItems = items
        notifyDataSetChanged()
    }

    fun getDrawable(resId: Int): Drawable {
        return mContext.resources.getDrawable(resId, null)
    }

    fun getColor(color: String): Int {
        return Color.parseColor(color)
    }


    protected open fun getItemLayoutRes(): Int {
        return -1
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        mContext = parent.context
        return ViewHolder(createItemView(parent))
    }

    protected open fun createItemView(parent: ViewGroup) =
        layoutInflate(getItemLayoutRes(), parent)


    fun layoutInflate(resId: Int, parent: ViewGroup): View {
        return LayoutInflater.from(mContext).inflate(getItemLayoutRes(), parent, false)
    }


    override fun getItemCount(): Int {
        return mItems?.size ?: 0
    }

}