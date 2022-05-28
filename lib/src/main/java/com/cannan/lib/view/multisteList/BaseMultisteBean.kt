package com.cannan.cabinet.view.multisteList

import android.content.Context
import androidx.recyclerview.widget.RecyclerView
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/7
 *
 */
abstract class BaseMultisteBean<T>(): Serializable {
    var list: MutableList<T>? = null

    /**
     * 1展示二级列表
     */
    var status = 0
    override fun toString(): String {
        return "BaseMultisteBean(list=$list, status=$status)"
    }
}