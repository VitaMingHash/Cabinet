package com.cannan.cabinet.room.test

import androidx.room.ColumnInfo

/**
 * @author Ming
 * 2022/5/7
 *
 */
data class T2(
        @ColumnInfo(name = "streat")
        var streat: String = "",
        @ColumnInfo(name = "city")
        var city: String = "",
) {
    override fun toString(): String {
        return "T2(streat='$streat', city='$city')"
    }
}