package com.cannan.cabinet.view.multisteList

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cannan.lib.R
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/9
 *
 */
abstract class BaseSecondListAdapter<T> : RecyclerView.Adapter<ViewHolder>() {
    /**
     * 显示中的列表
     */
    var showList = mutableListOf<Any>()
    var list = mutableListOf<BaseMultisteBean<T>>()
    val FIRST = 1
    val SECOND = 2
    val SECONDTITLE = 3

    fun setData(list: MutableList<BaseMultisteBean<T>>) {
        this.list = list
        dispatchList()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == FIRST) {
            return ViewHolder(LayoutInflater.from(parent.context).inflate(setLayout(), parent, false))
        } else if (viewType == SECOND) {
            return ViewHolder(LayoutInflater.from(parent.context).inflate(setSecondLayout(), parent, false))
        } else if (viewType == SECONDTITLE) {
            return ViewHolder(LayoutInflater.from(parent.context).inflate(setSecondTitleLayout(), parent, false))
        } else {
            return ViewHolder(LayoutInflater.from(parent.context).inflate(setLayout(), parent, false))
        }
    }


    /**
     * 当item为BaseMultisteBean子类ViewType为1 为一级列表 其余为二级列表
     */
    override fun getItemViewType(position: Int): Int {
        if (showList[position] is Empty) {
            return SECONDTITLE
        }
        if (showList[position] is BaseMultisteBean<*>) {
            return FIRST
        }
        return SECOND
    }


    override fun getItemCount(): Int {
        return showList.size
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        onBind(holder, position, getItemViewType(position))
        if (showList[position] is BaseMultisteBean<*>) {
            holder.itemView.setOnClickListener {
                clickMainItem(holder, position)
            }
        }

    }

    /**
     * 一级列表点击事件
     */
    fun clickFirstItem(holder: ViewHolder, bean: BaseMultisteBean<T>) {
        if (bean.status == 1) {
            bean.status = 0
        } else {
            showList.forEach {
                if(it is BaseMultisteBean<*>){
                    it.status = 0
                }
            }
            bean.status = 1
        }
    }

    /**
     * 处理数据，获取showList
     */
    private fun dispatchList() {
        showList.clear()
        list.forEach {
            showList.add(it)
            if (it.status == 1) {
                showList.add(Empty())
                it.list?.forEach {
                    showList.add(it!!)
                }
            }
        }
        notifyDataSetChanged()
    }

    /**
     * 设置一级布局
     */
    abstract fun setLayout(): Int


    /**
     * 设置二级布局
     */
    abstract fun setSecondLayout(): Int

    /**
     * 设置二级标题布局
     */
    abstract fun setSecondTitleLayout(): Int


    abstract fun onBind(holder: ViewHolder, position: Int, viewType: Int)

    class Empty {}


    open fun clickMainItem(holder: ViewHolder, position: Int) {
        clickFirstItem(holder, showList[position] as BaseMultisteBean<T>)
        dispatchList()
    }

}