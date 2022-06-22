package com.cannan.cabinet.add.bean

import android.os.Parcelable
import com.cannan.cabinet.room.bean.DataBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/25
 *
 */
class GridBean : Serializable {

    var batch: String = ""

    var validity: String = ""

    var factory: String = ""

    var qrcode: String = ""

    var code = 0

    var input = false

    var put = false

    var finish = false

    var clicked = false

    var dataBean: DataBean? = null
    fun detail(): String {
        return batch + validity + factory
    }

    override fun toString(): String {
        return "GridBean(factory='$factory', input=$input, put=$put, finish=$finish)"
    }


}