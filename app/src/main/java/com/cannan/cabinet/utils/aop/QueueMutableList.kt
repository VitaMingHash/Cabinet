package com.cannan.cabinet.utils.aop

import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/6/19
 * 阻塞遍历
 */
class QueueMutableList<T>(var list: MutableList<T>, var finish: () -> Unit) {
    var position = -1
    var length = list.size

    fun execute(run: (t: T) -> Unit) {
        LogUtil.e("执行任务111", position)
        if (position >= length - 1) {
            finish.invoke()
            return
        }
        LogUtil.e("执行任务222", position)
        position++
        run.invoke(list[position])
    }
}