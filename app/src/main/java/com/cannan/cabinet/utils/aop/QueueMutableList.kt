package com.cannan.cabinet.utils.aop

import com.cannan.cabinet.room.bean.CabinetBean

/**
 * @author Ming
 * 2022/6/19
 * 阻塞遍历
 */
class QueueMutableList<T>(var list: MutableList<T>, var finish: () -> Unit) {
    var position = -1
    var length = list.size

    fun execute(run: (t: T) -> Unit) {
        if (position >= length - 1) {
            finish.invoke()
            return
        }
        position++
        run.invoke(list[position])
    }
}