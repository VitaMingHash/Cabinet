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

@Entity(tableName = "fixBill", indices = [Index(value = ["fixBillCode"], unique = true)])
data class FixBillBean(

        /**
         * 单号
         */
        var fixBillCode: String,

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
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 所属柜子
         */
        var cabinetCode: String = "",

        /**
         * 所属抽屉
         */
        var drawerCode: String = "",

        /**
         * 所属格子
         */
        var gridCode: String = "",

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0



}


