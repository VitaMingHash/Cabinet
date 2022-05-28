package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 退药单表
 */

@Entity(tableName = "returnBill", indices = [Index(value = ["returnBillCode"], unique = true)])
data class ReturnBillBean(

        /**
         * 单号
         */
        var returnBillCode: String,

        /**
         * 执行人
         */
        var personCode: String,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "ReturnBillBean(returnBillCode='$returnBillCode', personCode='$personCode', createTime=$createTime, id=$id)"
    }


}


