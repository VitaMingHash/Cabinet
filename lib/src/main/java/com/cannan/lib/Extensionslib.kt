package com.cannan.lib

import android.app.Activity
import android.content.Context
import android.content.res.Resources
import android.util.TypedValue
import android.view.View
import androidx.fragment.app.Fragment
import com.cannan.lib.utils.AntiShakeUtil
import com.cannan.lib.utils.DtUtil
import com.cannan.lib.utils.LogUtil
import java.text.SimpleDateFormat
import java.util.*


/**
 * @author Ming
 * 2022/5/7
 * 扩展类
 */


/**
 * dp转px
 */


val Float.px
    get() = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        this,
        Resources.getSystem().displayMetrics
    )

val Int.px
    get() = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        this.toFloat(),
        Resources.getSystem().displayMetrics
    ).toInt()

fun Long.dt(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
    val time = Date(this)
    return sdf.format(time)
}

fun Int.toKind(): String {
    when (this) {
        1 -> {
            return "西林"
        }
        2 -> {
            return "安瓿"
        }
    }
    return ""
}

fun Int.toUnit(): String {
    when (this) {
        1 -> {
            return "支"
        }
        2 -> {
            return "盒"
        }
    }
    return ""
}


fun String.toKind(): Int {
    when (this) {
        "西林" -> {
            return 1
        }
        "安瓿" -> {
            return 2
        }
        "盒装" -> {
            return 3
        }
    }
    return 0
}

fun String.toUnit(): Int {
    when (this) {
        "支" -> {
            return 1
        }
        "盒" -> {
            return 2
        }
    }
    return 0
}

fun Int.dp(context: Context): Int {
    return (this / context.resources.displayMetrics.density + 0.5).toInt()
}

/**
 * 日志打印类
 */
fun Activity.log(any: Any) {
    LogUtil.logUtilInternal(LogUtil.LogType.E, null, DtUtil.converToString(any), false)
}

/**
 * 日志打印类
 */
fun Fragment.log(any: Any) {
    LogUtil.logUtilInternal(LogUtil.LogType.E, null, DtUtil.converToString(any), false)
}

fun Any.log() {
    LogUtil.logUtilInternal(LogUtil.LogType.E, null, DtUtil.converToString(this), false)
}


/**
 * 遍历List 满足条件执行A
 */
fun <T> MutableList<T>.fc(condition: (t: T) -> Boolean, doA: (t: T) -> Unit): MutableList<T> {
    var done = false
    var t: T? = null
    this.forEach {
        if (condition.invoke(it)) {
            done = true
            t = it
            return@forEach
        }
    }
    if (done) {
        doA.invoke(t!!)
    }
    return this
}

/**
 * 遍历List 满足条件执行A
 */
fun <T> MutableList<T>.fd(
    condition: (t: T) -> Boolean,
    doA: (list: MutableList<T>) -> Unit
): MutableList<T> {
    var list = mutableListOf<T>()
    this.forEach {
        if (condition.invoke(it)) {
            list.add(it)
        }
    }
    doA.invoke(list)
    return this
}


/**
 * 遍历List 满足条件执行A并退出 不满足执行B
 */
fun <T> MutableList<T>.fc(
    condition: (t: T) -> Boolean,
    doA: (t: T) -> Unit,
    doB: (list: MutableList<T>) -> Unit
): MutableList<T> {
    var done = false
    var t: T? = null
    this.forEach {
        if (condition.invoke(it)) {
            done = true
            t = it
            return@forEach
        }
    }
    if (done) {
        doA.invoke(t!!)
    } else {
        doB.invoke(this)
    }
    return this
}

/**
 * 遍历List 判断每个单位 满足执行A 不满足执行B
 */
fun <T> MutableList<T>.fa(
    condition: (t: T) -> Boolean,
    doA: (t: T) -> Unit,
    doB: (t: T) -> Unit
): MutableList<T> {
    this.forEach {
        if (condition.invoke(it)) {
            doA.invoke(it)
        } else {
            doB.invoke(it)
        }
    }
    return this
}


fun <T> MutableList<T>.fc(condition: (t: T) -> Boolean) {
    this.forEach {
        if (condition.invoke(it)) {

        }
    }
}

fun View.clickSingle(onClickListener: AntiShakeUtil.OnClickListener): View {
    AntiShakeUtil.setAntiShake(this, onClickListener)
    return this
}



