package com.cannan.cabinet.check.bean

import com.cannan.cabinet.room.bean.DataBean

/**
 * @author Ming
 * 2022/6/20
 *
 */
data class CheckResultBean(var position: Int, var list: MutableList<DataBean>) {
}