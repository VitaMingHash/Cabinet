package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 * 取药单表
 */

@Entity(tableName = "pickBill", indices = [Index(value = ["pickBillCode"], unique = true)])
data class PickBillBean(

        /**
         * 单号
         */
        var pickBillCode: String,

        /**
         * 执行人
         */
        var personCode: String,

        /**
         * 执行人
         */
        var personName: String,

        /**
         * 发单人
         */
        var billCreatePerson: String,

        /**
         * 开单时间
         */
        var billCreateTime: Long,

        /**
         * 取药时间
         */
        var pickTime: Long,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 是否完成
         */
        var status: Int = 0,

        /**
         * 取药类型(1.处方取药 0.紧急取药 2.周转药)
         */
        var type: Int = 0,

        ) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "PickBillBean(pickBillCode='$pickBillCode', personCode='$personCode', billCreatePerson='$billCreatePerson', billCreateTime=$billCreateTime, pickTime=$pickTime, createTime=$createTime, type=$type, id=$id)"
    }

}


