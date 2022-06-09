package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 告警信息
 */

@Entity(tableName = "warnBill", indices = [Index(value = ["id"], unique = true)])
data class WarnBillBean(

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
         * 备注
         */
        var remark: String,

        /**
         * 0未处理 1已处理
         */
        var status: Int,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "WarnBillBean(personCode='$personCode', detail='$detail', type=$type, remark='$remark', status=$status, createTime=$createTime, id=$id)"
    }

    @ColumnInfo(name = "updateTime")
    var updateTime: Long = System.currentTimeMillis()

    @ColumnInfo(name = "name")
    var name: String = ""


}


