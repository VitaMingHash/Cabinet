package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 * 加药单表
 */

@Entity(tableName = "addBill", indices = [Index(value = ["addBillCode"], unique = true)])
data class AddBillBean(

        /**
         * 单号
         */
        var addBillCode: String,

        /**
         * 执行人Code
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
         * 加药时间
         */
        var addTime: Long,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 类型(1.加药 0.周转药)
         */
        var type: Int = 0,

        /**
         * 是否执行过
         */
        var status: Int = 0,

        ) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "AddBillBean(addBillCode='$addBillCode', personCode='$personCode', personName='$personName', billCreatePerson='$billCreatePerson', billCreateTime=$billCreateTime, addTime=$addTime, createTime=$createTime, type=$type, id=$id)"
    }


}


