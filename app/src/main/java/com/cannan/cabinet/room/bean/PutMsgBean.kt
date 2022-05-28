package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/12
 *
 */
@Entity(tableName = "putMsg", indices = [Index(value = ["personCode"], unique = false)])
data class PutMsgBean(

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
         * 执行人
         */
        var personCode: String,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),
) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "PutMsgBean(batch='$batch', validity='$validity', factory='$factory', personCode='$personCode', createTime=$createTime, id=$id)"
    }

}
