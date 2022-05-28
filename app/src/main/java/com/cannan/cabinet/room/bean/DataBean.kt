package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 * 药品数据表
 */
@Entity(tableName = "data", indices = [Index(value = ["drugCode"], unique = false)])
data class DataBean(

        /**
         * 单号
         */
        var billCode: String = "",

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
        var gridCode: Int = 0,

        /**
         * 药品代码
         */
        var drugCode: String = "",

        /**
         * 类型(0.空瓶 1.非空瓶 2.清空)
         */
        var type: String,

        /**
         * 数量
         */
        var num: Int,

        /**
         * 二维码
         */
        var qrcode: String = "",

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
         * 创建时间
         */
        var createTime: Long,

        /**
         * 创建人
         */
        var createPerson: String,


        ):Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "DataBean(cabinetCode='$cabinetCode', drawerCode='$drawerCode', gridCode='$gridCode', drugCode='$drugCode', type='$type', num=$num, qrcode='$qrcode', batch='$batch', validity='$validity', factory='$factory', createTime=$createTime, createPerson='$createPerson', id=$id)"
    }

    fun detailToString(): String {
        return batch + validity + factory
    }

}
