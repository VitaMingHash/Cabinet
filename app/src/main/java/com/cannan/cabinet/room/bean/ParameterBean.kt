package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/18
 * 参数bean
 */
@Entity(tableName = "parameter", indices = [Index(value = ["keyValue"], unique = false)])
data class ParameterBean(

        /**
         * 键
         */
        var key: String,

        /**
         * 值
         */
        var v: Int,

        /**
         * 描述
         */
        var descrip: String,

        /**
         * 类型
         */
        var keyValue: Int,

        /**
         * 排序号
         */
        var orderNum: Int,

        /**
         * 状态 是否启用
         */
        var status: Boolean,
) : Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    /**
     * 是否 1删除 0未删除
     */
    @ColumnInfo(name = "isDeleted")
    var delete: Int = 0

    override fun toString(): String {
        return "ParameterBean(key='$key', v='$v', descrip='$descrip', keyValue='$keyValue', orderNum='$orderNum', status=$status)"
    }
}