package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 日志
 */

@Entity(tableName = "log", indices = [Index(value = ["code"], unique = true)])
data class LogBean(

        /**
         * 序号
         */
        var code: Int,

        /**
         * 操作用户
         */
        var name: String,
        /**
         * 操作内容
         */
        var content: String,
        /**
         * 执行结果
         * 1/成功 0失败
         */
        var status: Int,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0




}


