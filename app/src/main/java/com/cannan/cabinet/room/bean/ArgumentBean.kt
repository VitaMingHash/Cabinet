package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/6/5
 *
 */
@Entity(tableName = "argument", indices = [Index(value = ["key"], unique = true)])
data class ArgumentBean(
        /**
         * 键
         */
        var key: String,

        /**
         * 状态 是否启用
         */
        var status: Int,

        /**
         * 值
         */
        var value: String


) : Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    /**
     * 描述
     */
    @ColumnInfo(name = "description")
    var description: String = ""

}