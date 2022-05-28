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

@Entity(tableName = "warnBill", indices = [Index(value = ["warnBillCode"], unique = true)])
data class WarnBillBean(

        /**
         * 单号
         */
        var warnBillCode: String,

        /**
         * 执行人
         */
        var personCode: String,

        /**
         * 内容
         */
        var detail: String,

        /**
         * 类型
         */
        var type: Int,

        /**
         * 等级
         */
        var version: Int ,

        /**
         * 备注
         */
        var remark: String,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "WarnBillBean(warnBillCode='$warnBillCode', personCode='$personCode', detail='$detail', type=$type, version=$version, remark='$remark', createTime=$createTime, id=$id)"
    }


}


