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

@Entity(tableName = "log", indices = [Index(value = ["id"], unique = true)])
data class LogBean(

    /**
     * 操作用户
     */
    var personName: String,

    /**
     * 操作用户
     */
    var personCode: String,

    /**
     * 操作内容
     */
    var content: String,

    /**
     * 创建时间
     */
    var startTime: Long = System.currentTimeMillis(),

    /**
     * 结束时间
     */
    var endTime: Long = System.currentTimeMillis(),

    ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0


}


