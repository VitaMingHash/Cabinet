package com.cannan.cabinet.add.bean

import android.widget.TextView
import com.cannan.cabinet.R

/**
 * @author Ming
 * 2022/5/27
 *
 */
class VerifyBean {
    var batch = ""
    var validity = ""
    var factory = ""
    var qrcode = ""
    var num = 1
    fun check(): String {
        return batch + validity + factory + qrcode
    }
}