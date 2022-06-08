package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 盘点药品记录
 */

@Entity(tableName = "checkDrug", indices = [Index(value = ["checkDrugCode"], unique = true)])
data class CheckDrugBean(
        /**
         * 执行人
         */
        var personCode: String,

        /**
         * 执行人
         */
        var personName: String,

        /**
         * 单号
         */
        var checkDrugCode: String,

        /**
         * 所属柜子
         */
        var cabinetCode: String = "",

        /**
         * 所属柜子
         */
        var cabinetName: String = "",

        /**
         * 详情
         */
        var detail: String = "",

        /**
         * 结果 0正常 1异常
         */
        var result: Int = 0,

        /**
         * 类型 0空瓶 1非空瓶
         */
        var type: Int = 0,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0



}


