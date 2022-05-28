package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 * 待加药单表
 */

@Entity(tableName = "unPickBill", indices = [Index(value = ["pickBillCode"], unique = false)])
data class UnPickBillBean(

        /**
         * 单号
         */
        var pickBillCode: String,

        /**
         * 执行人Code
         */
        var personCode: String,

        /**
         * 药品代码
         */
        var drugCode: String,

        /**
         * 品名
         */
        var name: String,

        /**
         * 规格 1西林瓶 2安瓿瓶 3盒装
         */
        var kind: Int,

        /**
         * 单位
         */
        var unit: Int,

        /**
         * 数量
         */
        var num: Int,

        /**
         * 是否执行过
         */
        var status: Int = 0,

        ) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "UnAddBillBean(pickBillCode='$pickBillCode', personCode='$personCode', drugCode='$drugCode', name='$name', kind=$kind, unit=$unit, num=$num, status=$status, id=$id)"
    }


}


