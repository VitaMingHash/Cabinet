package com.cannan.cabinet.add.bean

import java.io.Serializable

/**
 * @author Ming
 * 2022/5/27
 *
 */
class GridBeanList :Serializable {
    var list = mutableListOf<GridBean>()
    override fun toString(): String {
        return "GridBeanList(list=$list)"
    }

}