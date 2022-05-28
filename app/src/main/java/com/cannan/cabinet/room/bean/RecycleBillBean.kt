package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 药瓶回收
 */

@Entity(tableName = "recycleBill", indices = [Index(value = ["recycleBillCode"], unique = true)])
data class RecycleBillBean(

        /**
         * 单号
         */
        var recycleBillCode: String,

        /**
         * 执行人
         */
        var personCode: String,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 药品代码
         */
        var drugCode: String = "",

        /**
         * 二维码
         */
        var qrcode: String = "",

        /**
         * 数量
         */
        var num: Int,

        /**
         * 状态 是否被取走
         */
        var status: Int
) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "RecycleBillBean(recycleBillCode='$recycleBillCode', personCode='$personCode', createTime=$createTime, drugCode='$drugCode', qrcode='$qrcode', num=$num, status=$status, id=$id)"
    }


}


