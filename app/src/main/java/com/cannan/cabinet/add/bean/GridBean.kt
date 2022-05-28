package com.cannan.cabinet.add.bean

import android.os.Parcelable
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

    var code = 0

    var put = false

    var finish = false

    var clicked = false

    override fun toString(): String {
        return "GridBean(batch='$batch', validity='$validity', factory='$factory', code=$code)"
    }

    fun detail(): String {
        return batch + validity + factory
    }
}