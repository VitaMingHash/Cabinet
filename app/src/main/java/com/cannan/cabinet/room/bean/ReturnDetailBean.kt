package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 退药单详情表
 */
@Entity(tableName = "returnDetail", indices = [Index(value = ["returnBillCode"], unique = false)])
data class ReturnDetailBean(

        /**
         * 退药单单号
         */
        var returnBillCode: String,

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

        /**
         * 药品代码
         */
        var drugCode: String = "",

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 数量
         */
        var num: Int = 0,

        /**
         * 批号
         */
        var batch: String = "",

        /**
         * 效期
         */
        var validity: String = "",

        /**
         * 生产厂家
         */
        var factory: String = "",

        /**
         * 二维码
         */
        var qrcode: String = "",

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "ReturnDetailBean(returnBillCode='$returnBillCode', cabinetCode='$cabinetCode', drawerCode='$drawerCode', gridCode='$gridCode', drugCode='$drugCode', createTime=$createTime, num=$num, batch='$batch', validity='$validity', factory='$factory', qrcode='$qrcode', id=$id)"
    }


}
